package com.esposte.prestajava.core;

import org.junit.Test;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import java.math.BigDecimal;

import static org.junit.Assert.*;

public class XmlHelperTest {

    @Test
    public void testWriteAndReadString() {
        Document doc = XmlHelper.newDocument();
        Element root = doc.createElement("product");
        doc.appendChild(root);

        XmlHelper.writeString(root, "reference", "REF-001");
        assertEquals("REF-001", XmlHelper.readString(root, "reference"));
    }

    @Test
    public void testWriteAndReadInt() {
        Document doc = XmlHelper.newDocument();
        Element root = doc.createElement("product");
        doc.appendChild(root);

        XmlHelper.writeInt(root, "id_manufacturer", 42);
        assertEquals(Integer.valueOf(42), XmlHelper.readInt(root, "id_manufacturer"));
    }

    @Test
    public void testWriteAndReadBoolean() {
        Document doc = XmlHelper.newDocument();
        Element root = doc.createElement("product");
        doc.appendChild(root);

        XmlHelper.writeBoolean(root, "active", true);
        assertEquals(Boolean.TRUE, XmlHelper.readBoolean(root, "active"));

        XmlHelper.writeBoolean(root, "online_only", false);
        assertEquals(Boolean.FALSE, XmlHelper.readBoolean(root, "online_only"));

        XmlHelper.writeBoolean(root, "on_sale", null);
        assertNull("null writes nothing", XmlHelper.firstChild(root, "on_sale"));
        assertNull("null must round-trip as null, not false", XmlHelper.readBoolean(root, "on_sale"));
        assertNull(XmlHelper.readBoolean(root, "missing"));
    }

    @Test
    public void testWriteAndReadDecimal() {
        Document doc = XmlHelper.newDocument();
        Element root = doc.createElement("product");
        doc.appendChild(root);

        XmlHelper.writeDecimal(root, "price", new BigDecimal("19.99"));
        assertEquals(new BigDecimal("19.99"), XmlHelper.readDecimal(root, "price"));
    }

    @Test
    public void testWriteAndReadMultiLang() {
        Document doc = XmlHelper.newDocument();
        Element root = doc.createElement("product");
        doc.appendChild(root);

        MultiLangField name = MultiLangField.of(1, "Apple").with(2, "Maçã");
        XmlHelper.writeMultiLang(root, "name", name);

        MultiLangField parsed = XmlHelper.readMultiLang(root, "name");
        assertEquals("Apple", parsed.get(1));
        assertEquals("Maçã", parsed.get(2));
    }

    @Test
    public void testReadMissingFieldReturnsNull() {
        Document doc = XmlHelper.newDocument();
        Element root = doc.createElement("product");
        doc.appendChild(root);

        assertNull(XmlHelper.readString(root, "nonexistent"));
        assertNull(XmlHelper.readInt(root, "nonexistent"));
    }

    @Test
    public void testWrapAndUnwrapEnvelope() {
        Document doc = XmlHelper.newDocument();
        Element product = doc.createElement("product");
        doc.appendChild(product);
        XmlHelper.writeString(product, "reference", "REF-042");

        Document envelope = XmlHelper.wrapEnvelope(product);
        assertEquals("prestashop", envelope.getDocumentElement().getNodeName());

        Element unwrapped = XmlHelper.unwrapEnvelope(envelope);
        assertNotNull(unwrapped);
        assertEquals("product", unwrapped.getNodeName());
        assertEquals("REF-042", XmlHelper.readString(unwrapped, "reference"));
    }

    @Test
    public void testParseAndToString() {
        String xml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><prestashop><product><id>1</id></product></prestashop>";
        Document doc = XmlHelper.parse(xml);
        assertNotNull(doc);
        Element entity = XmlHelper.unwrapEnvelope(doc);
        assertNotNull(entity);
        assertEquals("product", entity.getNodeName());
        assertEquals(Integer.valueOf(1), XmlHelper.readInt(entity, "id"));
    }

    @Test
    public void testStringTrimsWhitespace() {
        Document doc = XmlHelper.newDocument();
        Element root = doc.createElement("product");
        doc.appendChild(root);

        XmlHelper.writeString(root, "name", "  trimmed  ");
        // Direct text content is written as-is; reading trims
        assertEquals("trimmed", XmlHelper.readString(root, "name"));
    }

    @Test
    public void testNullValuesWriteNothing() {
        org.w3c.dom.Document doc = XmlHelper.newDocument();
        org.w3c.dom.Element root = doc.createElement("product");
        XmlHelper.writeString(root, "reference", null);
        XmlHelper.writeInt(root, "id_supplier", null);
        XmlHelper.writeDecimal(root, "price", null);
        XmlHelper.writeMultiLang(root, "name", null);
        XmlHelper.writeMultiLang(root, "description", MultiLangField.empty());
        assertFalse(root.hasChildNodes());

        XmlHelper.writeString(root, "reference", "");
        assertEquals("an explicit empty string is still sent", "", XmlHelper.readString(root, "reference"));
    }

    @Test
    public void testReadBooleanEmptyElementIsNull() {
        org.w3c.dom.Element el = XmlHelper.parse("<p><active></active></p>").getDocumentElement();
        assertNull(XmlHelper.readBoolean(el, "active"));
    }
}
