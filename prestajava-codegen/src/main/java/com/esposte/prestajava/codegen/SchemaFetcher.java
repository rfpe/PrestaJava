package com.esposte.prestajava.codegen;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilderFactory;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

/**
 * Fetches PrestaShop schema XML either from a live shop or a local file.
 *
 * Live shop:  {@code GET /api/{resource}?schema=synopsis} returns field names, multilang markers,
 *             and validation metadata (required, readOnly, maxSize, format, notFilterable).
 * Local file: reads a previously saved schema XML from disk.
 *
 * To discover all available resources: {@code GET /api} returns an XML listing of resource names.
 */
public class SchemaFetcher {

    private final String baseUrl;
    private final String apiKey;
    private final HttpClient httpClient;

    /** For live fetching. */
    public SchemaFetcher(String baseUrl, String apiKey) {
        this.baseUrl = baseUrl.endsWith("/") ? baseUrl : baseUrl + "/";
        this.apiKey = apiKey;
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(15))
                .build();
    }

    /** For local file mode — no HTTP needed. */
    public SchemaFetcher() {
        this.baseUrl = null;
        this.apiKey = null;
        this.httpClient = null;
    }

    /**
     * Fetches the blank schema for one resource from the live shop.
     * @param resource e.g. "products", "categories"
     */
    public String fetchSchema(String resource) {
        String url = baseUrl + "api/" + resource + "?schema=synopsis";
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Authorization", basicAuth())
                    .header("Accept", "application/xml")
                    .GET()
                    .build();
            HttpResponse<String> response = httpClient.send(request,
                    HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
            if (response.statusCode() != 200) {
                throw new RuntimeException("Schema fetch failed for '" + resource
                        + "': HTTP " + response.statusCode());
            }
            return response.body();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Interrupted while fetching schema for '" + resource + "'", e);
        } catch (IOException e) {
            throw new RuntimeException("Failed to fetch schema for '" + resource + "': " + e.getMessage(), e);
        }
    }

    /** Reads a schema XML from a local file. */
    public String fetchSchemaFromFile(Path path) throws IOException {
        return Files.readString(path, StandardCharsets.UTF_8);
    }

    /**
     * Discovers all available resource names by calling {@code GET /api}.
     * Returns names such as "products", "categories", "customers", etc.
     */
    public List<String> discoverResources() {
        String url = baseUrl + "api/";
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Authorization", basicAuth())
                    .header("Accept", "application/xml")
                    .GET()
                    .build();
            HttpResponse<String> response = httpClient.send(request,
                    HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
            if (response.statusCode() != 200) {
                throw new RuntimeException("Resource discovery failed: HTTP " + response.statusCode());
            }
            return parseResourceNames(response.body());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Interrupted during resource discovery", e);
        } catch (IOException e) {
            throw new RuntimeException("Resource discovery failed: " + e.getMessage(), e);
        }
    }

    private List<String> parseResourceNames(String xml) {
        List<String> names = new ArrayList<>();
        try {
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            dbf.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            Document doc = dbf.newDocumentBuilder()
                    .parse(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)));
            Element api = (Element) doc.getElementsByTagName("api").item(0);
            if (api != null) {
                NodeList children = api.getChildNodes();
                for (int i = 0; i < children.getLength(); i++) {
                    if (children.item(i).getNodeType() == org.w3c.dom.Node.ELEMENT_NODE) {
                        names.add(children.item(i).getNodeName());
                    }
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse resource list: " + e.getMessage(), e);
        }
        return names;
    }

    private String basicAuth() {
        String credentials = apiKey + ":";
        return "Basic " + Base64.getEncoder()
                .encodeToString(credentials.getBytes(StandardCharsets.UTF_8));
    }
}
