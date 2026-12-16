package com.esposte.prestajava.codegen;

import com.esposte.prestajava.codegen.FieldDescriptor.FieldType;
import org.junit.Test;

import static org.junit.Assert.*;

public class FieldDescriptorTest {

    private static String typeName(FieldType type) {
        return new FieldDescriptor("x", "x", type, false).javaTypeName();
    }

    @Test
    public void testJavaTypeNameForEveryType() {
        assertEquals("Integer", typeName(FieldType.INTEGER));
        assertEquals("Boolean", typeName(FieldType.BOOLEAN));
        assertEquals("java.math.BigDecimal", typeName(FieldType.DECIMAL));
        assertEquals("java.time.LocalDate", typeName(FieldType.LOCAL_DATE));
        assertEquals("java.time.LocalDateTime", typeName(FieldType.LOCAL_DATE_TIME));
        assertEquals("MultiLangField", typeName(FieldType.MULTI_LANG));
        assertEquals("String", typeName(FieldType.STRING));
    }

    @Test
    public void testShortConstructorDefaults() {
        FieldDescriptor f = new FieldDescriptor("id_shop", "idShop", FieldType.INTEGER, true);
        assertTrue(f.isRequired());
        assertFalse(f.isReadOnly());
        assertFalse(f.isNotFilterable());
        assertEquals(-1, f.getMaxSize());
        assertNull(f.getFormat());
    }

    @Test
    public void testToStringWithoutFlags() {
        assertEquals("name : STRING",
                new FieldDescriptor("name", "name", FieldType.STRING, false).toString());
    }

    @Test
    public void testToStringWithAllFlags() {
        FieldDescriptor f = new FieldDescriptor("reference", "reference", FieldType.STRING,
                true, true, false, 64, "isReference");
        assertEquals("reference : STRING [required] [readOnly] [max=64]", f.toString());
    }
}
