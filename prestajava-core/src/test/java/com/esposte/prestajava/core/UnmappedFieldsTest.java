package com.esposte.prestajava.core;

import org.junit.Test;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import java.util.List;
import java.util.Set;

import static org.junit.Assert.*;

public class UnmappedFieldsTest {

    private static final String RESPONSE = "<prestashop xmlns:xlink=\"http://www.w3.org/1999/xlink\">"
            + "<combination>"
            + "<id>5</id>"
            + "<reference>REF</reference>"
            + "<available_now><language id=\"1\" xlink:href=\"http://shop/api/languages/1\">Now</language></available_now>"
            + "<id_employee xlink:href=\"http://shop/api/employees/1\">1</id_employee>"
            + "<associations><images><image><id>3</id></image></images></associations>"
            + "</combination></prestashop>";

    private static Element entity() {
        return XmlHelper.unwrapEnvelope(XmlHelper.parse(RESPONSE));
    }

    @Test
    public void testCapturesOnlyUnmappedFieldsInOrder() {
        UnmappedFields u = UnmappedFields.capture(entity(), Set.of("id", "reference"));
        assertEquals(List.of("available_now", "id_employee"), List.copyOf(u.names()));
        assertEquals("1", u.text("id_employee"));
        assertNull(u.text("reference"));
        assertFalse(u.isEmpty());
        assertEquals("UnmappedFields[available_now, id_employee]", u.toString());
    }

    @Test
    public void testAssociationsAreNeverCaptured() {
        UnmappedFields u = UnmappedFields.capture(entity(), Set.of());
        assertFalse(u.names().contains("associations"));
    }

    @Test
    public void testAppendToCopiesIntoAnotherDocumentWithoutXlink() {
        UnmappedFields u = UnmappedFields.capture(entity(), Set.of("id", "reference"));
        Document doc = XmlHelper.newDocument();
        Element target = doc.createElement("combination");
        doc.appendChild(target);

        u.appendTo(target);

        assertEquals("Now", XmlHelper.readMultiLang(target, "available_now").get(1));
        assertEquals("1", XmlHelper.readString(target, "id_employee"));
        assertFalse(XmlHelper.toString(doc).contains("xlink"));
    }

    @Test
    public void testAppendToKeepsMappedValue() {
        UnmappedFields u = UnmappedFields.capture(entity(), Set.of("id"));
        Document doc = XmlHelper.newDocument();
        Element target = doc.createElement("combination");
        XmlHelper.writeString(target, "reference", "CHANGED");

        u.appendTo(target);

        assertEquals(1, target.getElementsByTagName("reference").getLength());
        assertEquals("CHANGED", XmlHelper.readString(target, "reference"));
    }

    @Test
    public void testCapturedCopyIsIndependentOfTheResponse() {
        Element response = entity();
        UnmappedFields u = UnmappedFields.capture(response, Set.of("id", "reference", "available_now"));
        XmlHelper.firstChild(response, "id_employee").setTextContent("99");
        assertEquals("1", u.text("id_employee"));
    }

    @Test
    public void testEmpty() {
        assertTrue(UnmappedFields.capture(null, Set.of()).isEmpty());
        assertSame(UnmappedFields.empty(), UnmappedFields.capture(entity(),
                Set.of("id", "reference", "available_now", "id_employee")));
        Document doc = XmlHelper.newDocument();
        Element target = doc.createElement("x");
        UnmappedFields.empty().appendTo(target);
        assertFalse(target.hasChildNodes());
        assertTrue(UnmappedFields.empty().names().isEmpty());
    }
}
