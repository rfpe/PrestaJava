package com.esposte.prestajava.codegen;

import com.esposte.prestajava.core.MultiLangField;
import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.junit.BeforeClass;
import org.junit.ClassRule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import javax.tools.JavaCompiler;
import javax.tools.ToolProvider;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.Assert.*;
import static org.junit.Assume.assumeNotNull;

/**
 * End-to-end check of the generator: parse a schema with every field type, generate the
 * entity, compile it with javac against prestajava-core, then exercise the compiled class.
 * String-matching tests cannot catch generated code that does not compile or that writes
 * values in a format PrestaShop does not accept.
 */
public class GeneratedEntityTest {

    private static final String SCHEMA = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>"
            + "<prestashop><product>"
            + "<id readOnly=\"true\"/>"
            + "<id_manufacturer required=\"true\"/>"
            + "<active/>"
            + "<price/>"
            + "<reference maxSize=\"8\"/>"
            + "<class/>"                                  // Java keyword → psClass
            + "<available_date/>"                         // LOCAL_DATE
            + "<date_add readOnly=\"true\"/>"             // LOCAL_DATE_TIME, never written
            + "<date_upd/>"                               // LOCAL_DATE_TIME, written
            + "<name required=\"true\"><language id=\"1\"/></name>"
            + "<position_in_category/>"                   // read, never written (PrestaShop bug)
            + "<new/>"                                    // read, never written (computed)
            + "<low_stock_threshold format=\"isInt\"/>"     // STRING with a numeric format
            + "<associations><categories><category><id/></category></categories></associations>"
            + "</product></prestashop>";

    @ClassRule
    public static TemporaryFolder tmp = new TemporaryFolder();

    private static Class<?> productClass;

    @BeforeClass
    public static void generateAndCompile() throws Exception {
        JavaCompiler javac = ToolProvider.getSystemJavaCompiler();
        assumeNotNull(javac); // only null on a JRE without the compiler module

        List<FieldDescriptor> fields = new SchemaParser().parse("products", SCHEMA);
        String source = new EntityGenerator().generate("gen.test", "products", fields);

        Path srcDir = tmp.newFolder("src", "gen", "test").toPath();
        Path javaFile = srcDir.resolve("Product.java");
        Files.write(javaFile, source.getBytes(StandardCharsets.UTF_8));
        File classesDir = tmp.newFolder("classes");

        String coreClasspath = new File(PSEntity.class.getProtectionDomain()
                .getCodeSource().getLocation().toURI()).getPath();
        ByteArrayOutputStream errors = new ByteArrayOutputStream();
        int result = javac.run(null, null, errors,
                "-classpath", coreClasspath, "-d", classesDir.getPath(), javaFile.toString());
        assertEquals("Generated source did not compile:\n" + errors + "\n" + source, 0, result);

        URLClassLoader loader = new URLClassLoader(new URL[]{classesDir.toURI().toURL()},
                PSEntity.class.getClassLoader());
        productClass = loader.loadClass("gen.test.Product");
    }

    private PSEntity newProduct() throws Exception {
        return (PSEntity) productClass.getDeclaredConstructor().newInstance();
    }

    private static Object call(Object target, String method, Object... args) throws Exception {
        for (Method m : target.getClass().getMethods()) {
            if (m.getName().equals(method) && m.getParameterCount() == args.length) {
                try {
                    return m.invoke(target, args);
                } catch (InvocationTargetException e) {
                    if (e.getCause() instanceof Exception) throw (Exception) e.getCause();
                    throw e;
                }
            }
        }
        throw new NoSuchMethodException(method);
    }

    private PSEntity validProduct() throws Exception {
        PSEntity p = newProduct();
        call(p, "setIdManufacturer", 3);
        call(p, "setName", MultiLangField.of(1, "Widget"));
        return p;
    }

    // -------------------------------------------------------------------------

    @Test
    public void testResourceNameAndId() throws Exception {
        PSEntity p = newProduct();
        assertEquals("products", p.resourceName());
        p.setId(42);
        assertEquals(Integer.valueOf(42), p.getId());
    }

    @Test
    public void testJavaKeywordFieldIsRenamed() throws Exception {
        PSEntity p = newProduct();
        call(p, "setPsClass", "premium");
        assertEquals("premium", call(p, "getPsClass"));
    }

