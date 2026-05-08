package com.esposte.prestajava.codegen;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilderFactory;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * Parses a PrestaShop synopsis-schema XML into a list of {@link FieldDescriptor}s.
 *
 * Detection rules (in priority order):
 * <ol>
 *   <li>Child {@code <language>} element → MULTI_LANG</li>
 *   <li>Field name is exactly {@code "id"} → INTEGER</li>
 *   <li>Field name starts with {@code "id_"} → INTEGER (foreign key)</li>
 *   <li>Field name is in the known boolean set → BOOLEAN</li>
 *   <li>Field name is in the known decimal set → DECIMAL</li>
 *   <li>Field name ends with {@code "_date"} or is {@code "date_add"}/{@code "date_upd"} → LOCAL_DATE_TIME</li>
 *   <li>Field name ends with {@code "date"} (e.g. {@code "available_date"}) → LOCAL_DATE</li>
 *   <li>Otherwise → STRING</li>
 * </ol>
 */
public class SchemaParser {

    private static final Set<String> BOOLEAN_FIELDS = Set.of(
            "active", "deleted", "on_sale", "online_only", "is_virtual", "gift",
            "recyclable", "newsletter", "optin", "show_price", "available_for_order",
            "show_condition", "indexed", "advanced_stock_management", "is_root_category",
            "customizable", "low_stock_alert"
    );

    private static final Set<String> DECIMAL_FIELDS = Set.of(
            "price", "wholesale_price", "eco_tax", "unit_price_ratio",
            "additional_shipping_cost", "weight", "width", "depth", "height",
            "carrier_tax_rate", "total_paid", "total_paid_tax_incl", "total_paid_tax_excl",
            "total_paid_real", "total_products", "total_products_wt", "total_discounts",
            "total_discounts_tax_incl", "total_discounts_tax_excl", "total_shipping",
            "total_shipping_tax_incl", "total_shipping_tax_excl", "total_wrapping",
            "total_wrapping_tax_incl", "total_wrapping_tax_excl", "conversion_rate",
            "outstanding_allow_amount", "reduction", "reduction_tax"
    );

    /**
     * Parses a synopsis-schema XML string and returns field descriptors.
     * The XML root is {@code <prestashop>} containing the entity element.
     * Synopsis attributes ({@code required}, {@code readOnly}, {@code maxSize},
     * {@code format}, {@code notFilterable}) are read from field element attributes.
     *
     * @param resource the resource name (used only for logging)
     * @param schemaXml the raw synopsis-schema XML
     */
    public List<FieldDescriptor> parse(String resource, String schemaXml) {
        // PrestaShop blank schemas use <0>...</0> as association placeholders, which is
        // invalid XML (element names cannot start with a digit). Strip them before parsing.
        String sanitized = schemaXml.replaceAll("<0[^>]*>.*?</0>", "").replaceAll("<0[^/]*/?>", "");
        Document doc;
        try {
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            dbf.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            doc = dbf.newDocumentBuilder()
                    .parse(new ByteArrayInputStream(sanitized.getBytes(StandardCharsets.UTF_8)));
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse schema XML for '" + resource + "': " + e.getMessage(), e);
        }

        Element root = doc.getDocumentElement(); // <prestashop>
        Element entityEl = firstChildElement(root); // e.g. <product>
        if (entityEl == null) {
            throw new RuntimeException("Schema XML for '" + resource + "' has no entity element under <prestashop>");
        }

        List<FieldDescriptor> fields = new ArrayList<>();
        NodeList children = entityEl.getChildNodes();
        for (int i = 0; i < children.getLength(); i++) {
            Node node = children.item(i);
            if (node.getNodeType() != Node.ELEMENT_NODE) continue;
            Element fieldEl = (Element) node;
            String xmlName = fieldEl.getNodeName();

            // Skip PrestaShop's associations block — handled separately if needed
            if ("associations".equals(xmlName)) continue;

            FieldDescriptor.FieldType type = detectType(xmlName, fieldEl);
            String javaName = toCamelCase(xmlName);
            if (JAVA_KEYWORDS.contains(javaName)) javaName = "ps" + Character.toUpperCase(javaName.charAt(0)) + javaName.substring(1);
            boolean required = boolAttr(fieldEl, "required");
            boolean readOnly = boolAttr(fieldEl, "readOnly") || boolAttr(fieldEl, "read_only");
            boolean notFilterable = boolAttr(fieldEl, "notFilterable");
            int maxSize = intAttr(fieldEl, "maxSize");
            String format = emptyToNull(fieldEl.getAttribute("format"));

            fields.add(new FieldDescriptor(xmlName, javaName, type, required, readOnly, notFilterable, maxSize, format));
        }
        return fields;
    }

