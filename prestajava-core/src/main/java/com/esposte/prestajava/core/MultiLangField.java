package com.esposte.prestajava.core;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Represents a multilingual text field in PrestaShop.
 *
 * XML form:
 * <pre>{@code
 * <name>
 *   <language id="1">Apple</language>
 *   <language id="2">Maçã</language>
 * </name>
 * }</pre>
 *
 * Usage:
 * <pre>{@code
 * MultiLangField name = MultiLangField.of(1, "Apple").with(2, "Maçã");
 * String english = name.get(1);
 * }</pre>
 */
public final class MultiLangField {

    private final Map<Integer, String> values;

    private MultiLangField(Map<Integer, String> values) {
        this.values = Collections.unmodifiableMap(new LinkedHashMap<>(values));
    }

    public static MultiLangField empty() {
        return new MultiLangField(new LinkedHashMap<>());
    }

    public static MultiLangField of(int langId, String value) {
        Map<Integer, String> m = new LinkedHashMap<>();
        m.put(langId, value);
        return new MultiLangField(m);
    }

    /** Returns a new instance with the additional language entry. */
    public MultiLangField with(int langId, String value) {
        Map<Integer, String> copy = new LinkedHashMap<>(values);
        copy.put(langId, value);
        return new MultiLangField(copy);
    }

    public String get(int langId) {
        return values.get(langId);
    }

    public Map<Integer, String> asMap() {
        return values;
    }

    public boolean isEmpty() {
        return values.isEmpty();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MultiLangField)) return false;
        return Objects.equals(values, ((MultiLangField) o).values);
    }

    @Override
    public int hashCode() {
        return Objects.hash(values);
    }

    @Override
    public String toString() {
        return "MultiLangField" + values;
    }
}
