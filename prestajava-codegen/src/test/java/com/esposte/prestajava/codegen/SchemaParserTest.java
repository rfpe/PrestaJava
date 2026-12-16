package com.esposte.prestajava.codegen;

import org.junit.Test;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.junit.Assert.*;

public class SchemaParserTest {

    private static final String PRODUCT_SCHEMA = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>" +
            "<prestashop>" +
            "<product>" +
            "<id readOnly=\"true\"/>" +
            "<id_manufacturer required=\"true\"/>" +
            "<active/>" +
            "<price/>" +
            "<reference maxSize=\"64\" format=\"isReference\"/>" +
            "<date_add readOnly=\"true\"/>" +
            "<available_date/>" +
            "<manufacturer_name readOnly=\"true\" notFilterable=\"true\"/>" +
            "<name required=\"true\"><language id=\"1\"/></name>" +
            "<description><language id=\"1\"/></description>" +
            "</product>" +
            "</prestashop>";

    @Test
    public void testParsesExpectedFieldCount() {
        SchemaParser parser = new SchemaParser();
        List<FieldDescriptor> fields = parser.parse("products", PRODUCT_SCHEMA);
        // "name" and "description" are multilang; the rest are scalars (10 total with manufacturer_name)
        assertEquals(10, fields.size());
    }

    @Test
    public void testIdFieldIsInteger() {
        Map<String, FieldDescriptor> byName = parseByJavaName(PRODUCT_SCHEMA);
        assertEquals(FieldDescriptor.FieldType.INTEGER, byName.get("id").getType());
    }

    @Test
    public void testForeignKeyIsInteger() {
        Map<String, FieldDescriptor> byName = parseByJavaName(PRODUCT_SCHEMA);
        assertEquals(FieldDescriptor.FieldType.INTEGER, byName.get("idManufacturer").getType());
    }

    @Test
    public void testKnownBooleanField() {
        Map<String, FieldDescriptor> byName = parseByJavaName(PRODUCT_SCHEMA);
        assertEquals(FieldDescriptor.FieldType.BOOLEAN, byName.get("active").getType());
    }

    @Test
    public void testKnownDecimalField() {
        Map<String, FieldDescriptor> byName = parseByJavaName(PRODUCT_SCHEMA);
        assertEquals(FieldDescriptor.FieldType.DECIMAL, byName.get("price").getType());
    }

    @Test
    public void testStringField() {
        Map<String, FieldDescriptor> byName = parseByJavaName(PRODUCT_SCHEMA);
        assertEquals(FieldDescriptor.FieldType.STRING, byName.get("reference").getType());
    }

    @Test
    public void testDateTimeField() {
        Map<String, FieldDescriptor> byName = parseByJavaName(PRODUCT_SCHEMA);
        assertEquals(FieldDescriptor.FieldType.LOCAL_DATE_TIME, byName.get("dateAdd").getType());
    }

    @Test
    public void testDateField() {
        Map<String, FieldDescriptor> byName = parseByJavaName(PRODUCT_SCHEMA);
        assertEquals(FieldDescriptor.FieldType.LOCAL_DATE, byName.get("availableDate").getType());
    }

    @Test
    public void testMultiLangField() {
        Map<String, FieldDescriptor> byName = parseByJavaName(PRODUCT_SCHEMA);
        assertEquals(FieldDescriptor.FieldType.MULTI_LANG, byName.get("name").getType());
        assertEquals(FieldDescriptor.FieldType.MULTI_LANG, byName.get("description").getType());
    }

    @Test
    public void testReadOnlyAttribute() {
        Map<String, FieldDescriptor> byName = parseByJavaName(PRODUCT_SCHEMA);
        assertTrue(byName.get("id").isReadOnly());
        assertTrue(byName.get("dateAdd").isReadOnly());
        assertTrue(byName.get("manufacturerName").isReadOnly());
        assertFalse(byName.get("active").isReadOnly());
    }

    @Test
    public void testRequiredAttribute() {
        Map<String, FieldDescriptor> byName = parseByJavaName(PRODUCT_SCHEMA);
        assertTrue(byName.get("idManufacturer").isRequired());
        assertTrue(byName.get("name").isRequired());
        assertFalse(byName.get("reference").isRequired());
    }

    @Test
    public void testMaxSizeAndFormat() {
        Map<String, FieldDescriptor> byName = parseByJavaName(PRODUCT_SCHEMA);
        assertEquals(64, byName.get("reference").getMaxSize());
        assertEquals("isReference", byName.get("reference").getFormat());
        assertEquals(-1, byName.get("active").getMaxSize());
        assertNull(byName.get("active").getFormat());
    }

