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
        // length limits differ between PrestaShop versions: not validated client-side
        assertFalse(source.contains("exceeds max length"));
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
        assertTrue(src.contains("// no required fields for this resource"));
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
    public void testMappedFieldsAndUnmappedRoundTripGenerated() {
        String src = generateWithReadOnly();
        assertTrue(src.contains("private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of("));
        // read-only fields are mapped (read), so they are never captured and re-sent
        assertTrue(src.contains("\"computed_field\""));
        assertTrue(src.contains("this.unmappedFields = UnmappedFields.capture(el, MAPPED_FIELDS);"));
        assertTrue(src.contains("unmappedFields.appendTo(el);"));
        assertTrue(src.contains("public UnmappedFields getUnmappedFields()"));
    }

    @Test
    public void testPositionInCategoryReadButNeverWrittenForProducts() {
        List<FieldDescriptor> fields = Arrays.asList(new FieldDescriptor(
                "position_in_category", "positionInCategory", FieldDescriptor.FieldType.STRING, false));
        String products = new EntityGenerator().generate("p", "products", fields);
        assertTrue(products.contains("XmlHelper.readString(el, \"position_in_category\")"));
        assertFalse(products.contains("XmlHelper.writeString(el, \"position_in_category\""));
        // only products are affected
        String other = new EntityGenerator().generate("p", "categories", fields);
        assertTrue(other.contains("XmlHelper.writeString(el, \"position_in_category\""));
    }

    @Test
    public void testProductNewIsNeverWritten() {
        String src = new EntityGenerator().generate("p", "products", Arrays.asList(
                new FieldDescriptor("new", "psNew", FieldDescriptor.FieldType.STRING, false)));
        assertTrue(src.contains("XmlHelper.readString(el, \"new\")"));
        assertFalse(src.contains("XmlHelper.writeString(el, \"new\""));
    }

    @Test
    public void testEmptyStringNotWrittenOnlyForNumericFormats() {
        String src = new EntityGenerator().generate("p", "combinations", Arrays.asList(
                new FieldDescriptor("low_stock_threshold", "lowStockThreshold", FieldDescriptor.FieldType.STRING,
                        false, false, false, -1, "isInt"),
                new FieldDescriptor("reference", "reference", FieldDescriptor.FieldType.STRING,
                        false, false, false, 64, "isReference")));
        assertTrue(src.contains("XmlHelper.writeString(el, \"low_stock_threshold\", lowStockThreshold == null || lowStockThreshold.isEmpty() ? null : lowStockThreshold);"));
        assertTrue(src.contains("XmlHelper.writeString(el, \"reference\", reference);"));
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
