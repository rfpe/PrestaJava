package com.esposte.prestajava;

import com.esposte.prestajava.core.HttpExecutor;
import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.ResourceContext;

import java.io.File;

/**
 * Entry point for the PrestaJava client library.
 * Validated against the PrestaShop 8.x WebService API (8.0.5 and 8.2.9); 1.7 and 9 are not yet
 * supported, see docs/compatibility.md.
 *
 * <pre>{@code
 * PrestaShopClient client = PrestaShopClient.builder()
 *     .baseUrl("https://myshop.com")
 *     .apiKey("MYKEY")
 *     .build();
 *
 * // Typed resource context
 * ResourceContext<Product> products = client.resource(Product.class);
 * Product p = products.get(42);
 * products.create(p);
 *
 * // Fluent filter
 * List<Product> results = client.resource(Product.class)
 *     .filter()
 *     .where("active", 1)
 *     .display("full")
 *     .limit(10)
 *     .fetch();
 * }</pre>
 */
public class PrestaShopClient {

    private final HttpExecutor http;

    private PrestaShopClient(Builder builder) {
        this.http = new HttpExecutor(builder.baseUrl, builder.apiKey);
    }

    /**
     * Uploads an image file to a PrestaShop image endpoint.
     * The {@code path} should be relative to {@code /api/}, e.g. {@code "images/products/22"}.
     * Returns the raw XML response from PrestaShop.
     */
    public String uploadImage(String path, File imageFile) {
        return http.uploadImage(path, imageFile);
    }

    /**
     * Returns a typed {@link ResourceContext} for the given entity class.
     * The entity class must implement {@link PSEntity} and have a public no-arg constructor.
     * Use generated classes from {@code prestajava-codegen}, or implement {@link PSEntity} manually.
     */
    public <T extends PSEntity> ResourceContext<T> resource(Class<T> entityClass) {
        return new ResourceContext<>(entityClass, http);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {

        private String baseUrl;
        private String apiKey;

        private Builder() {}

        /**
         * Base URL of the PrestaShop installation, e.g. {@code https://myshop.com}.
         * The {@code /api/} path prefix is appended automatically.
         */
        public Builder baseUrl(String baseUrl) {
            this.baseUrl = baseUrl;
            return this;
        }

        /** PrestaShop WebService API key. */
        public Builder apiKey(String apiKey) {
            this.apiKey = apiKey;
            return this;
        }

        public PrestaShopClient build() {
            if (baseUrl == null || baseUrl.isEmpty()) {
                throw new IllegalStateException("baseUrl is required");
            }
            if (apiKey == null || apiKey.isEmpty()) {
                throw new IllegalStateException("apiKey is required");
            }
            return new PrestaShopClient(this);
        }
    }
}
