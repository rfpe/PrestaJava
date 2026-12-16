package com.esposte.prestajava.sample;

import com.esposte.prestajava.PrestaShopClient;
import com.esposte.prestajava.core.MultiLangField;
import com.esposte.prestajava.core.ResourceContext;
import com.esposte.prestajava.core.SortOrder;
import com.esposte.prestajava.core.exception.*;
import com.esposte.prestajava.entities.*;

import java.util.List;

/**
 * Runnable examples covering the main PrestaJava use cases.
 *
 * Run with:
 *   java -cp prestajava-core-0.2.jar com.esposte.prestajava.sample.UsageExamples
 *
 * Or point SHOP_URL / API_KEY at your own shop.
 */
public class UsageExamples {

    // Never hardcode the API key: read it from the environment.
    static final String SHOP_URL = System.getenv().getOrDefault("PRESTASHOP_URL", "http://localhost:8080");
    static final String API_KEY  = System.getenv("PRESTASHOP_API_KEY");

    // Language ID is shop-specific — check your PrestaShop back-office under
    // International > Languages. The value 1 is the default for this local shop.
    static final int LANG_PT = 1;

    public static void main(String[] args) {
        if (API_KEY == null || API_KEY.isEmpty()) {
            System.err.println("Set the PRESTASHOP_API_KEY environment variable.");
            System.exit(1);
        }
        PrestaShopClient client = PrestaShopClient.builder()
                .baseUrl(SHOP_URL)
                .apiKey(API_KEY)
                .build();

        try {
            getProductById(client);
            listActiveProducts(client);
            updateManufacturerName(client);
            listProductsPaginated(client);
            listProductSummaries(client);
            createAndDeleteManufacturer(client);
            enumerateManufacturers(client);
            getOrdersByCustomer(client);
            adjustStock(client);
            listCategories(client);

        } catch (PSAuthException e) {
            // Most common first-run failure: API key is wrong, missing, or the key's
            // associated employee account lacks permission for the requested resource.
            System.err.println("Authentication failed (HTTP " + e.getStatusCode() + "): " + e.getMessage());
            System.err.println("Check API_KEY and ensure the key has access to all resources.");

        } catch (PSValidationException e) {
            // PrestaShop rejected the request body (HTTP 400/422).
            // getErrors() returns the structured list of field-level messages.
            System.err.println("Validation error: " + e.getMessage());
            List<String> errors = e.getErrors();
            if (!errors.isEmpty()) {
                System.err.println("Field errors:");
                for (String err : errors) {
                    System.err.println("  - " + err);
                }
            }

        } catch (PSClientException e) {
            // Client-side precondition not met — e.g. calling update() without an ID set.
            System.err.println("Client error: " + e.getMessage());

        } catch (PSApiException e) {
            // Fallback for any other API-level failure (unexpected HTTP status, parse error, etc.).
            System.err.println("API error (HTTP " + e.getStatusCode() + "): " + e.getMessage());
        }
    }

    // -------------------------------------------------------------------------
    // 1. Fetch a single product by id
    // -------------------------------------------------------------------------
    static void getProductById(PrestaShopClient client) {
        System.out.println("\n=== Get product by id ===");
        try {
            Product p = client.resource(Product.class).get(1);
            System.out.println("id         : " + p.getId());
            System.out.println("reference  : " + p.getReference());
            System.out.println("price      : " + p.getPrice());
            System.out.println("name (pt)  : " + (p.getName() != null ? p.getName().get(LANG_PT) : "—"));
        } catch (PSNotFoundException e) {
            System.out.println("Product 1 not found: " + e.getMessage());
        }
    }

    // -------------------------------------------------------------------------
    // 2. List active products sorted by price descending.
    //    PrestaShop supports % as a LIKE wildcard in filter values, but some
    //    installations sanitize it. Filtering by exact or integer fields is
    //    always reliable. Multilingual fields (name, description) require
    //    per-language syntax: filter[name][1]=[value].
    // -------------------------------------------------------------------------
    static void listActiveProducts(PrestaShopClient client) {
        System.out.println("\n=== Filter: active products sorted by price ===");
        List<Product> results = client.resource(Product.class)
                .filter()
                .where("active", 1)
                .display("full")
                .sortBy("price", SortOrder.DESC)
                .limit(5)
                .fetch();

        System.out.println("Found " + results.size() + " product(s):");
        for (Product p : results) {
            String name = p.getName() != null ? p.getName().get(LANG_PT) : "?";
            System.out.printf("  [%d] %-30s  ref=%-12s  price=%s%n",
                    p.getId(), name, p.getReference(), p.getPrice());
        }
    }

