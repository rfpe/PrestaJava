package com.esposte.prestajava.codegen;

import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

public class EntityGeneratorTest {

    @Test
    public void testGeneratedSourceContainsPackage() {
        String source = generate();
        assertTrue(source.contains("package com.example.entities;"));
    }

    @Test
    public void testGeneratedSourceImplementsPSEntity() {
        assertTrue(generate().contains("implements PSEntity"));
    }

    @Test
    public void testGeneratedSourceContainsResourceName() {
        assertTrue(generate().contains("return \"products\";"));
    }

    @Test
    public void testGeneratedSourceContainsFieldDeclarations() {
        String source = generate();
        assertTrue(source.contains("private Integer id;"));
        assertTrue(source.contains("private String reference;"));
        assertTrue(source.contains("private MultiLangField name;"));
    }

    @Test
    public void testGeneratedSourceContainsXmlReadCalls() {
        String source = generate();
        assertTrue(source.contains("XmlHelper.readInt(el, \"id\")"));
        assertTrue(source.contains("XmlHelper.readString(el, \"reference\")"));
        assertTrue(source.contains("XmlHelper.readMultiLang(el, \"name\")"));
    }

    @Test
    public void testGeneratedSourceContainsXmlWriteCalls() {
        String source = generate();
        assertTrue(source.contains("XmlHelper.writeInt(el, \"id\""));
        assertTrue(source.contains("XmlHelper.writeString(el, \"reference\""));
        assertTrue(source.contains("XmlHelper.writeMultiLang(el, \"name\""));
    }

    @Test
    public void testReadOnlyFieldsExcludedFromToXml() {
        String source = generateWithReadOnly();
        // computed_field is readOnly — must not appear in toXml
        assertFalse(source.contains("XmlHelper.writeString(el, \"computed_field\""));
        // but it must still be readable from XML
        assertTrue(source.contains("XmlHelper.readString(el, \"computed_field\")"));
    }

    @Test
    public void testValidateMethodGenerated() {
        String source = generateWithReadOnly();
        assertTrue(source.contains("public void validate()"));
        // required field check
        assertTrue(source.contains("'name' is required"));
        // maxSize check
        assertTrue(source.contains("'reference' exceeds max length of 64"));
    }

    @Test
    public void testGeneratedSourceHasGettersAndSetters() {
        String source = generate();
        assertTrue(source.contains("public String getReference()"));
        assertTrue(source.contains("public void setReference("));
    }

    @Test
    public void testToClassName() {
        assertEquals("Product", EntityGenerator.toClassName("products"));
        assertEquals("Category", EntityGenerator.toClassName("categories"));
        assertEquals("Address", EntityGenerator.toClassName("addresses"));
        assertEquals("StockAvailable", EntityGenerator.toClassName("stock_availables"));
    }

    @Test
    public void testToSingular() {
        assertEquals("product", EntityGenerator.toSingular("products"));
        assertEquals("category", EntityGenerator.toSingular("categories"));
        assertEquals("address", EntityGenerator.toSingular("addresses"));
    }

    private String generate() {
        List<FieldDescriptor> fields = Arrays.asList(
                new FieldDescriptor("id", "id", FieldDescriptor.FieldType.INTEGER, false),
                new FieldDescriptor("reference", "reference", FieldDescriptor.FieldType.STRING, false),
                new FieldDescriptor("name", "name", FieldDescriptor.FieldType.MULTI_LANG, true)
        );
        return new EntityGenerator().generate("com.example.entities", "products", fields);
    }

    private String generateWithReadOnly() {
        List<FieldDescriptor> fields = Arrays.asList(
                new FieldDescriptor("id", "id", FieldDescriptor.FieldType.INTEGER, false, true, false, -1, null),
                new FieldDescriptor("reference", "reference", FieldDescriptor.FieldType.STRING, false, false, false, 64, "isReference"),
                new FieldDescriptor("name", "name", FieldDescriptor.FieldType.MULTI_LANG, true, false, false, -1, null),
                new FieldDescriptor("computed_field", "computedField", FieldDescriptor.FieldType.STRING, false, true, true, -1, null)
        );
        return new EntityGenerator().generate("com.example.entities", "products", fields);
    }

    // -------------------------------------------------------------------------
    // Edge cases
    // -------------------------------------------------------------------------

    @Test
    public void testIdDeclaredWhenSchemaHasNoIdField() {
        String src = new EntityGenerator().generate("p", "tags",
                Arrays.asList(new FieldDescriptor("name", "name", FieldDescriptor.FieldType.STRING, false)));
        assertTrue(src.contains("private Integer id;"));
        assertTrue(src.contains("public class Tag implements PSEntity"));
    }

    @Test
    public void testValidateWithoutConstraintsHasComment() {
        String src = new EntityGenerator().generate("p", "tags",
                Arrays.asList(new FieldDescriptor("name", "name", FieldDescriptor.FieldType.STRING, false)));
        assertTrue(src.contains("// no required fields or size constraints defined for this resource"));
    }

    @Test
    public void testMultiLangImportOnlyWhenUsed() {
        String plain = new EntityGenerator().generate("p", "tags",
                Arrays.asList(new FieldDescriptor("name", "name", FieldDescriptor.FieldType.STRING, false)));
        assertFalse(plain.contains("import com.esposte.prestajava.core.MultiLangField;"));
        String multi = new EntityGenerator().generate("p", "tags",
                Arrays.asList(new FieldDescriptor("name", "name", FieldDescriptor.FieldType.MULTI_LANG, false)));
        assertTrue(multi.contains("import com.esposte.prestajava.core.MultiLangField;"));
    }

    @Test
    public void testMaxSizeIgnoredForNonStringFields() {
        String src = new EntityGenerator().generate("p", "products", Arrays.asList(
                new FieldDescriptor("price", "price", FieldDescriptor.FieldType.DECIMAL, false, false, false, 20, null)));
        assertFalse(src.contains("exceeds max length"));
    }

    @Test
    public void testDateTimeWrittenInPrestaShopFormat() {
        String src = new EntityGenerator().generate("p", "products", Arrays.asList(
                new FieldDescriptor("date_upd", "dateUpd", FieldDescriptor.FieldType.LOCAL_DATE_TIME, false)));
        assertTrue(src.contains("DateTimeFormatter.ofPattern(\"yyyy-MM-dd HH:mm:ss\")"));
        assertFalse(src.contains("dateUpd.toString()"));
    }

    @Test
    public void testNamingEdgeCases() {
        assertEquals("glass", EntityGenerator.toSingular("glass"));
        assertEquals("address", EntityGenerator.toSingular("addresses"));
        assertEquals("OrderDetail", EntityGenerator.toClassName("order__details"));
        assertEquals("Stock", EntityGenerator.toClassName("stock"));
    }
}
