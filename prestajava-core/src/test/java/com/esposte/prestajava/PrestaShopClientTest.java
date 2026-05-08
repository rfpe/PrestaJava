package com.esposte.prestajava;

import com.esposte.prestajava.core.MultiLangField;
import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.XmlHelper;
import com.github.tomakehurst.wiremock.junit.WireMockRule;
import org.junit.Rule;
import org.junit.Test;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.wireMockConfig;
import static org.junit.Assert.*;

/**
 * Integration tests for PrestaShopClient against a WireMock HTTP server.
 *
 * Each test stubs the relevant PrestaShop API endpoint and verifies the client
 * parses the response correctly and issues the expected HTTP call.
 */
public class PrestaShopClientTest {

    private static final int PORT = 59601;
    private static final String API_KEY = "TESTTOKEN";

    @Rule
    public WireMockRule wireMock = new WireMockRule(wireMockConfig().port(PORT));

    private final PrestaShopClient client = PrestaShopClient.builder()
            .baseUrl("http://localhost:" + PORT)
            .apiKey(API_KEY)
            .build();

    // ------------------------------------------------------------------
    // Minimal stub entity for testing
    // ------------------------------------------------------------------

    public static class StubProduct implements PSEntity {
        private Integer id;
        private String reference;
        private MultiLangField name;

        @Override public Integer getId() { return id; }
        @Override public void setId(Integer id) { this.id = id; }
        @Override public String resourceName() { return "products"; }

        @Override
        public Element toXml(Document doc) {
            Element el = doc.createElement("product");
            XmlHelper.writeInt(el, "id", id);
            XmlHelper.writeString(el, "reference", reference);
            XmlHelper.writeMultiLang(el, "name", name);
            return el;
        }

        @Override
        public void fromXml(Element el) {
            this.id = XmlHelper.readInt(el, "id");
            this.reference = XmlHelper.readString(el, "reference");
            this.name = XmlHelper.readMultiLang(el, "name");
        }

        public String getReference() { return reference; }
        public void setReference(String reference) { this.reference = reference; }
        public MultiLangField getName() { return name; }
        public void setName(MultiLangField name) { this.name = name; }
    }

    // ------------------------------------------------------------------
    // GET
    // ------------------------------------------------------------------

