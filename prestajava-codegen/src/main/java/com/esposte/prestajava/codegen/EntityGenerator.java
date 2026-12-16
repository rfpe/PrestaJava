package com.esposte.prestajava.codegen;

import java.util.List;

/**
 * Generates a Java source file for a PrestaShop entity from a list of {@link FieldDescriptor}s.
 *
 * The generated class:
 * <ul>
 *   <li>Implements {@code PSEntity} from {@code prestajava-core}</li>
 *   <li>Has a field and getter/setter per schema field</li>
 *   <li>Contains {@code toXml(Document)} and {@code fromXml(Element)} using {@code XmlHelper}</li>
 *   <li>Has a public no-arg constructor (required by {@code ResourceContext})</li>
 * </ul>
 */
public class EntityGenerator {

    /**
     * Generates the full Java source for one entity class.
     *
     * @param targetPackage  Java package, e.g. {@code com.myapp.ps.entities}
     * @param resourceName   PrestaShop resource name, e.g. {@code products}
     * @param fields         Parsed field descriptors from {@link SchemaParser}
     * @return Java source code as a string
     */
    public String generate(String targetPackage, String resourceName, List<FieldDescriptor> fields) {
        String className = toClassName(resourceName);
        String xmlRootName = toSingular(resourceName);

        StringBuilder sb = new StringBuilder();

        sb.append("package ").append(targetPackage).append(";\n\n");
        boolean usesMultiLang = fields.stream().anyMatch(f -> f.getType() == FieldDescriptor.FieldType.MULTI_LANG);
        if (usesMultiLang) {
            sb.append("import com.esposte.prestajava.core.MultiLangField;\n");
        }
        sb.append("import com.esposte.prestajava.core.PSEntity;\n");
        sb.append("import com.esposte.prestajava.core.XmlHelper;\n");
        sb.append("import org.w3c.dom.Document;\n");
        sb.append("import org.w3c.dom.Element;\n\n");

        sb.append("/**\n");
        sb.append(" * Generated entity for the PrestaShop '").append(resourceName).append("' resource.\n");
        sb.append(" * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.\n");
        sb.append(" */\n");
        sb.append("public class ").append(className).append(" implements PSEntity {\n\n");

        // Fields — always ensure 'id' is present
        boolean hasId = fields.stream().anyMatch(f -> "id".equals(f.getJavaName()));
        if (!hasId) {
            sb.append("    private Integer id;\n");
        }
        for (FieldDescriptor f : fields) {
            sb.append("    private ").append(f.javaTypeName()).append(" ")
              .append(f.getJavaName()).append(";\n");
        }
        sb.append("\n");

        // resourceName()
        sb.append("    @Override\n");
        sb.append("    public String resourceName() { return \"").append(resourceName).append("\"; }\n\n");

        // getId / setId (delegate to the "id" field)
        sb.append("    @Override\n");
        sb.append("    public Integer getId() { return id; }\n\n");
        sb.append("    @Override\n");
        sb.append("    public void setId(Integer id) { this.id = id; }\n\n");

        // toXml — id is always written (required by PrestaShop in PUT bodies; ignored on POST).
        // read-only fields are excluded (computed by PrestaShop, must not be sent in POST/PUT).
        sb.append("    @Override\n");
        sb.append("    public Element toXml(Document doc) {\n");
        sb.append("        Element el = doc.createElement(\"").append(xmlRootName).append("\");\n");
        sb.append("        XmlHelper.writeInt(el, \"id\", id);\n");
        for (FieldDescriptor f : fields) {
            if ("id".equals(f.getJavaName())) continue; // already written above
            if (f.isReadOnly()) continue;
            appendWriteCall(sb, f);
        }
        sb.append("        return el;\n");
        sb.append("    }\n\n");

        // fromXml — id is always read (PrestaShop never includes <id> in synopsis schema,
        // but does include it in actual GET responses).
        sb.append("    @Override\n");
        sb.append("    public void fromXml(Element el) {\n");
        sb.append("        this.id = XmlHelper.readInt(el, \"id\");\n");
        for (FieldDescriptor f : fields) {
            if ("id".equals(f.getJavaName())) continue; // already read above
            appendReadCall(sb, f);
        }
        sb.append("    }\n\n");

        // validate()
        appendValidateMethod(sb, fields);

        // Getters and setters (skip id — already handled above)
        for (FieldDescriptor f : fields) {
            if ("id".equals(f.getJavaName())) continue;
            String capitalized = capitalize(f.getJavaName());
            sb.append("    public ").append(f.javaTypeName()).append(" get").append(capitalized)
              .append("() { return ").append(f.getJavaName()).append("; }\n\n");
            sb.append("    public void set").append(capitalized).append("(")
              .append(f.javaTypeName()).append(" ").append(f.getJavaName()).append(") { this.")
              .append(f.getJavaName()).append(" = ").append(f.getJavaName()).append("; }\n\n");
        }

        sb.append("}\n");
        return sb.toString();
    }

