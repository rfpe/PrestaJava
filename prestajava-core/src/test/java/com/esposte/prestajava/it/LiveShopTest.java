package com.esposte.prestajava.it;

import com.esposte.prestajava.PrestaShopClient;
import com.esposte.prestajava.core.ResourceContext;
import com.esposte.prestajava.core.exception.PSNotFoundException;
import com.esposte.prestajava.entities.Customer;
import com.esposte.prestajava.entities.Manufacturer;
import com.esposte.prestajava.entities.Product;
import org.junit.After;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;
import static org.junit.Assume.assumeTrue;

/**
 * Integration tests against a real PrestaShop. Skipped unless {@code PRESTASHOP_IT_URL} is set.
 *
 * <pre>
 * dev/shop.sh up
 * PRESTASHOP_IT_URL=http://localhost:8080 mvn test -pl prestajava-core -Dtest=LiveShopTest
 * </pre>
 *
 * The API key comes from {@code PRESTASHOP_API_KEY}, defaulting to the dev key that
 * {@code dev/shop.sh} creates. Tests only modify manufacturers they create themselves,
 * plus no-op updates of demo data.
 */
public class LiveShopTest {

    private static final String DEV_KEY = "WWRRRXXRJSDLSTZ3751CLC4SNABIWRU4";

    private static String url;
    private PrestaShopClient client;
    private final List<Integer> createdManufacturers = new ArrayList<>();

    @BeforeClass
    public static void requireShop() {
        url = System.getenv("PRESTASHOP_IT_URL");
        assumeTrue("PRESTASHOP_IT_URL not set: skipping live shop tests", url != null && !url.isEmpty());
    }

    @Before
    public void setUp() {
        String key = System.getenv().getOrDefault("PRESTASHOP_API_KEY", DEV_KEY);
        client = PrestaShopClient.builder().baseUrl(url).apiKey(key).build();
    }

    @After
    public void cleanUp() {
        for (Integer id : createdManufacturers) {
            try {
                client.resource(Manufacturer.class).delete(id);
            } catch (PSNotFoundException ignored) {
                // already deleted by the test
            }
        }
    }

    private Manufacturer createManufacturer(String name) {
        Manufacturer m = new Manufacturer();
        m.setName(name);
        m.setActive(true);
        Manufacturer created = client.resource(Manufacturer.class).create(m);
        createdManufacturers.add(created.getId());
        return created;
    }

    private static String unique(String prefix) {
        return prefix + " " + System.nanoTime();
    }

    // -------------------------------------------------------------------------

    @Test
    public void testManufacturerCrud() {
        ResourceContext<Manufacturer> manufacturers = client.resource(Manufacturer.class);
        String name = unique("PrestaJava IT");

        Manufacturer created = createManufacturer(name);
        assertNotNull(created.getId());
        assertEquals(name, created.getName());
        assertNotNull("PrestaShop sets date_add", created.getDateAdd());

        Manufacturer fetched = manufacturers.get(created.getId());
        assertEquals(name, fetched.getName());
        assertEquals(Boolean.TRUE, fetched.getActive());
        assertTrue(manufacturers.list().contains(created.getId()));

        fetched.setName(name + " v2");
        Manufacturer updated = manufacturers.update(fetched);
        assertEquals(name + " v2", updated.getName());

        manufacturers.delete(created.getId());
        try {
            manufacturers.get(created.getId());
            fail("Expected PSNotFoundException after delete");
        } catch (PSNotFoundException expected) {
            // ok
        }
    }

    /** A value with characters that would break the query string unencoded is matched exactly. */
    @Test
    public void testFilterValueWithSpecialCharacters() {
        // & + and spaces would break or change the query string if not encoded.
        // (# is rejected by PrestaShop in names; [ ] are rejected by FilterQuery.)
        String name = unique("A&B + Co");
        Manufacturer created = createManufacturer(name);

        List<Manufacturer> found = client.resource(Manufacturer.class)
                .filter()
                .where("name", name)
                .fetch();

        assertEquals(1, found.size());
        assertEquals(created.getId(), found.get(0).getId());
    }

    /**
     * get() then update() without changes sends date_add/date_upd back to PrestaShop.
     * They must be written in PrestaShop's "yyyy-MM-dd HH:mm:ss" format to be accepted.
     */
    @Test
    public void testUnchangedManufacturerUpdateIsAccepted() {
        Manufacturer created = createManufacturer(unique("PrestaJava dates"));
        Manufacturer fetched = client.resource(Manufacturer.class).get(created.getId());

        Manufacturer updated = client.resource(Manufacturer.class).update(fetched);

        assertEquals(fetched.getDateAdd(), updated.getDateAdd());
    }

    @Test
    public void testUnchangedCustomerUpdateIsAccepted() {
        ResourceContext<Customer> customers = client.resource(Customer.class);
        Customer customer = customers.get(customers.list().get(0));

        Customer updated = customers.update(customer);

        assertEquals(customer.getEmail(), updated.getEmail());
        assertEquals(customer.getDateAdd(), updated.getDateAdd());
    }

    @Test
    public void testMultiLangFilter() {
        ResourceContext<Product> products = client.resource(Product.class);
        Product first = products.get(products.list().get(0));
        String englishName = first.getName().get(1);

        List<Product> found = products.filter().where("name", 1, englishName).display("full").fetch();

        assertTrue(found.stream().anyMatch(p -> first.getId().equals(p.getId())));
    }

    @Test(expected = PSNotFoundException.class)
    public void testMissingProductIsNotFound() {
        client.resource(Product.class).get(999_999);
    }
}
