package com.esposte.prestajava.core;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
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

    /** Field names are restricted to PrestaShop's snake_case identifiers to prevent query injection. */
    private static final Pattern FIELD_NAME = Pattern.compile("[A-Za-z0-9_]+");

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
     * Values cannot contain {@code [} or {@code ]}: PrestaShop has no way to escape them and,
     * instead of failing, ignores the whole filter and returns every record. Such values are
     * rejected with {@link IllegalArgumentException}.
     * </p>
     * <p>
     * Note: {@code %} wildcards do not work — PrestaShop sanitizes {@code %} from filter values before
     * the SQL query, so patterns like {@code filter[name]=[apple%]} return no results. Use exact values instead.
     * </p>
     */
    public FilterQuery<T> where(String field, Object value) {
        filters.add(new String[]{requireFieldName(field), requireFilterValue(value)});
        return this;
    }

    /**
     * Adds a filter on a multilingual field for one language,
     * producing {@code filter[field][langId]=[value]}.
     */
    public FilterQuery<T> where(String field, int langId, Object value) {
        if (langId <= 0) {
            throw new IllegalArgumentException("langId must be positive, got " + langId);
        }
        filters.add(new String[]{requireFieldName(field) + "][" + langId, requireFilterValue(value)});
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
            for (String f : fields) requireFieldName(f);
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
        this.sortField = requireFieldName(field);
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
            // Encode the value so characters like & # ] cannot break out of the filter
            // and inject extra query parameters. PHP decodes it before PrestaShop parses it,
            // so operators such as [1|5] or [1,10] keep working.
            parts.add("filter[" + filter[0] + "]=[" + URLEncoder.encode(filter[1], StandardCharsets.UTF_8) + "]");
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

    private static String requireFilterValue(Object value) {
        String text = String.valueOf(value);
        if (text.indexOf('[') >= 0 || text.indexOf(']') >= 0) {
            throw new IllegalArgumentException("Filter values cannot contain '[' or ']': PrestaShop "
                    + "ignores such a filter and returns every record. Value: '" + text + "'");
        }
        return text;
    }

    private static String requireFieldName(String field) {
        if (field == null || !FIELD_NAME.matcher(field).matches()) {
            throw new IllegalArgumentException("Invalid field name: '" + field
                    + "' (only letters, digits and underscore are allowed)");
        }
        return field;
    }
}
