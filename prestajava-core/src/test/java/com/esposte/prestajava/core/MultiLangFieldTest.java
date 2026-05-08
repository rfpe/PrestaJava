package com.esposte.prestajava.core;

import org.junit.Test;

import static org.junit.Assert.*;

public class MultiLangFieldTest {

    @Test
    public void testOfAndGet() {
        MultiLangField f = MultiLangField.of(1, "Apple");
        assertEquals("Apple", f.get(1));
    }

    @Test
    public void testWithAddsLanguage() {
        MultiLangField f = MultiLangField.of(1, "Apple").with(2, "Maçã");
        assertEquals("Apple", f.get(1));
        assertEquals("Maçã", f.get(2));
    }

    @Test
    public void testWithIsImmutable() {
        MultiLangField original = MultiLangField.of(1, "Apple");
        MultiLangField extended = original.with(2, "Maçã");
        assertNull(original.get(2)); // original unchanged
        assertEquals("Maçã", extended.get(2));
    }

    @Test
    public void testMissingLanguageReturnsNull() {
        MultiLangField f = MultiLangField.of(1, "Apple");
        assertNull(f.get(99));
    }

    @Test
    public void testEmptyField() {
        MultiLangField f = MultiLangField.empty();
        assertTrue(f.isEmpty());
    }

    @Test
    public void testEquality() {
        MultiLangField a = MultiLangField.of(1, "Apple");
        MultiLangField b = MultiLangField.of(1, "Apple");
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    public void testInequalityDifferentValues() {
        MultiLangField a = MultiLangField.of(1, "Apple");
        MultiLangField b = MultiLangField.of(1, "Orange");
        assertNotEquals(a, b);
    }
}