    @Test
    public void testNotFilterable() {
        Map<String, FieldDescriptor> byName = parseByJavaName(PRODUCT_SCHEMA);
        assertTrue(byName.get("manufacturerName").isNotFilterable());
        assertFalse(byName.get("reference").isNotFilterable());
    }

    @Test
    public void testToCamelCase() {
        assertEquals("idManufacturer", SchemaParser.toCamelCase("id_manufacturer"));
        assertEquals("dateAdd", SchemaParser.toCamelCase("date_add"));
        assertEquals("id", SchemaParser.toCamelCase("id"));
        assertEquals("linkRewrite", SchemaParser.toCamelCase("link_rewrite"));
    }

    private Map<String, FieldDescriptor> parseByJavaName(String schemaXml) {
        return new SchemaParser().parse("products", schemaXml).stream()
                .collect(Collectors.toMap(FieldDescriptor::getJavaName, f -> f));
    }

    // -------------------------------------------------------------------------
    // Edge cases
    // -------------------------------------------------------------------------

    private static String wrap(String fields) {
        return "<prestashop><product>" + fields + "</product></prestashop>";
    }

    @Test(expected = RuntimeException.class)
    public void testMalformedXmlThrows() {
        new SchemaParser().parse("products", "<prestashop><product>");
    }

    @Test
    public void testEmptyEnvelopeThrows() {
        try {
            new SchemaParser().parse("products", "<prestashop>  </prestashop>");
            fail("Expected RuntimeException");
        } catch (RuntimeException e) {
            assertTrue(e.getMessage().contains("no entity element"));
        }
    }

    @Test(expected = RuntimeException.class)
    public void testDoctypeRejected() {
        new SchemaParser().parse("products",
                "<!DOCTYPE x [<!ENTITY e SYSTEM \"file:///etc/passwd\">]><prestashop><product><a>&e;</a></product></prestashop>");
    }

    @Test
    public void testNumericPlaceholderElementsStripped() {
        Map<String, FieldDescriptor> f = parseByJavaName(
                wrap("<reference/><0 id=\"x\"><a/></0><0/>"));
        assertEquals(1, f.size());
        assertTrue(f.containsKey("reference"));
    }

    @Test
    public void testAssociationsSkippedAndTextIgnored() {
        Map<String, FieldDescriptor> f = parseByJavaName(
                wrap("\n  <reference/>\n  <associations><categories/></associations>\n"));
        assertEquals(1, f.size());
    }

    @Test
    public void testJavaKeywordRenamed() {
        Map<String, FieldDescriptor> f = parseByJavaName(wrap("<class/><new/>"));
        assertEquals("class", f.get("psClass").getXmlName());
        assertTrue(f.containsKey("psNew"));
    }

    @Test
    public void testAttributeVariants() {
        Map<String, FieldDescriptor> f = parseByJavaName(wrap(
                "<a required=\"1\" read_only=\"1\" maxSize=\"abc\"/>"
                + "<b required=\"TRUE\" readOnly=\"false\" notFilterable=\"true\" format=\"\"/>"));
        assertTrue(f.get("a").isRequired());
        assertTrue(f.get("a").isReadOnly());
        assertEquals(-1, f.get("a").getMaxSize());
        assertTrue(f.get("b").isRequired());
        assertFalse(f.get("b").isReadOnly());
        assertTrue(f.get("b").isNotFilterable());
        assertNull(f.get("b").getFormat());
    }

    @Test
    public void testTypeDetectionEdgeCases() {
        Map<String, FieldDescriptor> f = parseByJavaName(wrap(
                "<current_state/><delivery_date_time/><deliverydate/><date_upd/><address><street/></address>"));
        assertEquals(FieldDescriptor.FieldType.INTEGER, f.get("currentState").getType());
        assertEquals(FieldDescriptor.FieldType.LOCAL_DATE_TIME, f.get("deliveryDateTime").getType());
        assertEquals(FieldDescriptor.FieldType.LOCAL_DATE, f.get("deliverydate").getType());
        assertEquals(FieldDescriptor.FieldType.LOCAL_DATE_TIME, f.get("dateUpd").getType());
        // A child element that is not <language> does not make the field multilingual
        assertEquals(FieldDescriptor.FieldType.STRING, f.get("address").getType());
    }
}
