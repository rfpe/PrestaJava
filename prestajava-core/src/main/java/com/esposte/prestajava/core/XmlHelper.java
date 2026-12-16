package com.esposte.prestajava.core;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.ByteArrayInputStream;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;

/**
 * DOM-based XML utilities used by generated entity classes and the HTTP layer.
 * All methods are null-safe: missing elements are returned as null rather than throwing.
 */
public final class XmlHelper {

    private XmlHelper() {}

    // -------------------------------------------------------------------------
    // Document creation & parsing
    // -------------------------------------------------------------------------

    public static Document newDocument() {
        try {
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            dbf.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            return dbf.newDocumentBuilder().newDocument();
        } catch (Exception e) {
            throw new RuntimeException("Failed to create XML document", e);
        }
    }

    public static Document parse(String xml) {
        try {
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            dbf.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            DocumentBuilder db = dbf.newDocumentBuilder();
            return db.parse(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)));
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse XML", e);
        }
    }

    public static String toString(Document doc) {
        try {
            Transformer transformer = newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            StringWriter writer = new StringWriter();
            transformer.transform(new DOMSource(doc), new StreamResult(writer));
            return writer.toString();
        } catch (Exception e) {
            throw new RuntimeException("Failed to serialize XML document", e);
        }
    }

    public static String toString(Element element) {
        try {
            Transformer transformer = newTransformer();
            StringWriter writer = new StringWriter();
            transformer.transform(new DOMSource(element), new StreamResult(writer));
            return writer.toString();
        } catch (Exception e) {
            throw new RuntimeException("Failed to serialize XML element", e);
        }
    }

    /** Creates a UTF-8 transformer that cannot load external DTDs or stylesheets (XXE). */
    private static Transformer newTransformer() throws Exception {
        TransformerFactory factory = TransformerFactory.newInstance();
        factory.setAttribute(XMLConstants.ACCESS_EXTERNAL_DTD, "");
        factory.setAttribute(XMLConstants.ACCESS_EXTERNAL_STYLESHEET, "");
        Transformer transformer = factory.newTransformer();
        transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
        return transformer;
    }

    // -------------------------------------------------------------------------
    // Reading helpers (element → Java type)
    // -------------------------------------------------------------------------

    public static String readString(Element parent, String tagName) {
        Element child = firstChild(parent, tagName);
        if (child == null) return null;
        String text = child.getTextContent();
        return (text != null) ? text.trim() : null;
    }

    public static Integer readInt(Element parent, String tagName) {
        String text = readString(parent, tagName);
        if (text == null || text.isEmpty()) return null;
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static Boolean readBoolean(Element parent, String tagName) {
        String text = readString(parent, tagName);
        // Empty element = unset, consistent with readInt/readDecimal (and with writeBoolean(null))
        if (text == null || text.isEmpty()) return null;
        return "1".equals(text) || "true".equalsIgnoreCase(text);
    }

    public static BigDecimal readDecimal(Element parent, String tagName) {
        String text = readString(parent, tagName);
        if (text == null || text.isEmpty()) return null;
        try {
            return new BigDecimal(text);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /**
     * Reads a multilingual field.
     *
     * Expected XML:
     * <pre>{@code
     * <tagName>
     *   <language id="1">value</language>
     * </tagName>
     * }</pre>
     */
    public static MultiLangField readMultiLang(Element parent, String tagName) {
        Element wrapper = firstChild(parent, tagName);
        if (wrapper == null) return MultiLangField.empty();

        MultiLangField field = MultiLangField.empty();
        NodeList langs = wrapper.getElementsByTagName("language");
        for (int i = 0; i < langs.getLength(); i++) {
            Element lang = (Element) langs.item(i);
            String idAttr = lang.getAttribute("id");
            if (idAttr != null && !idAttr.isEmpty()) {
                try {
                    int langId = Integer.parseInt(idAttr);
                    String value = lang.getTextContent();
                    field = field.with(langId, value != null ? value.trim() : "");
                } catch (NumberFormatException ignored) {}
            }
        }
        return field;
    }

    // -------------------------------------------------------------------------
    // Writing helpers (Java type → element)
    // -------------------------------------------------------------------------

    // A null value writes nothing. PrestaShop's PUT gives an omitted field its default value,
    // which keeps a null as null; an empty element would be stored as "" or 0 instead (e.g. a
    // combination's low_stock_threshold would change from unset to 0 on every update()).

    public static void writeString(Element parent, String tagName, String value) {
        if (value == null) return;
        Element child = parent.getOwnerDocument().createElement(tagName);
        child.setTextContent(value);
        parent.appendChild(child);
    }

    public static void writeInt(Element parent, String tagName, Integer value) {
        writeString(parent, tagName, value != null ? value.toString() : null);
    }

    public static void writeBoolean(Element parent, String tagName, Boolean value) {
        writeString(parent, tagName, value == null ? null : (value ? "1" : "0"));
    }

    public static void writeDecimal(Element parent, String tagName, BigDecimal value) {
        writeString(parent, tagName, value != null ? value.toPlainString() : null);
    }

    /**
     * Writes a multilingual field. A null or empty field writes nothing.
     *
     * Output XML:
     * <pre>{@code
     * <tagName>
     *   <language id="1">value</language>
     * </tagName>
     * }</pre>
     */
    public static void writeMultiLang(Element parent, String tagName, MultiLangField field) {
        if (field == null || field.asMap().isEmpty()) return;
        Document doc = parent.getOwnerDocument();
        Element wrapper = doc.createElement(tagName);
        field.asMap().forEach((langId, value) -> {
            Element lang = doc.createElement("language");
            lang.setAttribute("id", String.valueOf(langId));
            if (value != null) lang.setTextContent(value);
            wrapper.appendChild(lang);
        });
        parent.appendChild(wrapper);
    }

    // -------------------------------------------------------------------------
    // Internal utilities
    // -------------------------------------------------------------------------

    /** Returns the first direct child element with the given tag, or null. */
    public static Element firstChild(Element parent, String tagName) {
        if (parent == null) return null;
        NodeList nodes = parent.getChildNodes();
        for (int i = 0; i < nodes.getLength(); i++) {
            Node node = nodes.item(i);
            if (node.getNodeType() == Node.ELEMENT_NODE && tagName.equals(node.getNodeName())) {
                return (Element) node;
            }
        }
        return null;
    }

    /**
     * Finds the root entity element inside a PrestaShop API response.
     * Response envelope: {@code <prestashop><product>...</product></prestashop>}
     */
    public static Element unwrapEnvelope(Document doc) {
        Element root = doc.getDocumentElement(); // <prestashop>
        NodeList children = root.getChildNodes();
        for (int i = 0; i < children.getLength(); i++) {
            if (children.item(i).getNodeType() == Node.ELEMENT_NODE) {
                return (Element) children.item(i);
            }
        }
        return null;
    }

    /**
     * Wraps an entity element in a {@code <prestashop>} envelope for POST/PUT requests.
     */
    public static Document wrapEnvelope(Element entityElement) {
        Document doc = newDocument();
        Element prestashop = doc.createElement("prestashop");
        doc.appendChild(prestashop);
        prestashop.appendChild(doc.importNode(entityElement, true));
        return doc;
    }
}