    private FieldDescriptor.FieldType detectType(String xmlName, Element fieldEl) {
        // 1. Multilingual: has a <language> child element
        if (firstChildElement(fieldEl) != null &&
                "language".equals(firstChildElement(fieldEl).getNodeName())) {
            return FieldDescriptor.FieldType.MULTI_LANG;
        }

        // 2. ID fields
        if ("id".equals(xmlName) || xmlName.startsWith("id_") || xmlName.startsWith("current_state")) {
            return FieldDescriptor.FieldType.INTEGER;
        }

        // 3. Known boolean fields
        if (BOOLEAN_FIELDS.contains(xmlName)) {
            return FieldDescriptor.FieldType.BOOLEAN;
        }

        // 4. Known decimal fields
        if (DECIMAL_FIELDS.contains(xmlName)) {
            return FieldDescriptor.FieldType.DECIMAL;
        }

        // 5. Date-time fields
        if ("date_add".equals(xmlName) || "date_upd".equals(xmlName) || xmlName.endsWith("_date_time")) {
            return FieldDescriptor.FieldType.LOCAL_DATE_TIME;
        }

        // 6. Date fields
        if (xmlName.endsWith("_date") || xmlName.endsWith("date")) {
            return FieldDescriptor.FieldType.LOCAL_DATE;
        }

        return FieldDescriptor.FieldType.STRING;
    }

    private boolean boolAttr(Element el, String attr) {
        String v = el.getAttribute(attr);
        return "true".equalsIgnoreCase(v) || "1".equals(v);
    }

    private int intAttr(Element el, String attr) {
        String v = el.getAttribute(attr);
        if (v == null || v.isEmpty()) return -1;
        try { return Integer.parseInt(v); } catch (NumberFormatException e) { return -1; }
    }

    private String emptyToNull(String s) {
        return (s == null || s.isEmpty()) ? null : s;
    }

    /**
     * Converts PrestaShop snake_case XML names to Java camelCase.
     * Examples: {@code id_manufacturer} → {@code idManufacturer}, {@code date_add} → {@code dateAdd}
     */
    private static final Set<String> JAVA_KEYWORDS = new HashSet<>(Arrays.asList(
            "abstract","assert","boolean","break","byte","case","catch","char","class","const",
            "continue","default","do","double","else","enum","extends","final","finally","float",
            "for","goto","if","implements","import","instanceof","int","interface","long","native",
            "new","package","private","protected","public","return","short","static","strictfp",
            "super","switch","synchronized","this","throw","throws","transient","try","void",
            "volatile","while"));

    static String toCamelCase(String xmlName) {
        StringBuilder sb = new StringBuilder();
        boolean capitalizeNext = false;
        for (char c : xmlName.toCharArray()) {
            if (c == '_') {
                capitalizeNext = true;
            } else if (capitalizeNext) {
                sb.append(Character.toUpperCase(c));
                capitalizeNext = false;
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    private Element firstChildElement(Element parent) {
        NodeList nodes = parent.getChildNodes();
        for (int i = 0; i < nodes.getLength(); i++) {
            if (nodes.item(i).getNodeType() == Node.ELEMENT_NODE) {
                return (Element) nodes.item(i);
            }
        }
        return null;
    }
}