    private void appendWriteCall(StringBuilder sb, FieldDescriptor f) {
        String xmlName = f.getXmlName();
        String javaName = f.getJavaName();
        switch (f.getType()) {
            case INTEGER:
                sb.append("        XmlHelper.writeInt(el, \"").append(xmlName).append("\", ").append(javaName).append(");\n");
                break;
            case BOOLEAN:
                sb.append("        XmlHelper.writeBoolean(el, \"").append(xmlName).append("\", ").append(javaName).append(");\n");
                break;
            case DECIMAL:
                sb.append("        XmlHelper.writeDecimal(el, \"").append(xmlName).append("\", ").append(javaName).append(");\n");
                break;
            case MULTI_LANG:
                sb.append("        XmlHelper.writeMultiLang(el, \"").append(xmlName).append("\", ").append(javaName).append(");\n");
                break;
            case LOCAL_DATE:
                // LocalDate.toString() is ISO yyyy-MM-dd, which is what PrestaShop expects
                sb.append("        XmlHelper.writeString(el, \"").append(xmlName).append("\", ").append(javaName).append(" != null ? ").append(javaName).append(".toString() : null);\n");
                break;
            case LOCAL_DATE_TIME:
                // LocalDateTime.toString() gives "2024-01-15T10:30" (T separator, seconds dropped when 0);
                // PrestaShop uses "yyyy-MM-dd HH:mm:ss"
                sb.append("        XmlHelper.writeString(el, \"").append(xmlName).append("\", ").append(javaName).append(" != null ? ").append(javaName)
                  .append(".format(java.time.format.DateTimeFormatter.ofPattern(\"yyyy-MM-dd HH:mm:ss\")) : null);\n");
                break;
            default:
                sb.append("        XmlHelper.writeString(el, \"").append(xmlName).append("\", ").append(javaName).append(");\n");
                break;
        }
    }

    private void appendReadCall(StringBuilder sb, FieldDescriptor f) {
        String xmlName = f.getXmlName();
        String javaName = f.getJavaName();
        switch (f.getType()) {
            case INTEGER:
                sb.append("        this.").append(javaName).append(" = XmlHelper.readInt(el, \"").append(xmlName).append("\");\n");
                break;
            case BOOLEAN:
                sb.append("        this.").append(javaName).append(" = XmlHelper.readBoolean(el, \"").append(xmlName).append("\");\n");
                break;
            case DECIMAL:
                sb.append("        this.").append(javaName).append(" = XmlHelper.readDecimal(el, \"").append(xmlName).append("\");\n");
                break;
            case LOCAL_DATE:
                // Guard against MySQL zero-date "0000-00-00" which PrestaShop uses for unset dates
                sb.append("        { String _v = XmlHelper.readString(el, \"").append(xmlName).append("\"); ")
                  .append("this.").append(javaName).append(" = (_v != null && !_v.isEmpty() && !_v.startsWith(\"0000\")) ? java.time.LocalDate.parse(_v) : null; }\n");
                break;
            case LOCAL_DATE_TIME:
                sb.append("        { String _v = XmlHelper.readString(el, \"").append(xmlName).append("\"); ")
                  .append("this.").append(javaName).append(" = (_v != null && !_v.isEmpty() && !_v.startsWith(\"0000\")) ? java.time.LocalDateTime.parse(_v.replace(\" \", \"T\")) : null; }\n");
                break;
            case MULTI_LANG:
                sb.append("        this.").append(javaName).append(" = XmlHelper.readMultiLang(el, \"").append(xmlName).append("\");\n");
                break;
            default:
                sb.append("        this.").append(javaName).append(" = XmlHelper.readString(el, \"").append(xmlName).append("\");\n");
                break;
        }
    }

    private void appendValidateMethod(StringBuilder sb, List<FieldDescriptor> fields) {
        sb.append("    /**\n");
        sb.append("     * Validates required fields and max-size constraints before sending to the API.\n");
        sb.append("     * @throws IllegalStateException if validation fails\n");
        sb.append("     */\n");
        sb.append("    public void validate() {\n");
        boolean hasChecks = false;
        for (FieldDescriptor f : fields) {
            if ("id".equals(f.getJavaName())) continue;
            if (f.isRequired()) {
                hasChecks = true;
                sb.append("        if (").append(f.getJavaName()).append(" == null) ")
                  .append("throw new IllegalStateException(\"'").append(f.getXmlName())
                  .append("' is required\");\n");
            }
            if (f.getMaxSize() > 0 && f.getType() == FieldDescriptor.FieldType.STRING) {
                hasChecks = true;
                sb.append("        if (").append(f.getJavaName()).append(" != null && ")
                  .append(f.getJavaName()).append(".length() > ").append(f.getMaxSize()).append(") ")
                  .append("throw new IllegalStateException(\"'").append(f.getXmlName())
                  .append("' exceeds max length of ").append(f.getMaxSize()).append("\");\n");
            }
        }
        if (!hasChecks) {
            sb.append("        // no required fields or size constraints defined for this resource\n");
        }
        sb.append("    }\n\n");
    }

    /** "products" → "Product", "categories" → "Category" */
    static String toClassName(String resourceName) {
        String singular = toSingular(resourceName);
        StringBuilder sb = new StringBuilder();
        for (String part : singular.split("_")) {
            if (!part.isEmpty()) {
                sb.append(Character.toUpperCase(part.charAt(0))).append(part.substring(1));
            }
        }
        return sb.toString();
    }

    /** Naive singularization: strip trailing 's', handle "ies" → "y". */
    static String toSingular(String plural) {
        if (plural.endsWith("ies")) return plural.substring(0, plural.length() - 3) + "y";
        if (plural.endsWith("sses")) return plural.substring(0, plural.length() - 2);
        if (plural.endsWith("s") && !plural.endsWith("ss")) return plural.substring(0, plural.length() - 1);
        return plural;
    }

    private String capitalize(String s) {
        if (s == null || s.isEmpty()) return s;
        return Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }
}
