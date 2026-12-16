# PrestaShop version compatibility

Results of running PrestaJava against official `prestashop/prestashop` Docker images on 2026-12-16,
using `dev/shop.sh` (see the README). Nothing in the library was changed for these runs: this page
records what works and what differs, as input for deciding how to extend support.

## What was tested

For each version:

1. **Live tests**: `LiveShopTest` (6 tests) against a fresh shop. They cover manufacturer CRUD, filters
   with special characters, an unchanged `get()` then `update()` of a manufacturer and of a customer
   (date round trip), a multilingual product filter and a 404. They do **not** exercise every resource.
   9.2.1 and 1.7.8.11 were run with these 6 tests. 8.0.5 and 8.2.9 were later re-run with 11: the 5
   added tests check that an unchanged `get()` + `update()` of a product, combination, category,
   customer and address changes no field on the server.
2. **Schema comparison**: `prestajava-codegen --all` against the shop, compared with the 68 shipped
   entities (generated from 8.0.5): resources and fields added, removed or retyped.
3. **Behaviour probes** with curl: date format, and a filter value containing brackets.

## Summary

| Version | Live tests | Shipped entities match the schema | Codegen | Local dev shop (`dev/shop.sh`) |
|---|---|---|---|---|
| 8.0.5 | ✅ 11/11 | ✅ reference version | ✅ | ✅ |
| 8.2.9 (latest 8.x) | ✅ 11/11 | ✅ 3 new fields not mapped yet, preserved by `update()` | ✅ | ✅ |
| 9.2.1 (latest stable 9.x) | ✅ 6/6 | ⚠️ 1 resource missing, 6 resources no longer exist, fields added/removed, many length limits changed | ✅ | ⚠️ needs workarounds |
| 1.7.8.11 (latest 1.7) | ✅ 6/6 | ✅ no differences in the 53 resources that could be compared | ❌ 15 resources fail (HTTP 500) | ✅ |

Common to all versions: dates use `yyyy-MM-dd HH:mm:ss` (zero dates `0000-00-00…` appear in unset
fields), and a filter value with brackets returns every record (which `FilterQuery` rejects).

## 8.2.9

- Fields in 8.2.9 that the shipped entities do not map:
  - `Combination`: `available_now`, `available_later` (multilingual)
  - `OrderPayment`: `id_employee`

  Before unmapped-field preservation, `get()` + `update()` of a combination on 8.2.9 erased
  `available_now`/`available_later` (PrestaShop's `PUT` resets omitted fields; reproduced on 8.2.9).
  Entities now keep fields they do not map and send them back, verified with the same test
  (`LiveShopTest`, 11 live tests, pass on 8.0.5 and 8.2.9). They are still not exposed as typed
  getters/setters; `getUnmappedFields()` shows them.
- No resources or fields removed, no type changes.

## 9.2.1

**The legacy WebService still exists** and is enabled the same way (`PS_WEBSERVICE` plus a WebService
key); responses carry `PSWS-Version: 9.2.1`. PrestaShop 9 also ships a separate Admin API, which was
not tested. MySQL 5.7 worked.

Schema differences against the shipped (8.0.5) entities:

- **New resource not mapped:** `order_returns` (id, id_customer, id_order, question, state, date_add, date_upd).
- **Resources that no longer exist** (absent from `GET /api/`), whose entities would fail at runtime:
  `supply_orders`, `supply_order_details`, `supply_order_histories`, `supply_order_receipt_histories`,
  `supply_order_states`, `warehouse_product_locations`. (`warehouses` still exists.)
- **New resource without a schema:** `klaviyo` (from the bundled Klaviyo module), which answers only JSON.
- **Fields added:**
  - `CartRule`: `total_quantity`, `minimum_product_quantity`, `id_cart_rule_type`
  - `Category`: `redirect_type`, `id_type_redirected`
  - `Combination`: `available_now`, `available_later`
  - `CustomerMessage`: `id_product`
  - `ImageType`: `image_fitment`
  - `OrderPayment`: `id_employee`
  - `ProductFeatureValue`: `position`
- **Fields removed:** `meta_keywords` from `Category`, `ContentManagementSystem`, `Manufacturer`,
  `Product` and `Supplier`. The shipped entities still send it on create/update; the live tests did not
  show this to be rejected, but this was not checked for each of these resources.
- **No Java type changes** among the fields present in both.
- **Max-length rules changed** in about 74 places (used by the generated `validate()`), e.g.
  `Address.other` 300 → 4194303, new limits on `isbn` (32), `mpn` (40), `company` (255). Some reported
  changes look surprising (e.g. a `file_name` limit going from 128 to 18) and **were not verified per
  entity**. With 8.0.5 limits, `validate()` may reject values that 9 accepts, or accept values 9 rejects.

Local dev shop: `dev/shop.sh` does not install 9.2.1 as is.

- The 9 installer hard-codes the admin folder `admin-dev`. With `PS_FOLDER_ADMIN=adminABACATE` the install
  fails ("The target directory /var/www/html/admin-dev does not exist"). It works with `PS_FOLDER_ADMIN=admin-dev`.
- The installer now deletes `install/` itself, so the image's own cleanup fails and the container exits
  once after a successful install. `docker compose start prestashop` and running `dev/shop.sh up` again
  completes the setup.
- `dev/enable-webservice.php` works unchanged.

## 1.7.8.11

- The live tests pass: normal reads and writes work.
- **Codegen fails for 15 resources:** `GET /api/{resource}?schema=synopsis` (and `?schema=blank`) answers
  HTTP 500 with a PHP notice from PrestaShop itself ("Trying to access array offset on value of type null",
  `classes/webservice/WebserviceOutputBuilder.php` lines 669/716, PHP 7.4.33). Affected: attachments,
  carts, categories, combinations, customer_threads, customers, customizations, manufacturers,
  order_details, order_slip, orders, product_options, products, supply_orders, warehouses.
  Likely a PrestaShop 1.7.8 bug with associations in schemas (inferred, not verified).
- The other 53 resources have exactly the same fields as the shipped entities.

## Not covered

- Resources other than manufacturers, customers and products at runtime (orders, carts, stock, images…).
- Multishop, image upload against a real shop, and PrestaShop 9's Admin API.
