# PrestaJava

[![CI](https://github.com/rfpe/PrestaJava/actions/workflows/ci.yml/badge.svg)](https://github.com/rfpe/PrestaJava/actions/workflows/ci.yml)
[![CodeQL](https://github.com/rfpe/PrestaJava/actions/workflows/codeql.yml/badge.svg)](https://github.com/rfpe/PrestaJava/actions/workflows/codeql.yml)
[![Quality Gate](https://sonarcloud.io/api/project_badges/measure?project=rfpe_PrestaJava&metric=alert_status)](https://sonarcloud.io/summary/new_code?id=rfpe_PrestaJava)
[![Coverage](https://sonarcloud.io/api/project_badges/measure?project=rfpe_PrestaJava&metric=coverage)](https://sonarcloud.io/summary/new_code?id=rfpe_PrestaJava)
[![License: MIT](https://img.shields.io/badge/License-MIT-green.svg)](LICENSE)
[![Java 11+](https://img.shields.io/badge/Java-11%2B-blue?logo=openjdk)](https://adoptium.net/)
[![Maven](https://img.shields.io/badge/Build-Maven-orange?logo=apachemaven)](https://maven.apache.org/)
[![PrestaShop 8.x](https://img.shields.io/badge/PrestaShop-8.0%20%7C%208.2-purple)](docs/compatibility.md)

A type-safe, zero-dependency Java client library for the PrestaShop WebService REST API.

> **Compatibility:** the entities are generated from **PrestaShop 8.2.9**, the latest release of the most used line, and are regenerated when a new one comes out.
>
> | PrestaShop | Status |
> |---|---|
> | **8.2.9** | ✅ Baseline: entities match the schema exactly; live tests pass |
> | 8.0.5 | ✅ Supported: live tests pass; 3 newer fields are ignored by PrestaShop |
> | 9.2.1 | ⚠️ Works with differences: live tests pass; fields added in 9 are not typed (`update()` preserves them), `order_returns` is not mapped, 6 supply-order/warehouse resources no longer exist |
> | 1.7.8.11 | ⚠️ Works: live tests pass; codegen against a 1.7 shop fails on 15 resources (a PrestaShop bug) |
>
> Details and how the baseline is updated: [docs/compatibility.md](docs/compatibility.md).

---

## Features

- **Full CRUD** — create, read, update, delete any PrestaShop resource with a single method call
- **Fluent filter API** — chainable filters, sorting, pagination, and field selection
- **Multilingual field support** — first-class handling of `<language id="N">` fields
- **Strong typing** — 68 pre-generated entity classes covering all standard PrestaShop resources
- **Zero runtime dependencies** — uses only Java 11 built-ins (`java.net.http`, DOM XML); tested on Java 11, 17, 21 and 25
- **Structured error handling** — domain-specific exceptions with field-level validation messages
- **Image upload** — multipart upload support for product images
- **Code generator CLI** — auto-generate entity classes from any live shop's schema introspection endpoint

---

## Table of Contents

1. [Modules](#modules)
2. [Installation](#installation)
3. [Quick Start](#quick-start)
4. [Filtering & Querying](#filtering--querying)
5. [Multilingual Fields](#multilingual-fields)
6. [Image Upload](#image-upload)
7. [Error Handling](#error-handling)
8. [Build & Test](#build--test)
9. [Code Generation](#code-generation)
10. [Local Development Environment](#local-development-environment)
11. [Known API Behaviours](#known-api-behaviours)

---

## Modules

| Module | Description |
|---|---|
| `prestajava-core` | Runtime library — zero external runtime dependencies (Java 11 built-ins only). |
| `prestajava-codegen` | Developer CLI — generates `PSEntity` Java classes from the PrestaShop schema introspection endpoint. Never a runtime dependency. |

---

## Installation

Add `prestajava-core` to your Maven project:

```xml
<dependency>
    <groupId>com.esposte</groupId>
    <artifactId>prestajava-core</artifactId>
    <version>0.2</version>
</dependency>
```

> **Not yet on Maven Central.** Until a release is published, build and install locally with `mvn install` from the repo root, or consume via GitHub Packages at `https://maven.pkg.github.com/rfpe/PrestaJava`.

---

## Quick Start

```java
PrestaShopClient client = PrestaShopClient.builder()
    .baseUrl("http://localhost:8080")
    .apiKey(System.getenv("PRESTASHOP_API_KEY")) // never hardcode the key
    .build();

// Get a product by ID
Product product = client.resource(Product.class).get(1);
System.out.println(product.getName().get(1)); // language id 1

// Create a resource
Manufacturer m = new Manufacturer();
m.setName("Acme");
m.setActive(true);
Manufacturer created = client.resource(Manufacturer.class).create(m);

// Update a resource
created.setName("Acme Corp");
client.resource(Manufacturer.class).update(created);

// Delete a resource
client.resource(Manufacturer.class).delete(created.getId());

// List all IDs for a resource type
List<Integer> ids = client.resource(Product.class).list();
```

### How `update()` treats your data

PrestaShop's `PUT` replaces the whole resource: any field missing from the request is reset to its default. To make `get()` followed by `update()` safe:

- **Fields the entity class does not map** (for example fields added by a newer PrestaShop version) are kept from the last response and sent back unchanged. `entity.getUnmappedFields()` shows which ones.
- **`null` values are not sent**, so PrestaShop keeps its default (an unset value stays unset instead of becoming `""` or `0`). To clear a text field, set it to `""`.
- **Associations** (e.g. a product's categories) are not sent; PrestaShop keeps them.
- `validate()` only checks required fields; length limits vary between PrestaShop versions and are left to PrestaShop.

See [`prestajava-core/src/main/java/com/esposte/prestajava/sample/UsageExamples.java`](prestajava-core/src/main/java/com/esposte/prestajava/sample/UsageExamples.java) for a full runnable example covering products, manufacturers, orders, stock, and categories. It reads the shop URL and key from the `PRESTASHOP_URL` and `PRESTASHOP_API_KEY` environment variables.

> **Use HTTPS outside local development.** The API key is sent with HTTP Basic auth on every request, so over plain `http://` anyone on the network path can read it.

---

## Filtering & Querying

The fluent filter API supports field filters, sorting, pagination, and field selection:

```java
// Active products, sorted by price descending, first 10 results
List<Product> products = client.resource(Product.class)
    .filter()
    .where("active", 1)
    .display("full")
    .sortBy("price", SortOrder.DESC)
    .limit(10)
    .fetch();

// Paginate: offset 20, fetch 10
List<Product> page = client.resource(Product.class)
    .filter()
    .display("full")
    .offset(20)
    .limit(10)
    .fetch();

// Select specific fields only
List<Product> slim = client.resource(Product.class)
    .filter()
    .display("id", "reference", "price")
    .fetch();
```

Filter values are URL-encoded for you, so they can contain spaces, `&` or `+`. They cannot contain `[` or `]`: PrestaShop cannot escape them and silently ignores such a filter, returning every record, so `where()` rejects them with `IllegalArgumentException`. Field names (in `where`, `display` and `sortBy`) may only contain letters, digits and `_`; anything else throws `IllegalArgumentException`.

---

## Multilingual Fields

Fields like `name` and `description` are indexed by language ID:

```java
Product product = client.resource(Product.class).get(1);

// Read by language ID
String nameInEnglish = product.getName().get(1);
String nameInFrench  = product.getName().get(2);

// Write multilingual values
MultiLangField name = MultiLangField.of(1, "Widget", 2, "Gadget");
product.setName(name);
client.resource(Product.class).update(product);
```

To filter on a translatable field, use the per-language syntax:

```java
// filter[name][1]=[My Product]
.where("name", 1, "My Product")
```

---

## Image Upload

```java
// Path is relative to /api/ — use "images/products/{productId}" to attach to a product
File imageFile = new File("/path/to/product.jpg");
String xmlResponse = client.uploadImage("images/products/22", imageFile);
```

---

## Error Handling

All exceptions extend `PSException` (a `RuntimeException`). Catch the base class or a specific subclass depending on how granular your handling needs to be.

| Exception | HTTP Status | When Thrown |
|---|---|---|
| `PSAuthException` | 401 / 403 | API key is missing, invalid, or lacks permission for the resource or verb. |
| `PSNotFoundException` | 404 | A `get()` or `delete()` targets an ID that does not exist. |
| `PSValidationException` | 400 / 422 | PrestaShop rejected the payload. Call `getErrors()` for field-level messages. |
| `PSApiException` | other 4xx / 5xx | Unexpected HTTP error. Call `getResponseBody()` for the raw response. |
| `PSException` | — | Base class; also thrown for non-HTTP errors (XML parse failure, I/O error). |

```java
try {
    Product p = client.resource(Product.class).get(99999);
} catch (PSNotFoundException e) {
    // resource does not exist
} catch (PSAuthException e) {
    // bad or missing API key
} catch (PSValidationException e) {
    e.getErrors().forEach(System.err::println);
} catch (PSException e) {
    System.err.println("HTTP " + e.getStatusCode() + ": " + e.getMessage());
}
```

---

## Build & Test

Install both modules (codegen depends on core at build time):

```bash
mvn install
```

Run tests:

```bash
mvn test                           # all tests
mvn test -Dtest=FilterQueryTest    # single test class
mvn test -pl prestajava-core       # one sub-module
mvn verify                         # tests + JaCoCo coverage report
```

Coverage reports are written to `<module>/target/site/jacoco/index.html`.

### Continuous integration

GitHub Actions (free for public repositories) runs on every push and pull request:

| Workflow | What it does |
|---|---|
| [`ci.yml`](.github/workflows/ci.yml) | Builds and tests on JDK 11, 17, 21 and 25 (the LTS releases from the minimum, Java 11, up), measures coverage with JaCoCo, then sends results to [SonarQube Cloud](https://sonarcloud.io/summary/new_code?id=rfpe_PrestaJava) for static analysis. |
| [`codeql.yml`](.github/workflows/codeql.yml) | GitHub CodeQL security scan (also weekly). Findings appear under **Security → Code scanning**. |
| [`dependabot.yml`](.github/dependabot.yml) | Weekly pull requests for outdated Maven dependencies and Actions. |

Generated entity classes (`entities/`) and the sample are excluded from coverage.

---

## Code Generation

Generate entity classes from a live shop's schema introspection endpoint:

```bash
# The key can be passed with --key, but the environment variable keeps it
# out of your shell history and the process list
export PRESTASHOP_API_KEY=YOUR_API_KEY

# Single resource
java -jar prestajava-codegen/target/prestajava-codegen-0.2-jar-with-dependencies.jar \
  --url http://localhost:8080 \
  --resource products \
  --package com.esposte.prestajava.entities \
  --output prestajava-core/src/main/java

# All resources at once
java -jar prestajava-codegen/target/prestajava-codegen-0.2-jar-with-dependencies.jar \
  --url http://localhost:8080 \
  --all \
  --package com.esposte.prestajava.entities \
  --output prestajava-core/src/main/java
```

Re-run codegen whenever the PrestaShop schema changes (e.g. after adding a custom field via the back-office).

> **Java version note:** `prestajava-codegen` requires Java 11+. If your default `java` is older, point at the correct JDK explicitly:
> ```bash
> /path/to/jdk-11/bin/java -jar prestajava-codegen-0.2-jar-with-dependencies.jar ...
> ```

---

## Local Development Environment

`dev/shop.sh` starts a self-contained PrestaShop 8.2.9 (the entity baseline) + MySQL 5.7 stack with Docker Compose, then enables the WebService API and creates an API key with full permissions, with no back-office steps needed.

```bash
dev/shop.sh up       # first run installs the shop (~2-4 minutes)
dev/shop.sh status   # GET /api/ with the dev key
dev/shop.sh down     # stop and delete everything, including the database
```

Other PrestaShop versions, or several shops side by side, are selected with environment variables (each version gets its own Docker Compose project):

```bash
PS_VERSION=9.2.1 SHOP_PORT=8090 MYSQL_PORT=3390 dev/shop.sh up
```

| Variable | Default | Meaning |
|---|---|---|
| `PS_VERSION` | `8.2.9` | `prestashop/prestashop` image tag (tested: 8.2.9, 8.0.5, 9.2.1, 1.7.8.11) |
| `MYSQL_VERSION` | `5.7` | `mysql` image tag |
| `SHOP_PORT` | `8080` | Shop port on 127.0.0.1 |
| `MYSQL_PORT` | `3307` | MySQL port on 127.0.0.1 |
| `ADMIN_FOLDER` | `adminABACATE` (`admin-dev` on 9.x) | Back-office folder; PrestaShop 9's installer only accepts `admin-dev` |

Pass the same variables to `status` and `down`.

### Access

| What | Value |
|---|---|
| Shop front | http://localhost:8080 |
| Admin panel | http://localhost:8080/adminABACATE (`/admin-dev` on 9.x) |
| Admin e-mail | `demo@prestashop.com` |
| Admin password | `prestashop_demo` |
| WebService API key | `WWRRRXXRJSDLSTZ3751CLC4SNABIWRU4` (override with `PRESTASHOP_API_KEY`) |
| MySQL (from host) | `127.0.0.1:3307`, `root` / `admin` |

> These credentials are for the local dev shop only, which listens on 127.0.0.1. Generate a new key in **Back-office → Advanced Parameters → Webservice** for any other environment.

### Integration tests

`LiveShopTest` runs against a real shop and is skipped unless `PRESTASHOP_IT_URL` is set:

```bash
dev/shop.sh up
PRESTASHOP_IT_URL=http://localhost:8080 mvn test -pl prestajava-core -Dtest=LiveShopTest
```

The tests create and delete their own manufacturers. On demo data they only perform reads and unchanged updates.

In CI, the [Live tests](.github/workflows/live-tests.yml) workflow runs them against PrestaShop 8.2.9, 8.0.5, 9.2.1 and 1.7.8.11 in parallel. Installing the shops takes a few minutes, so it does not run on every push, only:

- on pull requests with the **`live-tests`** label (when the label is added and on every later push). Add it to PRs that change entities, the codegen or how requests are built;
- every Monday on `main`, to catch changes in the PrestaShop images;
- manually from **Actions → Live tests → Run workflow**, for all versions or one.

---

## Known API Behaviours

These are quirks of the PrestaShop WebService API (observed on 8.0.5 and 8.2.9; the bracket behaviour also on 9.2.1 and 1.7.8.11) that affect this client:

- **`%` wildcard in filters** — PrestaShop sanitizes `%` from filter values before the SQL query, so `filter[reference]=[demo%]` returns no results. Use exact values or integer field filters instead.
- **Brackets in filter values** — `filter[name]=[A[x]B]` is not an error: PrestaShop ignores the filter and returns every record. `FilterQuery` rejects such values.
- **Sort on `date_add` for orders** — `sort=[date_add_DESC]` returns HTTP 500 on the orders endpoint. Use `sort=[id_DESC]` as a workaround.
- **`search` resource** — Returns HTTP 400 on the blank-schema endpoint. It is not a standard CRUD resource and cannot be used with this client.
- **Multilingual field filters** — To filter on a translatable field use the per-language syntax `filter[name][LANG_ID]=[value]` (`.where("name", langId, value)`). Plain `filter[name]=[value]` is not supported.
- **`PUT` resets omitted fields** — Sending only some fields resets the others. Always `get()` before `update()` (see [How `update()` treats your data](#how-update-treats-your-data)).
- **Product `position_in_category`** — Sending it in a product `PUT`, even unchanged, makes PrestaShop 8.x answer HTTP 500 (a PHP warning in `Product::setWsPositionInCategory`). `Product` reads it but never sends it.
- **Product `new`** — A computed flag: 8.x ignores it on write and 9.x rejects it (HTTP 400). `Product` reads it but never sends it.
- **Customer `secure_key`** — Every customer `PUT` clears `secure_key` and refreshes `last_passwd_gen` on the server, even with plain requests that do not use this library. `secure_key` is read-only, so it cannot be sent back. A `PATCH` keeps it.

---

## License

[MIT](LICENSE)
