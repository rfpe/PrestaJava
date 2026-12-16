package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.MultiLangField;
import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'currencies' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class Currency implements PSEntity {

    private Integer id;
    private MultiLangField names;
    private String name;
    private MultiLangField symbol;
    private String isoCode;
    private String numericIsoCode;
    private String precision;
    private java.math.BigDecimal conversionRate;
    private Boolean deleted;
    private Boolean active;
    private String unofficial;
    private String modified;
    private MultiLangField pattern;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "names",
            "name",
            "symbol",
            "iso_code",
            "numeric_iso_code",
            "precision",
            "conversion_rate",
            "deleted",
            "active",
            "unofficial",
            "modified",
            "pattern");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "currencies"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("currency");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeMultiLang(el, "names", names);
        XmlHelper.writeString(el, "name", name);
        XmlHelper.writeMultiLang(el, "symbol", symbol);
        XmlHelper.writeString(el, "iso_code", isoCode);
        XmlHelper.writeString(el, "numeric_iso_code", numericIsoCode);
        XmlHelper.writeString(el, "precision", precision == null || precision.isEmpty() ? null : precision);
        XmlHelper.writeDecimal(el, "conversion_rate", conversionRate);
        XmlHelper.writeBoolean(el, "deleted", deleted);
        XmlHelper.writeBoolean(el, "active", active);
        XmlHelper.writeString(el, "unofficial", unofficial == null || unofficial.isEmpty() ? null : unofficial);
        XmlHelper.writeString(el, "modified", modified == null || modified.isEmpty() ? null : modified);
        XmlHelper.writeMultiLang(el, "pattern", pattern);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.names = XmlHelper.readMultiLang(el, "names");
        this.name = XmlHelper.readString(el, "name");
        this.symbol = XmlHelper.readMultiLang(el, "symbol");
        this.isoCode = XmlHelper.readString(el, "iso_code");
        this.numericIsoCode = XmlHelper.readString(el, "numeric_iso_code");
        this.precision = XmlHelper.readString(el, "precision");
        this.conversionRate = XmlHelper.readDecimal(el, "conversion_rate");
        this.deleted = XmlHelper.readBoolean(el, "deleted");
        this.active = XmlHelper.readBoolean(el, "active");
        this.unofficial = XmlHelper.readString(el, "unofficial");
        this.modified = XmlHelper.readString(el, "modified");
        this.pattern = XmlHelper.readMultiLang(el, "pattern");
        this.unmappedFields = UnmappedFields.capture(el, MAPPED_FIELDS);
    }

    /**
     * Fields from the last response that this class does not map (e.g. added by a newer
     * PrestaShop version). They are sent back unchanged by update().
     */
    public UnmappedFields getUnmappedFields() { return unmappedFields; }

    /**
     * Checks that required fields are set before sending to the API.
     * @throws IllegalStateException if a required field is null
     */
    public void validate() {
        if (name == null) throw new IllegalStateException("'name' is required");
        if (isoCode == null) throw new IllegalStateException("'iso_code' is required");
        if (conversionRate == null) throw new IllegalStateException("'conversion_rate' is required");
    }

    public MultiLangField getNames() { return names; }

    public void setNames(MultiLangField names) { this.names = names; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public MultiLangField getSymbol() { return symbol; }

    public void setSymbol(MultiLangField symbol) { this.symbol = symbol; }

    public String getIsoCode() { return isoCode; }

    public void setIsoCode(String isoCode) { this.isoCode = isoCode; }

    public String getNumericIsoCode() { return numericIsoCode; }

    public void setNumericIsoCode(String numericIsoCode) { this.numericIsoCode = numericIsoCode; }

    public String getPrecision() { return precision; }

    public void setPrecision(String precision) { this.precision = precision; }

    public java.math.BigDecimal getConversionRate() { return conversionRate; }

    public void setConversionRate(java.math.BigDecimal conversionRate) { this.conversionRate = conversionRate; }

    public Boolean getDeleted() { return deleted; }

    public void setDeleted(Boolean deleted) { this.deleted = deleted; }

    public Boolean getActive() { return active; }

    public void setActive(Boolean active) { this.active = active; }

    public String getUnofficial() { return unofficial; }

    public void setUnofficial(String unofficial) { this.unofficial = unofficial; }

    public String getModified() { return modified; }

    public void setModified(String modified) { this.modified = modified; }

    public MultiLangField getPattern() { return pattern; }

    public void setPattern(MultiLangField pattern) { this.pattern = pattern; }

}
