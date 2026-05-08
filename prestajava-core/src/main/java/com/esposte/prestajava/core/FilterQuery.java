package com.esposte.prestajava.core;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Fluent builder for PrestaShop filter queries.
 *
 * <pre>{@code
 * List<Product> results = client.resource(Product.class)
 *     .filter()
 *     .where("name", "Apple")
 *     .where("active", 1)
 *     .display("full")
 *     .limit(10)
 *     .offset(0)
 *     .sortBy("name", SortOrder.ASC)
 *     .fetch();
 * }</pre>
 *
 * Produces: {@code ?filter[name]=[Apple]&filter[active]=[1]&display=full&limit=10&sort=[name_ASC]}
 *
 * <p>When both {@code limit} and {@code offset} are set, they are combined into PrestaShop's
 * {@code limit=offset,count} syntax (e.g. {@code limit=10,5} to skip 10 and return 5).</p>
 */
public class FilterQuery<T extends PSEntity> {

    private final ResourceContext<T> context;

    private final List<String[]> filters = new ArrayList<>();
    private String display = "full";
    private Integer limit;
    private Integer offset;
    private String sortField;
    private SortOrder sortOrder;

    FilterQuery(ResourceContext<T> context) {
        this.context = context;
    }

    /**
     * Adds a filter condition. Value is matched with PrestaShop's {@code filter[field]=[value]} syntax.
     * <p>
     * Note: {@code %} wildcards do not work — PrestaShop sanitizes {@code %} from filter values before
     * the SQL query, so patterns like {@code filter[name]=[apple%]} return no results. Use exact values instead.
     * </p>
     */
    public FilterQuery<T> where(String field, Object value) {
        filters.add(new String[]{field, String.valueOf(value)});
        return this;
    }

    /**
     * Controls which fields are returned. Use {@code "full"} for all fields,
     * or pass specific field names.
     */
    public FilterQuery<T> display(String... fields) {
        if (fields.length == 1 && "full".equals(fields[0])) {
            this.display = "full";
        } else {
            this.display = "[" + String.join(",", fields) + "]";
        }
        return this;
    }

    public FilterQuery<T> limit(int limit) {
        this.limit = limit;
        return this;
    }

    public FilterQuery<T> offset(int offset) {
        this.offset = offset;
        return this;
    }

    public FilterQuery<T> sortBy(String field, SortOrder order) {
        this.sortField = field;
        this.sortOrder = order;
        return this;
    }

    /** Executes the filter query and returns matching entities. */
    public List<T> fetch() {
        return context.executeFilter(buildQueryString());
    }

    /**
     * Builds the query string without the leading {@code ?}.
     * Visible for testing.
     */
    String buildQueryString() {
        List<String> parts = new ArrayList<>();

        for (String[] filter : filters) {
            parts.add("filter[" + filter[0] + "]=[" + filter[1] + "]");
        }

        parts.add("display=" + display);

        if (limit != null && offset != null) {
            parts.add("limit=" + offset + "," + limit);
        } else if (limit != null) {
            parts.add("limit=" + limit);
        } else if (offset != null) {
            throw new IllegalStateException("offset() requires limit() to be set");
        }

        if (sortField != null) {
            String order = (sortOrder == SortOrder.DESC) ? "DESC" : "ASC";
            parts.add("sort=[" + sortField + "_" + order + "]");
        }

        return parts.stream().collect(Collectors.joining("&"));
    }
}
