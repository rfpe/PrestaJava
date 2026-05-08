package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.MultiLangField;
import com.esposte.prestajava.core.PSEntity;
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
        XmlHelper.writeString(el, "precision", precision);
        XmlHelper.writeDecimal(el, "conversion_rate", conversionRate);
        XmlHelper.writeBoolean(el, "deleted", deleted);
        XmlHelper.writeBoolean(el, "active", active);
        XmlHelper.writeString(el, "unofficial", unofficial);
        XmlHelper.writeString(el, "modified", modified);
        XmlHelper.writeMultiLang(el, "pattern", pattern);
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
    }

    /**
     * Validates required fields and max-size constraints before sending to the API.
     * @throws IllegalStateException if validation fails
     */
    public void validate() {
        if (name == null) throw new IllegalStateException("'name' is required");
        if (name != null && name.length() > 255) throw new IllegalStateException("'name' exceeds max length of 255");
        if (isoCode == null) throw new IllegalStateException("'iso_code' is required");
        if (isoCode != null && isoCode.length() > 3) throw new IllegalStateException("'iso_code' exceeds max length of 3");
        if (numericIsoCode != null && numericIsoCode.length() > 3) throw new IllegalStateException("'numeric_iso_code' exceeds max length of 3");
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