    @Test
    public void testFromXmlReadsEveryType() throws Exception {
        Element el = XmlHelper.parse("<product>"
                + "<id>7</id>"
                + "<id_manufacturer>3</id_manufacturer>"
                + "<active>1</active>"
                + "<price>19.990000</price>"
                + "<reference>REF-1</reference>"
                + "<available_date>2024-02-29</available_date>"
                + "<date_add>2024-01-15 10:30:00</date_add>"
                + "<date_upd>2024-01-16 08:00:05</date_upd>"
                + "<name><language id=\"1\">Widget</language><language id=\"2\">Gadget</language></name>"
                + "</product>").getDocumentElement();

        PSEntity p = newProduct();
        p.fromXml(el);

        assertEquals(Integer.valueOf(7), p.getId());
        assertEquals(3, call(p, "getIdManufacturer"));
        assertEquals(Boolean.TRUE, call(p, "getActive"));
        assertEquals(new BigDecimal("19.990000"), call(p, "getPrice"));
        assertEquals("REF-1", call(p, "getReference"));
        assertEquals(LocalDate.of(2024, 2, 29), call(p, "getAvailableDate"));
        assertEquals(LocalDateTime.of(2024, 1, 15, 10, 30, 0), call(p, "getDateAdd"));
        assertEquals(LocalDateTime.of(2024, 1, 16, 8, 0, 5), call(p, "getDateUpd"));
        MultiLangField name = (MultiLangField) call(p, "getName");
        assertEquals("Widget", name.get(1));
        assertEquals("Gadget", name.get(2));
    }

    @Test
    public void testZeroAndEmptyDatesReadAsNull() throws Exception {
        PSEntity p = newProduct();
        p.fromXml(XmlHelper.parse("<product>"
                + "<available_date>0000-00-00</available_date>"
                + "<date_add>0000-00-00 00:00:00</date_add>"
                + "<date_upd></date_upd>"
                + "</product>").getDocumentElement());

        assertNull(call(p, "getAvailableDate"));
        assertNull(call(p, "getDateAdd"));
        assertNull(call(p, "getDateUpd"));
    }

    @Test
    public void testToXmlWritesPrestaShopFormats() throws Exception {
        PSEntity p = validProduct();
        p.setId(7);
        call(p, "setActive", false);
        call(p, "setPrice", new BigDecimal("1.50"));
        call(p, "setAvailableDate", LocalDate.of(2024, 3, 1));
        call(p, "setDateAdd", LocalDateTime.of(2024, 1, 15, 10, 30));
        call(p, "setDateUpd", LocalDateTime.of(2024, 1, 15, 10, 30)); // seconds = 0

        Document doc = XmlHelper.newDocument();
        Element el = p.toXml(doc);

        assertEquals("product", el.getTagName());
        assertEquals("7", XmlHelper.readString(el, "id"));
        assertEquals("3", XmlHelper.readString(el, "id_manufacturer"));
        assertEquals("0", XmlHelper.readString(el, "active"));
        assertEquals("1.50", XmlHelper.readString(el, "price"));
        assertEquals("2024-03-01", XmlHelper.readString(el, "available_date"));
        // Not LocalDateTime.toString() ("2024-01-15T10:30"): PrestaShop expects a space and seconds
        assertEquals("2024-01-15 10:30:00", XmlHelper.readString(el, "date_upd"));
        assertNull("read-only fields must not be sent", XmlHelper.firstChild(el, "date_add"));
        assertNull("associations are not generated", XmlHelper.firstChild(el, "associations"));
        assertEquals("Widget", XmlHelper.readMultiLang(el, "name").get(1));
    }

    @Test
    public void testToXmlThenFromXmlRoundTrip() throws Exception {
        PSEntity original = validProduct();
        call(original, "setReference", "ABC");
        call(original, "setDateUpd", LocalDateTime.of(2025, 12, 31, 23, 59, 58));

        Element el = original.toXml(XmlHelper.newDocument());
        PSEntity copy = newProduct();
        copy.fromXml(el);

        assertEquals("ABC", call(copy, "getReference"));
        assertEquals(LocalDateTime.of(2025, 12, 31, 23, 59, 58), call(copy, "getDateUpd"));
        assertNull(call(copy, "getActive"));
    }

    @Test
    public void testValidatePassesForValidEntity() throws Exception {
        // validate() is void and throws on failure: reaching the assertion means it passed
        assertNull(call(validProduct(), "validate"));
    }

