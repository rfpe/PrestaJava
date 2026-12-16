package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'specific_prices' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class SpecificPrice implements PSEntity {

    private Integer id;
    private Integer idShopGroup;
    private Integer idShop;
    private Integer idCart;
    private Integer idProduct;
    private Integer idProductAttribute;
    private Integer idCurrency;
    private Integer idCountry;
    private Integer idGroup;
    private Integer idCustomer;
    private Integer idSpecificPriceRule;
    private java.math.BigDecimal price;
    private String fromQuantity;
    private java.math.BigDecimal reduction;
    private java.math.BigDecimal reductionTax;
    private String reductionType;
    private String from;
    private String to;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_shop_group",
            "id_shop",
            "id_cart",
            "id_product",
            "id_product_attribute",
            "id_currency",
            "id_country",
            "id_group",
            "id_customer",
            "id_specific_price_rule",
            "price",
            "from_quantity",
            "reduction",
            "reduction_tax",
            "reduction_type",
            "from",
            "to");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "specific_prices"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("specific_price");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_shop_group", idShopGroup);
        XmlHelper.writeInt(el, "id_shop", idShop);
        XmlHelper.writeInt(el, "id_cart", idCart);
        XmlHelper.writeInt(el, "id_product", idProduct);
        XmlHelper.writeInt(el, "id_product_attribute", idProductAttribute);
        XmlHelper.writeInt(el, "id_currency", idCurrency);
        XmlHelper.writeInt(el, "id_country", idCountry);
        XmlHelper.writeInt(el, "id_group", idGroup);
        XmlHelper.writeInt(el, "id_customer", idCustomer);
        XmlHelper.writeInt(el, "id_specific_price_rule", idSpecificPriceRule);
        XmlHelper.writeDecimal(el, "price", price);
        XmlHelper.writeString(el, "from_quantity", fromQuantity == null || fromQuantity.isEmpty() ? null : fromQuantity);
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
        this.idShopGroup = XmlHelper.readInt(el, "id_shop_group");
        this.idShop = XmlHelper.readInt(el, "id_shop");
        this.idCart = XmlHelper.readInt(el, "id_cart");
        this.idProduct = XmlHelper.readInt(el, "id_product");
        this.idProductAttribute = XmlHelper.readInt(el, "id_product_attribute");
        this.idCurrency = XmlHelper.readInt(el, "id_currency");
        this.idCountry = XmlHelper.readInt(el, "id_country");
        this.idGroup = XmlHelper.readInt(el, "id_group");
        this.idCustomer = XmlHelper.readInt(el, "id_customer");
        this.idSpecificPriceRule = XmlHelper.readInt(el, "id_specific_price_rule");
        this.price = XmlHelper.readDecimal(el, "price");
        this.fromQuantity = XmlHelper.readString(el, "from_quantity");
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
        if (idCart == null) throw new IllegalStateException("'id_cart' is required");
        if (idProduct == null) throw new IllegalStateException("'id_product' is required");
        if (idCurrency == null) throw new IllegalStateException("'id_currency' is required");
        if (idCountry == null) throw new IllegalStateException("'id_country' is required");
        if (idGroup == null) throw new IllegalStateException("'id_group' is required");
        if (idCustomer == null) throw new IllegalStateException("'id_customer' is required");
        if (price == null) throw new IllegalStateException("'price' is required");
        if (fromQuantity == null) throw new IllegalStateException("'from_quantity' is required");
        if (reduction == null) throw new IllegalStateException("'reduction' is required");
        if (reductionTax == null) throw new IllegalStateException("'reduction_tax' is required");
        if (reductionType == null) throw new IllegalStateException("'reduction_type' is required");
        if (from == null) throw new IllegalStateException("'from' is required");
        if (to == null) throw new IllegalStateException("'to' is required");
    }

    public Integer getIdShopGroup() { return idShopGroup; }

    public void setIdShopGroup(Integer idShopGroup) { this.idShopGroup = idShopGroup; }

    public Integer getIdShop() { return idShop; }

    public void setIdShop(Integer idShop) { this.idShop = idShop; }

    public Integer getIdCart() { return idCart; }

    public void setIdCart(Integer idCart) { this.idCart = idCart; }

    public Integer getIdProduct() { return idProduct; }

    public void setIdProduct(Integer idProduct) { this.idProduct = idProduct; }

    public Integer getIdProductAttribute() { return idProductAttribute; }

    public void setIdProductAttribute(Integer idProductAttribute) { this.idProductAttribute = idProductAttribute; }

    public Integer getIdCurrency() { return idCurrency; }

    public void setIdCurrency(Integer idCurrency) { this.idCurrency = idCurrency; }

    public Integer getIdCountry() { return idCountry; }

    public void setIdCountry(Integer idCountry) { this.idCountry = idCountry; }

    public Integer getIdGroup() { return idGroup; }

    public void setIdGroup(Integer idGroup) { this.idGroup = idGroup; }

    public Integer getIdCustomer() { return idCustomer; }

    public void setIdCustomer(Integer idCustomer) { this.idCustomer = idCustomer; }

    public Integer getIdSpecificPriceRule() { return idSpecificPriceRule; }

    public void setIdSpecificPriceRule(Integer idSpecificPriceRule) { this.idSpecificPriceRule = idSpecificPriceRule; }

    public java.math.BigDecimal getPrice() { return price; }

    public void setPrice(java.math.BigDecimal price) { this.price = price; }

    public String getFromQuantity() { return fromQuantity; }

    public void setFromQuantity(String fromQuantity) { this.fromQuantity = fromQuantity; }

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
