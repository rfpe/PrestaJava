package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.MultiLangField;
import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'groups' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class Group implements PSEntity {

    private Integer id;
    private java.math.BigDecimal reduction;
    private String priceDisplayMethod;
    private String showPrices;
    private java.time.LocalDateTime dateAdd;
    private java.time.LocalDateTime dateUpd;
    private MultiLangField name;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "reduction",
            "price_display_method",
            "show_prices",
            "date_add",
            "date_upd",
            "name");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "groups"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("group");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeDecimal(el, "reduction", reduction);
        XmlHelper.writeString(el, "price_display_method", priceDisplayMethod);
        XmlHelper.writeString(el, "show_prices", showPrices == null || showPrices.isEmpty() ? null : showPrices);
        XmlHelper.writeString(el, "date_add", dateAdd != null ? dateAdd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        XmlHelper.writeString(el, "date_upd", dateUpd != null ? dateUpd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        XmlHelper.writeMultiLang(el, "name", name);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.reduction = XmlHelper.readDecimal(el, "reduction");
        this.priceDisplayMethod = XmlHelper.readString(el, "price_display_method");
        this.showPrices = XmlHelper.readString(el, "show_prices");
        { String _v = XmlHelper.readString(el, "date_add"); this.dateAdd = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDateTime.parse(_v.replace(" ", "T")) : null; }
        { String _v = XmlHelper.readString(el, "date_upd"); this.dateUpd = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDateTime.parse(_v.replace(" ", "T")) : null; }
        this.name = XmlHelper.readMultiLang(el, "name");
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
        if (priceDisplayMethod == null) throw new IllegalStateException("'price_display_method' is required");
        if (name == null) throw new IllegalStateException("'name' is required");
    }

    public java.math.BigDecimal getReduction() { return reduction; }

    public void setReduction(java.math.BigDecimal reduction) { this.reduction = reduction; }

    public String getPriceDisplayMethod() { return priceDisplayMethod; }

    public void setPriceDisplayMethod(String priceDisplayMethod) { this.priceDisplayMethod = priceDisplayMethod; }

    public String getShowPrices() { return showPrices; }

    public void setShowPrices(String showPrices) { this.showPrices = showPrices; }

    public java.time.LocalDateTime getDateAdd() { return dateAdd; }

    public void setDateAdd(java.time.LocalDateTime dateAdd) { this.dateAdd = dateAdd; }

    public java.time.LocalDateTime getDateUpd() { return dateUpd; }

    public void setDateUpd(java.time.LocalDateTime dateUpd) { this.dateUpd = dateUpd; }

    public MultiLangField getName() { return name; }

    public void setName(MultiLangField name) { this.name = name; }

}