    @Test
    public void testGetProduct() {
        wireMock.stubFor(get(urlPathEqualTo("/api/products/22"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/xml")
                        .withBody(productXml(22, "REF-022", "Apple"))));

        StubProduct product = client.resource(StubProduct.class).get(22);

        assertEquals(Integer.valueOf(22), product.getId());
        assertEquals("REF-022", product.getReference());
        assertEquals("Apple", product.getName().get(1));

        verify(getRequestedFor(urlPathEqualTo("/api/products/22"))
                .withHeader("Authorization", containing("Basic")));
    }

    // ------------------------------------------------------------------
    // LIST
    // ------------------------------------------------------------------

    @Test
    public void testListProductIds() {
        wireMock.stubFor(get(urlPathEqualTo("/api/products"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/xml")
                        .withBody(idListXml("products", 1, 2, 3))));

        List<Integer> ids = client.resource(StubProduct.class).list();

        assertEquals(3, ids.size());
        assertTrue(ids.contains(1));
        assertTrue(ids.contains(2));
        assertTrue(ids.contains(3));
    }

    // ------------------------------------------------------------------
    // DELETE
    // ------------------------------------------------------------------

    @Test
    public void testDeleteProduct() {
        wireMock.stubFor(delete(urlPathEqualTo("/api/products/42"))
                .willReturn(aResponse().withStatus(200)));

        client.resource(StubProduct.class).delete(42);

        verify(deleteRequestedFor(urlPathEqualTo("/api/products/42")));
    }

    // ------------------------------------------------------------------
    // FILTER
    // ------------------------------------------------------------------

    @Test
    public void testFilterProducts() {
        wireMock.stubFor(get(urlPathEqualTo("/api/products"))
                .withQueryParam("filter[reference]", equalTo("[REF-022]"))
                .withQueryParam("display", equalTo("full"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/xml")
                        .withBody(productListXml(22, "REF-022", "Apple"))));

        List<StubProduct> results = client.resource(StubProduct.class)
                .filter()
                .where("reference", "REF-022")
                .display("full")
                .fetch();

        assertEquals(1, results.size());
        assertEquals("REF-022", results.get(0).getReference());
    }

    // ------------------------------------------------------------------
    // CREATE
    // ------------------------------------------------------------------

    @Test
    public void testCreateProduct() {
        wireMock.stubFor(post(urlPathEqualTo("/api/products"))
                .willReturn(aResponse()
                        .withStatus(201)
                        .withHeader("Content-Type", "application/xml")
                        .withBody(productXml(99, "NEW-099", "New Product"))));

        StubProduct product = new StubProduct();
        product.setReference("NEW-099");
        product.setName(MultiLangField.of(1, "New Product"));

        StubProduct created = client.resource(StubProduct.class).create(product);

        assertEquals(Integer.valueOf(99), created.getId());
        assertEquals("NEW-099", created.getReference());
        assertEquals("New Product", created.getName().get(1));

        verify(postRequestedFor(urlPathEqualTo("/api/products"))
                .withRequestBody(containing("<reference>NEW-099</reference>")));
    }

    // ------------------------------------------------------------------
    // UPDATE
    // ------------------------------------------------------------------

    @Test
    public void testUpdateProduct() {
        wireMock.stubFor(put(urlPathEqualTo("/api/products/22"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/xml")
                        .withBody(productXml(22, "REF-022-UPDATED", "Apple Updated"))));

        StubProduct product = new StubProduct();
        product.setId(22);
        product.setReference("REF-022-UPDATED");
        product.setName(MultiLangField.of(1, "Apple Updated"));

        StubProduct updated = client.resource(StubProduct.class).update(product);

        assertEquals(Integer.valueOf(22), updated.getId());
        assertEquals("REF-022-UPDATED", updated.getReference());

        verify(putRequestedFor(urlPathEqualTo("/api/products/22"))
                .withRequestBody(containing("<reference>REF-022-UPDATED</reference>")));
    }

    // ------------------------------------------------------------------
    // IMAGE UPLOAD
    // ------------------------------------------------------------------

    @Test
    public void testUploadImage() throws IOException {
        wireMock.stubFor(post(urlPathEqualTo("/api/images/products/22"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/xml")
                        .withBody("<prestashop><image><id>5</id></image></prestashop>")));

        File tmpImage = File.createTempFile("test-image", ".jpg");
        tmpImage.deleteOnExit();
        Files.write(tmpImage.toPath(), new byte[]{(byte) 0xFF, (byte) 0xD8, (byte) 0xFF}); // minimal JPEG header

        PrestaShopClient client = PrestaShopClient.builder()
                .baseUrl("http://localhost:" + PORT)
                .apiKey(API_KEY)
                .build();
        String response = client.uploadImage("images/products/22", tmpImage);

        assertNotNull(response);
        assertTrue(response.contains("<image>"));

        verify(postRequestedFor(urlPathEqualTo("/api/images/products/22"))
                .withHeader("Content-Type", containing("multipart/form-data")));
    }

    // ------------------------------------------------------------------
    // XML helpers for stubs
    // ------------------------------------------------------------------

    private String productXml(int id, String reference, String name) {
        return "<?xml version=\"1.0\" encoding=\"UTF-8\"?>" +
                "<prestashop>" +
                "<product>" +
                "<id>" + id + "</id>" +
                "<reference>" + reference + "</reference>" +
                "<name><language id=\"1\">" + name + "</language></name>" +
                "</product>" +
                "</prestashop>";
    }

    private String productListXml(int id, String reference, String name) {
        return "<?xml version=\"1.0\" encoding=\"UTF-8\"?>" +
                "<prestashop>" +
                "<products>" +
                "<product>" +
                "<id>" + id + "</id>" +
                "<reference>" + reference + "</reference>" +
                "<name><language id=\"1\">" + name + "</language></name>" +
                "</product>" +
                "</products>" +
                "</prestashop>";
    }

    private String idListXml(String resource, int... ids) {
        StringBuilder sb = new StringBuilder();
        sb.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
        sb.append("<prestashop><").append(resource).append(">");
        for (int id : ids) {
            sb.append("<product id=\"").append(id).append("\"/>");
        }
        sb.append("</").append(resource).append("></prestashop>");
        return sb.toString();
    }
}