    @Test
    public void testValidateRejectsMissingRequiredField() throws Exception {
        PSEntity p = newProduct();
        call(p, "setName", MultiLangField.of(1, "Widget"));
        try {
            call(p, "validate");
            fail("Expected IllegalStateException");
        } catch (IllegalStateException e) {
            assertEquals("'id_manufacturer' is required", e.getMessage());
        }
    }

    @Test
    public void testValidateDoesNotCheckLength() throws Exception {
        PSEntity p = validProduct();
        call(p, "setReference", "longer than the schema's maxSize of 8");
        assertNull(call(p, "validate"));
    }

    // -------------------------------------------------------------------------
    // Fields the class does not map (e.g. added by a newer PrestaShop version)
    // -------------------------------------------------------------------------

    private static final String RESPONSE_WITH_UNKNOWN_FIELDS = "<product xmlns:xlink=\"http://www.w3.org/1999/xlink\">"
            + "<id>7</id>"
            + "<id_manufacturer xlink:href=\"http://shop/api/manufacturers/3\">3</id_manufacturer>"
            + "<name><language id=\"1\" xlink:href=\"http://shop/api/languages/1\">Widget</language></name>"
            + "<position_in_category>4</position_in_category>"
            + "<brand_new_flag>1</brand_new_flag>"
            + "<brand_new_text><language id=\"1\" xlink:href=\"http://shop/api/languages/1\">In stock</language>"
            + "<language id=\"2\" xlink:href=\"http://shop/api/languages/2\">En stock</language></brand_new_text>"
            + "<associations><categories><category><id>2</id></category></categories></associations>"
            + "</product>";

    @Test
    public void testUnknownFieldsAreCaptured() throws Exception {
        PSEntity p = newProduct();
        p.fromXml(XmlHelper.parse(RESPONSE_WITH_UNKNOWN_FIELDS).getDocumentElement());

        UnmappedFields unmapped = (UnmappedFields) call(p, "getUnmappedFields");
        assertEquals(java.util.Set.of("brand_new_flag", "brand_new_text"), unmapped.names());
        assertEquals("1", unmapped.text("brand_new_flag"));
        assertEquals("4", call(p, "getPositionInCategory"));
    }

    @Test
    public void testUpdateSendsUnknownFieldsBack() throws Exception {
        PSEntity p = newProduct();
        p.fromXml(XmlHelper.parse(RESPONSE_WITH_UNKNOWN_FIELDS).getDocumentElement());
        call(p, "setName", MultiLangField.of(1, "Renamed"));

        Element el = p.toXml(XmlHelper.newDocument());
        String xml = XmlHelper.toString(el);

        assertEquals("1", XmlHelper.readString(el, "brand_new_flag"));
        MultiLangField text = XmlHelper.readMultiLang(el, "brand_new_text");
        assertEquals("In stock", text.get(1));
        assertEquals("En stock", text.get(2));
        assertEquals("mapped values still come from the entity", "Renamed", XmlHelper.readMultiLang(el, "name").get(1));
        assertFalse("xlink attributes are rejected by PrestaShop in requests", xml.contains("xlink"));
        assertNull("associations are not sent (PrestaShop keeps them)", XmlHelper.firstChild(el, "associations"));
        assertNull("position_in_category is never sent", XmlHelper.firstChild(el, "position_in_category"));
    }

    @Test
    public void testEmptyNumericStringIsNotSent() throws Exception {
        PSEntity p = newProduct();
        p.fromXml(XmlHelper.parse("<product><id>7</id><new></new><low_stock_threshold></low_stock_threshold>"
                + "<reference></reference></product>").getDocumentElement());
        assertEquals("", call(p, "getLowStockThreshold"));

        Element el = p.toXml(XmlHelper.newDocument());
        assertNull("an empty element would be stored as 0", XmlHelper.firstChild(el, "low_stock_threshold"));
        assertEquals("an empty text field is still sent", "", XmlHelper.readString(el, "reference"));
        assertNull("new is never sent", XmlHelper.firstChild(el, "new"));

        call(p, "setLowStockThreshold", "5");
        assertEquals("5", XmlHelper.readString(p.toXml(XmlHelper.newDocument()), "low_stock_threshold"));
    }

    @Test
    public void testNewEntityHasNoUnmappedFields() throws Exception {
        PSEntity p = validProduct();
        assertTrue(((UnmappedFields) call(p, "getUnmappedFields")).isEmpty());
        Element el = p.toXml(XmlHelper.newDocument());
        assertNull(XmlHelper.firstChild(el, "brand_new_flag"));
    }
}
