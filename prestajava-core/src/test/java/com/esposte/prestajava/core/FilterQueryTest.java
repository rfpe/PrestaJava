package com.esposte.prestajava.core;

import org.junit.Test;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import static org.junit.Assert.*;

public class FilterQueryTest {

    // Minimal PSEntity stub for testing
    static class StubEntity implements PSEntity {
        private Integer id;
        @Override public Integer getId() { return id; }
        @Override public void setId(Integer id) { this.id = id; }
        @Override public String resourceName() { return "products"; }
        @Override public Element toXml(Document doc) { return doc.createElement("product"); }
        @Override public void fromXml(Element el) {}
    }

    @Test
    public void testSingleWhereAndDisplayFull() {
        FilterQuery<StubEntity> q = new FilterQuery<>(null);
        q.where("name", "Apple").display("full").limit(10);
        assertEquals("filter[name]=[Apple]&display=full&limit=10", q.buildQueryString());
    }

    @Test
    public void testMultipleWhereConditions() {
        FilterQuery<StubEntity> q = new FilterQuery<>(null);
        q.where("name", "Apple").where("active", 1);
        String qs = q.buildQueryString();
        assertTrue(qs.contains("filter[name]=[Apple]"));
        assertTrue(qs.contains("filter[active]=[1]"));
    }

    @Test
    public void testDisplaySpecificFields() {
        FilterQuery<StubEntity> q = new FilterQuery<>(null);
        q.display("id", "name", "price");
        assertTrue(q.buildQueryString().contains("display=[id,name,price]"));
    }

    @Test
    public void testOffsetAndLimitCombined() {
        FilterQuery<StubEntity> q = new FilterQuery<>(null);
        q.where("price", "10.00").limit(5).offset(20).sortBy("price", SortOrder.DESC);
        String qs = q.buildQueryString();
        // PrestaShop uses limit=offset,count syntax
        assertTrue(qs.contains("limit=20,5"));
        assertFalse(qs.contains("offset=20"));
        assertTrue(qs.contains("sort=[price_DESC]"));
    }

    @Test
    public void testLimitOnlyNoOffset() {
        FilterQuery<StubEntity> q = new FilterQuery<>(null);
        q.limit(10);
        assertTrue(q.buildQueryString().contains("limit=10"));
        assertFalse(q.buildQueryString().contains(","));
    }

    @Test(expected = IllegalStateException.class)
    public void testOffsetWithoutLimitThrows() {
        FilterQuery<StubEntity> q = new FilterQuery<>(null);
        q.offset(5).buildQueryString();
    }

    // Verifies the query string is built correctly — not that PrestaShop returns results (it won't; PrestaShop sanitizes %).
    @Test
    public void testWildcardValue() {
        FilterQuery<StubEntity> q = new FilterQuery<>(null);
        q.where("name", "%apple%");
        assertTrue(q.buildQueryString().contains("filter[name]=[%25apple%25]"));
    }

    @Test
    public void testValueCannotInjectQueryParameters() {
        FilterQuery<StubEntity> q = new FilterQuery<>(null);
        q.where("name", "x&display=full&limit=1#frag");
        String qs = q.buildQueryString();
        assertTrue(qs.startsWith("filter[name]=[x%26display%3Dfull%26limit%3D1%23frag]&"));
        assertEquals(2, qs.split("&").length);
    }

    @Test
    public void testValueWithBracketsRejected() {
        // PrestaShop ignores a filter whose value contains brackets and returns everything
        for (String bad : new String[]{"A[x]B", "x]&display=[passwd]", "[", "]"}) {
            try {
                new FilterQuery<StubEntity>(null).where("name", bad);
                fail("Expected IllegalArgumentException for " + bad);
            } catch (IllegalArgumentException expected) {
                assertTrue(expected.getMessage().contains("returns every record"));
            }
        }
    }

    @Test(expected = IllegalArgumentException.class)
    public void testMultiLangValueWithBracketsRejected() {
        new FilterQuery<StubEntity>(null).where("name", 1, "A[x]");
    }

    @Test
    public void testValueWithSpacesAndOperatorsIsEncoded() {
        FilterQuery<StubEntity> q = new FilterQuery<>(null);
        q.where("id", "1|5").where("name", "Blue shirt");
        String qs = q.buildQueryString();
        assertTrue(qs.contains("filter[id]=[1%7C5]"));
        assertTrue(qs.contains("filter[name]=[Blue+shirt]"));
    }

    @Test
    public void testMultiLangFilter() {
        FilterQuery<StubEntity> q = new FilterQuery<>(null);
        q.where("name", 2, "Widget");
        assertTrue(q.buildQueryString().startsWith("filter[name][2]=[Widget]&"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testMultiLangFilterRejectsInvalidLangId() {
        new FilterQuery<StubEntity>(null).where("name", 0, "Widget");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidFilterFieldRejected() {
        new FilterQuery<StubEntity>(null).where("name]=[x]&a[", "v");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidDisplayFieldRejected() {
        new FilterQuery<StubEntity>(null).display("id", "name&x=1");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidSortFieldRejected() {
        new FilterQuery<StubEntity>(null).sortBy("price]&x=[", SortOrder.ASC);
    }

    @Test
    public void testDefaultDisplayIsFull() {
        FilterQuery<StubEntity> q = new FilterQuery<>(null);
        assertTrue(q.buildQueryString().contains("display=full"));
    }
}