    // -------------------------------------------------------------------------
    // 3. Fetch manufacturer 1, append " [updated]" to its name, push the update,
    //    then revert. (Products with combinations need special handling;
    //    Manufacturer is simpler and safer for demonstrating updates.)
    // -------------------------------------------------------------------------
    static void updateManufacturerName(PrestaShopClient client) {
        System.out.println("\n=== Update manufacturer name ===");
        ResourceContext<Manufacturer> manufacturers = client.resource(Manufacturer.class);
        try {
            Manufacturer m = manufacturers.get(1);
            String oldName = m.getName();
            m.setName(oldName + " [updated]");

            Manufacturer updated = manufacturers.update(m);
            System.out.printf("Manufacturer %d name: '%s' → '%s'%n",
                    updated.getId(), oldName, updated.getName());

            // Revert to original name
            updated.setName(oldName);
            manufacturers.update(updated);
            System.out.println("Reverted to original name.");
        } catch (PSNotFoundException e) {
            System.out.println("Skipped: " + e.getMessage());
        }
    }

    // -------------------------------------------------------------------------
    // 4. Paginate through products — show two pages using limit + offset.
    //    Each page advances offset by the limit size:
    //      page 1 → offset=0, page 2 → offset=3 (= 1 * limit), etc.
    // -------------------------------------------------------------------------
    static void listProductsPaginated(PrestaShopClient client) {
        System.out.println("\n=== List all product ids ===");
        List<Integer> ids = client.resource(Product.class).list();
        System.out.println("Total products: " + ids.size());
        System.out.println("First ids: " + ids.subList(0, Math.min(10, ids.size())));

        // Page 1: records 0–2
        System.out.println("\n--- Page 1 (offset=0, limit=3) ---");
        List<Product> page1 = client.resource(Product.class)
                .filter()
                .display("full")
                .limit(3)
                .offset(0)
                .fetch();

        for (Product p : page1) {
            System.out.printf("  [%d] %s  active=%s%n", p.getId(),
                    p.getName() != null ? p.getName().get(LANG_PT) : "?",
                    p.getActive());
        }

        // Page 2: records 3–5 (offset advances by limit size)
        System.out.println("\n--- Page 2 (offset=3, limit=3) ---");
        List<Product> page2 = client.resource(Product.class)
                .filter()
                .display("full")
                .limit(3)
                .offset(3)
                .fetch();

        for (Product p : page2) {
            System.out.printf("  [%d] %s  active=%s%n", p.getId(),
                    p.getName() != null ? p.getName().get(LANG_PT) : "?",
                    p.getActive());
        }
    }

    // -------------------------------------------------------------------------
    // 5. Fetch only selected fields using display() — avoids pulling full
    //    entities when you only need a summary. Much faster on large catalogues.
    // -------------------------------------------------------------------------
    static void listProductSummaries(PrestaShopClient client) {
        System.out.println("\n=== Product summaries (id, name, price only) ===");
        List<Product> summaries = client.resource(Product.class)
                .filter()
                .display("id", "name", "price")
                .limit(5)
                .fetch();

        for (Product p : summaries) {
            String name = p.getName() != null ? p.getName().get(LANG_PT) : "?";
            System.out.printf("  [%d] %-30s  price=%s%n", p.getId(), name, p.getPrice());
        }
    }

    // -------------------------------------------------------------------------
    // 6. Create a manufacturer, verify it exists, then delete it.
    //    try/finally ensures delete() runs even if an exception is thrown.
    // -------------------------------------------------------------------------
    static void createAndDeleteManufacturer(PrestaShopClient client) {
        System.out.println("\n=== Create and delete manufacturer ===");
        ResourceContext<Manufacturer> manufacturers = client.resource(Manufacturer.class);

        Manufacturer m = new Manufacturer();
        m.setName("PrestaJava Test Brand");
        m.setActive(true);
        m.setShortDescription(MultiLangField.of(LANG_PT, "Brand created by the PrestaJava sample."));

        Manufacturer created = manufacturers.create(m);
        System.out.println("Created manufacturer id=" + created.getId()
                + " name=" + created.getName());

        try {
            // Verify it was persisted
            Manufacturer fetched = manufacturers.get(created.getId());
            System.out.println("Verified: fetched name=" + fetched.getName());
        } finally {
            manufacturers.delete(created.getId());
            System.out.println("Deleted manufacturer id=" + created.getId());
        }
    }

