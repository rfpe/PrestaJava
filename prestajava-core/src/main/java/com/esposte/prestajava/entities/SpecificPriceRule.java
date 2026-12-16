package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'specific_price_rules' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class SpecificPriceRule implements PSEntity {

    private Integer id;
    private Integer idShop;
    private Integer idCountry;
    private Integer idCurrency;
    private Integer idGroup;
    private String name;
    private String fromQuantity;
    private java.math.BigDecimal price;
    private java.math.BigDecimal reduction;
    private java.math.BigDecimal reductionTax;
    private String reductionType;
    private String from;
    private String to;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_shop",
            "id_country",
            "id_currency",
            "id_group",
            "name",
            "from_quantity",
            "price",
            "reduction",
            "reduction_tax",
            "reduction_type",
            "from",
            "to");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "specific_price_rules"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("specific_price_rule");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_shop", idShop);
        XmlHelper.writeInt(el, "id_country", idCountry);
        XmlHelper.writeInt(el, "id_currency", idCurrency);
        XmlHelper.writeInt(el, "id_group", idGroup);
        XmlHelper.writeString(el, "name", name);
        XmlHelper.writeString(el, "from_quantity", fromQuantity == null || fromQuantity.isEmpty() ? null : fromQuantity);
        XmlHelper.writeDecimal(el, "price", price);
        XmlHelper.writeDecimal(el, "reduction", reduction);
        XmlHelper.writeDecimal(el, "reduction_tax", reductionTax);
        XmlHelper.writeString(el, "reduction_type", reductionType);
        XmlHelper.writeString(el, "from", from);
        XmlHelper.writeString(el, "to", to);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idShop = XmlHelper.readInt(el, "id_shop");
        this.idCountry = XmlHelper.readInt(el, "id_country");
        this.idCurrency = XmlHelper.readInt(el, "id_currency");
        this.idGroup = XmlHelper.readInt(el, "id_group");
        this.name = XmlHelper.readString(el, "name");
        this.fromQuantity = XmlHelper.readString(el, "from_quantity");
        this.price = XmlHelper.readDecimal(el, "price");
        this.reduction = XmlHelper.readDecimal(el, "reduction");
        this.reductionTax = XmlHelper.readDecimal(el, "reduction_tax");
        this.reductionType = XmlHelper.readString(el, "reduction_type");
        this.from = XmlHelper.readString(el, "from");
        this.to = XmlHelper.readString(el, "to");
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
        if (idShop == null) throw new IllegalStateException("'id_shop' is required");
        if (idCountry == null) throw new IllegalStateException("'id_country' is required");
        if (idCurrency == null) throw new IllegalStateException("'id_currency' is required");
        if (idGroup == null) throw new IllegalStateException("'id_group' is required");
        if (name == null) throw new IllegalStateException("'name' is required");
        if (fromQuantity == null) throw new IllegalStateException("'from_quantity' is required");
        if (price == null) throw new IllegalStateException("'price' is required");
        if (reduction == null) throw new IllegalStateException("'reduction' is required");
        if (reductionTax == null) throw new IllegalStateException("'reduction_tax' is required");
        if (reductionType == null) throw new IllegalStateException("'reduction_type' is required");
    }

    public Integer getIdShop() { return idShop; }

    public void setIdShop(Integer idShop) { this.idShop = idShop; }

    public Integer getIdCountry() { return idCountry; }

    public void setIdCountry(Integer idCountry) { this.idCountry = idCountry; }

    public Integer getIdCurrency() { return idCurrency; }

    public void setIdCurrency(Integer idCurrency) { this.idCurrency = idCurrency; }

    public Integer getIdGroup() { return idGroup; }

    public void setIdGroup(Integer idGroup) { this.idGroup = idGroup; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getFromQuantity() { return fromQuantity; }

    public void setFromQuantity(String fromQuantity) { this.fromQuantity = fromQuantity; }

    public java.math.BigDecimal getPrice() { return price; }

    public void setPrice(java.math.BigDecimal price) { this.price = price; }

    public java.math.BigDecimal getReduction() { return reduction; }

    public void setReduction(java.math.BigDecimal reduction) { this.reduction = reduction; }

    public java.math.BigDecimal getReductionTax() { return reductionTax; }

    public void setReductionTax(java.math.BigDecimal reductionTax) { this.reductionTax = reductionTax; }

    public String getReductionType() { return reductionType; }

    public void setReductionType(String reductionType) { this.reductionType = reductionType; }

    public String getFrom() { return from; }

    public void setFrom(String from) { this.from = from; }

    public String getTo() { return to; }

    public void setTo(String to) { this.to = to; }

}
