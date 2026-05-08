package com.esposte.prestajava.codegen;

/**
 * Describes a single field parsed from a PrestaShop synopsis-schema XML.
 */
public class FieldDescriptor {

    public enum FieldType {
        INTEGER,
        BOOLEAN,
        DECIMAL,
        STRING,
        LOCAL_DATE,
        LOCAL_DATE_TIME,
        MULTI_LANG
    }

    private final String xmlName;
    private final String javaName;
    private final FieldType type;
    private final boolean required;
    private final boolean readOnly;
    private final boolean notFilterable;
    private final int maxSize;    // -1 = unset
    private final String format;  // null = unset; e.g. "isEmail", "isPrice"

    public FieldDescriptor(String xmlName, String javaName, FieldType type, boolean required) {
        this(xmlName, javaName, type, required, false, false, -1, null);
    }

    public FieldDescriptor(String xmlName, String javaName, FieldType type,
                           boolean required, boolean readOnly, boolean notFilterable,
                           int maxSize, String format) {
        this.xmlName = xmlName;
        this.javaName = javaName;
        this.type = type;
        this.required = required;
        this.readOnly = readOnly;
        this.notFilterable = notFilterable;
        this.maxSize = maxSize;
        this.format = format;
    }

    public String getXmlName() { return xmlName; }
    public String getJavaName() { return javaName; }
    public FieldType getType() { return type; }
    public boolean isRequired() { return required; }
    public boolean isReadOnly() { return readOnly; }
    public boolean isNotFilterable() { return notFilterable; }
    public int getMaxSize() { return maxSize; }
    public String getFormat() { return format; }

    /** Java type name for declarations and imports. */
    public String javaTypeName() {
        switch (type) {
            case INTEGER:    return "Integer";
            case BOOLEAN:    return "Boolean";
            case DECIMAL:    return "java.math.BigDecimal";
            case LOCAL_DATE: return "java.time.LocalDate";
            case LOCAL_DATE_TIME: return "java.time.LocalDateTime";
            case MULTI_LANG: return "MultiLangField";
            default:         return "String";
        }
    }

    @Override
    public String toString() {
        return javaName + " : " + type
                + (required ? " [required]" : "")
                + (readOnly ? " [readOnly]" : "")
                + (maxSize > 0 ? " [max=" + maxSize + "]" : "");
    }
}
