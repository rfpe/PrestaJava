# PrestaShop version compatibility

## Baseline policy

The entity classes are generated from **one baseline version: the latest release of the most used
PrestaShop line**, currently **8.2.9**. They match its schema exactly.

Other versions are supported through how `update()` works (see the README, "How `update()` treats your
data"):

- Fields a version has but the baseline does not are kept from `get()` and sent back by `update()`
  (`getUnmappedFields()`).
- Fields the baseline has but a version does not are ignored by PrestaShop on write.
- `null` values are not sent, so PrestaShop keeps its defaults.

### Updating the baseline

When a new release of the baseline line comes out (e.g. 8.2.10):

1. `PS_VERSION=<new> dev/shop.sh up` and regenerate the entities from it:
   `java -jar prestajava-codegen/target/prestajava-codegen-*-jar-with-dependencies.jar --url http://localhost:8080 --all --package com.esposte.prestajava.entities --output prestajava-core/src/main/java`
   (with `PRESTASHOP_API_KEY` set to the dev key).
2. Review the diff: within one line it should only add fields.
3. Change the default `PS_VERSION` in `dev/shop.sh` and run `LiveShopTest` against the new baseline and
   the other versions in the table below.
4. Update this page and the README table.

Moving the baseline to a **new line** (e.g. to 9.x once it is the most used) removes fields and
resources from the entities: that is a breaking change for users and needs a major PrestaJava version
and migration notes.

## What is tested

- **Live tests**: `LiveShopTest` (11 tests) against a fresh `prestashop/prestashop` Docker shop started with
  `dev/shop.sh`. They cover manufacturer CRUD, filters with special characters, a multilingual product
  filter, a 404, and an unchanged `get()` + `update()` of a manufacturer, product, combination, category,
  customer and address that must change no field on the server (compared with raw API responses). They
  do **not** exercise every resource.
- **Schema comparison**: `prestajava-codegen --all` against each shop, compared with the entities.
- **Behaviour probes** with curl, recorded below and in the README's "Known API Behaviours".

## Summary (2026-12-16, entities generated from 8.2.9)

| Version | Live tests | Entities vs. schema | Codegen | `dev/shop.sh` |
|---|---|---|---|---|
| **8.2.9** (baseline) | ✅ 11/11 | ✅ identical | ✅ | ✅ default |
| 8.0.5 | ✅ 11/11 | ✅ 3 baseline fields absent (ignored on write) | ✅ | ✅ |
| 9.2.1 (latest stable 9.x) | ✅ 11/11 | ⚠️ resources and fields added/removed, see below | ✅ | ✅ (`admin-dev`) |
| 1.7.8.11 (latest 1.7) | ✅ 11/11 | ✅ no differences in the 53 resources that could be compared | ❌ 15 resources fail (HTTP 500) | ✅ |

Common to all versions: dates use `yyyy-MM-dd HH:mm:ss` (zero dates `0000-00-00…` appear in unset
fields), and a filter value with brackets returns every record (which `FilterQuery` rejects).

## 8.0.5

- Fields in the baseline that 8.0.5 does not have: `Combination.available_now`,
  `Combination.available_later`, `OrderPayment.id_employee`. PrestaShop 8.0.5 ignores them on write.
- No other differences.

## 9.2.1

**The legacy WebService still exists** and is enabled the same way (`PS_WEBSERVICE` plus a WebService
key); responses carry `PSWS-Version: 9.2.1`. PrestaShop 9 also ships a separate Admin API, which was
not tested. MySQL 5.7 worked.

Schema differences against the 8.2.9 entities:

- **New resource not mapped:** `order_returns` (id, id_customer, id_order, question, state, date_add, date_upd).
- **Resources that no longer exist** (absent from `GET /api/`), whose entities fail at runtime on 9:
  `supply_orders`, `supply_order_details`, `supply_order_histories`, `supply_order_receipt_histories`,
  `supply_order_states`, `warehouse_product_locations`. (`warehouses` still exists.)
- **New resource without a schema:** `klaviyo` (from the bundled Klaviyo module), which answers only JSON.
- **Fields added** (not mapped, preserved by `update()`):
  - `CartRule`: `total_quantity`, `minimum_product_quantity`, `id_cart_rule_type`
  - `Category`: `redirect_type`, `id_type_redirected`
  - `CustomerMessage`: `id_product`
  - `ImageType`: `image_fitment`
  - `ProductFeatureValue`: `position`
- **Fields removed:** `meta_keywords` from `Category`, `ContentManagementSystem`, `Manufacturer`,
  `Product` and `Supplier`. The entities still send it; 9 ignores it (the product and category update
  tests pass on 9).
- **Fields that became read-only:** `Product.new` (a computed flag). Sending it gives HTTP 400 on 9; 8.x
  ignored it on write. The entities never send it.
- **No Java type changes** among the fields present in both.
- Length limits changed in many places; `validate()` no longer checks lengths, so this has no effect.

## 1.7.8.11

- **Codegen fails for 15 resources:** `GET /api/{resource}?schema=synopsis` (and `?schema=blank`) answers
  HTTP 500 with a PHP notice from PrestaShop itself ("Trying to access array offset on value of type null",
  `classes/webservice/WebserviceOutputBuilder.php` lines 669/716, PHP 7.4.33). Affected: attachments,
  carts, categories, combinations, customer_threads, customers, customizations, manufacturers,
  order_details, order_slip, orders, product_options, products, supply_orders, warehouses.
  Likely a PrestaShop 1.7.8 bug with associations in schemas (inferred, not verified). This only matters
  for running codegen against a 1.7 shop; the shipped entities work.
- The other 53 resources have exactly the same fields as 8.0.5.
- `PATCH` answers HTTP 405.

## Behaviour notes

- **Unset numeric fields** (e.g. `low_stock_threshold`): on 8.0.5 and 1.7 an omitted field keeps its
  value and an empty element is stored as `0`. On 8.2.9 and 9 an omitted field is reset to empty. The
  entities send numeric fields only when they have a value, which keeps the value unchanged on all four
  versions (the combination and product tests check it).

## Not covered

- Resources other than manufacturers, customers, addresses, categories, products and combinations at
  runtime (orders, carts, stock, images…).
- Multishop, image upload against a real shop, and PrestaShop 9's Admin API.
