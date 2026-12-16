package com.esposte.prestajava.codegen;

import com.sun.net.httpserver.HttpServer;
import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.Assert.*;

public class CodegenCliTest {

    private static final String MANUFACTURER_SCHEMA = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>"
            + "<prestashop><manufacturer>"
            + "<id readOnly=\"true\"/>"
            + "<active/>"
            + "<name required=\"true\"/>"
            + "</manufacturer></prestashop>";

    private static final String API_LISTING = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>"
            + "<prestashop><api shopName=\"test\">\n  "
            + "<manufacturers/>\n  "
            + "<Evil_Resource/>\n"
            + "</api></prestashop>";

    @Rule
    public TemporaryFolder tmp = new TemporaryFolder();

    private HttpServer server;
    private String baseUrl;
    private final List<String> authHeaders = Collections.synchronizedList(new ArrayList<>());

    @Before
    public void startServer() throws IOException {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/api/", exchange -> {
            authHeaders.add(exchange.getRequestHeaders().getFirst("Authorization"));
            String path = exchange.getRequestURI().getPath();
            String body;
            int status = 200;
            if ("/api/".equals(path)) {
                body = API_LISTING;
            } else if ("/api/manufacturers".equals(path)) {
                body = MANUFACTURER_SCHEMA;
            } else {
                body = "";
                status = 404;
            }
            byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(status, bytes.length == 0 ? -1 : bytes.length);
            try (OutputStream out = exchange.getResponseBody()) {
                out.write(bytes);
            }
        });
        serve("/broken/api/", 500, "");
        serve("/notxml/api/", 200, "this is not xml");
        serve("/noapi/api/", 200, "<prestashop><errors/></prestashop>");
        server.start();
        baseUrl = "http://127.0.0.1:" + server.getAddress().getPort();
    }

    private void serve(String context, int status, String body) {
        server.createContext(context, exchange -> {
            byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(status, bytes.length == 0 ? -1 : bytes.length);
            try (OutputStream out = exchange.getResponseBody()) {
                out.write(bytes);
            }
        });
    }

    @After
    public void stopServer() {
        server.stop(0);
    }

    // -------------------------------------------------------------------------
    // Validation helpers
    // -------------------------------------------------------------------------

    @Test
    public void testResourceNameValidation() {
        assertTrue(CodegenCli.isValidResourceName("products"));
        assertTrue(CodegenCli.isValidResourceName("order_details"));
        assertFalse(CodegenCli.isValidResourceName(null));
        assertFalse(CodegenCli.isValidResourceName(""));
        assertFalse(CodegenCli.isValidResourceName("../../etc/passwd"));
        assertFalse(CodegenCli.isValidResourceName("Products"));
        assertFalse(CodegenCli.isValidResourceName("a\"; System.exit(0); //"));
    }

    @Test
    public void testPackageNameValidation() {
        assertTrue(CodegenCli.isValidPackageName("com.myapp.entities"));
        assertTrue(CodegenCli.isValidPackageName("entities"));
        assertFalse(CodegenCli.isValidPackageName(null));
        assertFalse(CodegenCli.isValidPackageName("com..myapp"));
        assertFalse(CodegenCli.isValidPackageName("com.myapp."));
        assertFalse(CodegenCli.isValidPackageName("com.1app"));
        assertFalse(CodegenCli.isValidPackageName("com/../../tmp"));
        assertFalse(CodegenCli.isValidPackageName("x; import evil.*"));
    }

    @Test
    public void testPackageNameValidationHandlesLongInput() {
        StringBuilder sb = new StringBuilder("a");
        for (int i = 0; i < 20_000; i++) sb.append(".a");
        assertTrue(CodegenCli.isValidPackageName(sb.toString()));
        sb.append('.');
        assertFalse(CodegenCli.isValidPackageName(sb.toString()));
    }

    // -------------------------------------------------------------------------
    // Argument handling
    // -------------------------------------------------------------------------

    @Test
    public void testHelpReturnsZero() {
        assertEquals(0, CodegenCli.run(new String[]{"--help"}, null));
    }

    @Test
    public void testUnknownOptionFails() {
        assertEquals(1, CodegenCli.run(new String[]{"--nope"}, null));
    }

    @Test
    public void testMissingPackageFails() {
        assertEquals(1, CodegenCli.run(new String[]{"--schema", "x.xml", "--resource", "products"}, null));
    }

    @Test
    public void testInvalidPackageFails() {
        assertEquals(1, CodegenCli.run(new String[]{"--schema", "x.xml", "--resource", "products",
                "--package", "../evil"}, null));
    }

    @Test
    public void testNoSourceFails() {
        assertEquals(1, CodegenCli.run(new String[]{"--package", "com.test"}, null));
    }

    @Test
    public void testUrlWithoutKeyFails() {
        assertEquals(1, CodegenCli.run(new String[]{"--url", baseUrl, "--resource", "manufacturers",
                "--package", "com.test"}, ""));
        assertTrue(authHeaders.isEmpty());
    }

    // -------------------------------------------------------------------------
    // Local schema file mode
    // -------------------------------------------------------------------------

    @Test
    public void testSchemaFileGeneratesEntity() throws IOException {
        File schema = tmp.newFile("manufacturer.xml");
        Files.write(schema.toPath(), MANUFACTURER_SCHEMA.getBytes(StandardCharsets.UTF_8));
        File out = tmp.newFolder("out");

        int code = CodegenCli.run(new String[]{"--schema", schema.getPath(), "--resource", "manufacturers",
                "--package", "com.test.entities", "--output", out.getPath()}, null);

        assertEquals(0, code);
        Path generated = out.toPath().resolve("com/test/entities/Manufacturer.java");
        assertTrue(Files.exists(generated));
        String source = new String(Files.readAllBytes(generated), StandardCharsets.UTF_8);
        assertTrue(source.contains("package com.test.entities;"));
        assertTrue(source.contains("public class Manufacturer implements PSEntity"));
    }

    @Test
    public void testSchemaFileRequiresResource() {
        assertEquals(1, CodegenCli.run(new String[]{"--schema", "x.xml", "--package", "com.test"}, null));
    }

    @Test
    public void testSchemaFileMissingFails() {
        assertEquals(1, CodegenCli.run(new String[]{"--schema", tmp.getRoot() + "/missing.xml",
                "--resource", "manufacturers", "--package", "com.test"}, null));
    }

    @Test
    public void testPathTraversalResourceRejected() throws IOException {
        File schema = tmp.newFile("schema.xml");
        Files.write(schema.toPath(), MANUFACTURER_SCHEMA.getBytes(StandardCharsets.UTF_8));
        File out = tmp.newFolder("out");

        int code = CodegenCli.run(new String[]{"--schema", schema.getPath(), "--resource", "../../evils",
                "--package", "com.test", "--output", out.getPath()}, null);

        assertEquals(1, code);
        assertEquals(0, countFiles(tmp.getRoot().toPath()) - 1); // only schema.xml remains
    }

    // -------------------------------------------------------------------------
    // Live shop mode
    // -------------------------------------------------------------------------

    @Test
    public void testLiveSingleResourceUsesKeyFromEnvironment() throws IOException {
        File out = tmp.newFolder("out");

        int code = CodegenCli.run(new String[]{"--url", baseUrl, "--resource", "manufacturers",
                "--package", "com.test", "--output", out.getPath()}, "ENVKEY");

        assertEquals(0, code);
        assertTrue(Files.exists(out.toPath().resolve("com/test/Manufacturer.java")));
        assertEquals(basicAuth("ENVKEY"), authHeaders.get(0));
    }

    @Test
    public void testKeyOptionOverridesEnvironment() throws IOException {
        File out = tmp.newFolder("out");

        CodegenCli.run(new String[]{"--url", baseUrl, "--key", "CLIKEY", "--resource", "manufacturers",
                "--package", "com.test", "--output", out.getPath()}, "ENVKEY");

        assertEquals(basicAuth("CLIKEY"), authHeaders.get(0));
    }

    @Test
    public void testLiveRequiresResourceOrAll() {
        assertEquals(1, CodegenCli.run(new String[]{"--url", baseUrl, "--package", "com.test"}, "KEY"));
    }

    @Test
    public void testLiveAllSkipsUnsafeResourceNames() throws IOException {
        File out = tmp.newFolder("out");

        int code = CodegenCli.run(new String[]{"--url", baseUrl, "--all",
                "--package", "com.test", "--output", out.getPath()}, "KEY");

        assertEquals(0, code);
        assertTrue(Files.exists(out.toPath().resolve("com/test/Manufacturer.java")));
        assertEquals(1, countFiles(out.toPath()));
    }

    @Test(expected = RuntimeException.class)
    public void testFetchSchemaHttpErrorThrows() {
        new SchemaFetcher(baseUrl, "KEY").fetchSchema("unknown");
    }

    @Test(expected = RuntimeException.class)
    public void testFetchSchemaConnectionErrorThrows() {
        String url = baseUrl;
        server.stop(0);
        new SchemaFetcher(url, "KEY").fetchSchema("manufacturers");
    }

    @Test
    public void testDiscoverResources() {
        List<String> names = new SchemaFetcher(baseUrl + "/", "KEY").discoverResources();
        assertEquals(List.of("manufacturers", "Evil_Resource"), names);
    }

    @Test
    public void testFetchSchemaRestoresInterruptFlag() {
        assertInterruptRestored(() -> new SchemaFetcher(baseUrl, "KEY").fetchSchema("manufacturers"));
    }

    @Test
    public void testDiscoverResourcesRestoresInterruptFlag() {
        assertInterruptRestored(() -> new SchemaFetcher(baseUrl, "KEY").discoverResources());
    }

    private static void assertInterruptRestored(Runnable call) {
        Thread.currentThread().interrupt();
        try {
            call.run();
            fail("Expected RuntimeException");
        } catch (RuntimeException e) {
            assertTrue(e.getCause() instanceof InterruptedException);
            assertTrue("interrupt flag must be restored", Thread.currentThread().isInterrupted());
        } finally {
            Thread.interrupted();
        }
    }

    @Test
    public void testUrlWithoutAnyKeyFails() {
        assertEquals(1, CodegenCli.run(new String[]{"--url", baseUrl, "--resource", "manufacturers",
                "--package", "com.test"}, null));
        assertTrue(authHeaders.isEmpty());
    }

    @Test
    public void testWriteFailureReturnsError() throws IOException {
        File schema = tmp.newFile("manufacturer.xml");
        Files.write(schema.toPath(), MANUFACTURER_SCHEMA.getBytes(StandardCharsets.UTF_8));
        File notADirectory = tmp.newFile("out"); // a file where the output directory should be

        int code = CodegenCli.run(new String[]{"--schema", schema.getPath(), "--resource", "manufacturers",
                "--package", "com.test", "--output", notADirectory.getPath()}, null);

        assertEquals(1, code);
    }

    @Test
    public void testDiscoverResourcesHttpError() {
        assertDiscoveryFails(baseUrl + "/broken", "HTTP 500");
    }

    @Test
    public void testDiscoverResourcesInvalidXml() {
        assertDiscoveryFails(baseUrl + "/notxml", "Failed to parse resource list");
    }

    @Test
    public void testDiscoverResourcesConnectionError() {
        String url = baseUrl;
        server.stop(0);
        assertDiscoveryFails(url, "Resource discovery failed");
    }

    @Test
    public void testDiscoverResourcesWithoutApiElementIsEmpty() {
        assertTrue(new SchemaFetcher(baseUrl + "/noapi", "KEY").discoverResources().isEmpty());
    }

    private static void assertDiscoveryFails(String url, String expectedMessage) {
        try {
            new SchemaFetcher(url, "KEY").discoverResources();
            fail("Expected RuntimeException");
        } catch (RuntimeException e) {
            assertTrue(e.getMessage(), e.getMessage().contains(expectedMessage));
        }
    }

    private static String basicAuth(String key) {
        return "Basic " + java.util.Base64.getEncoder()
                .encodeToString((key + ":").getBytes(StandardCharsets.UTF_8));
    }

    private static long countFiles(Path dir) throws IOException {
        try (var stream = Files.walk(dir)) {
            return stream.filter(Files::isRegularFile).count();
        }
    }
}