    // -------------------------------------------------------------------------
    // 7. list() → get() enumeration pattern.
    //    list() returns IDs only (lightweight). Iterate and call get(id) for
    //    each to load the full entity. This is N+1 requests — fine for small
    //    datasets; use filter().display("full") for bulk reads instead.
    // -------------------------------------------------------------------------
    static void enumerateManufacturers(PrestaShopClient client) {
        System.out.println("\n=== Enumerate manufacturers (list → get) ===");
        ResourceContext<Manufacturer> manufacturers = client.resource(Manufacturer.class);

        List<Integer> ids = manufacturers.list();
        System.out.println("Total manufacturers: " + ids.size());

        // Load first 3 individually to illustrate the pattern
        int limit = Math.min(3, ids.size());
        for (int i = 0; i < limit; i++) {
            try {
                Manufacturer mfr = manufacturers.get(ids.get(i));
                System.out.printf("  [%d] %s  active=%s%n",
                        mfr.getId(), mfr.getName(), mfr.getActive());
            } catch (PSNotFoundException e) {
                System.out.println("  [" + ids.get(i) + "] disappeared between list and get.");
            }
        }
    }

    // -------------------------------------------------------------------------
    // 8. Get all orders that belong to a specific customer
    //    Note: sort by 'id' rather than 'date_add' — some PrestaShop builds
    //    return HTTP 500 when sorting orders by date fields via the API.
    // -------------------------------------------------------------------------
    static void getOrdersByCustomer(PrestaShopClient client) {
        // Find the first customer that actually has orders
        List<Integer> customerIds = client.resource(Customer.class).list();
        Integer targetCustomerId = null;
        for (Integer cid : customerIds) {
            List<Order> check = client.resource(Order.class)
                    .filter().where("id_customer", cid).display("id").limit(1).fetch();
            if (!check.isEmpty()) { targetCustomerId = cid; break; }
        }
        if (targetCustomerId == null) {
            System.out.println("\n=== Orders: no customers with orders found ===");
            return;
        }

        System.out.println("\n=== Orders for customer id=" + targetCustomerId + " ===");
        try {
            Customer customer = client.resource(Customer.class).get(targetCustomerId);
            System.out.println("Customer: " + customer.getFirstname()
                    + " " + customer.getLastname()
                    + " <" + customer.getEmail() + ">");
        } catch (PSNotFoundException e) {
            System.out.println("Customer not found, skipping.");
            return;
        }

        List<Order> orders = client.resource(Order.class)
                .filter()
                .where("id_customer", targetCustomerId)
                .display("full")
                .sortBy("id", SortOrder.DESC)
                .fetch();

        System.out.println("Orders found: " + orders.size());
        for (Order o : orders) {
            System.out.printf("  order #%d  total=%-10s  date=%s%n",
                    o.getId(), o.getTotalPaid(), o.getDateAdd());
        }
    }

    // -------------------------------------------------------------------------
    // 9. Look up stock for product 1, combination 0 (no combination) and bump it
    // -------------------------------------------------------------------------
    static void adjustStock(PrestaShopClient client) {
        System.out.println("\n=== Adjust stock for product 1 ===");
        ResourceContext<StockAvailable> stocks = client.resource(StockAvailable.class);

        // PrestaShop links stock_availables to a product + combination (0 = no combination)
        List<StockAvailable> found = stocks.filter()
                .where("id_product", 1)
                .where("id_product_attribute", 0)
                .display("full")
                .fetch();

        if (found.isEmpty()) {
            System.out.println("No stock record found for product 1.");
            return;
        }

        StockAvailable stock = found.get(0);
        int oldQty = stock.getQuantity() != null ? Integer.parseInt(stock.getQuantity()) : 0;
        int newQty = oldQty + 10;
        stock.setQuantity(String.valueOf(newQty));

        stocks.update(stock);
        System.out.printf("Stock for product 1: %d → %d%n", oldQty, newQty);
    }

    // -------------------------------------------------------------------------
    // 10. List all categories with their parent id
    // -------------------------------------------------------------------------
    static void listCategories(PrestaShopClient client) {
        System.out.println("\n=== Category tree (top 10) ===");
        List<Category> categories = client.resource(Category.class)
                .filter()
                .display("full")
                .sortBy("id_parent", SortOrder.ASC)
                .limit(10)
                .fetch();

        for (Category c : categories) {
            String name = c.getName() != null ? c.getName().get(LANG_PT) : "?";
            System.out.printf("  [id=%d parent=%d] %s%n", c.getId(), c.getIdParent(), name);
        }
    }
}
