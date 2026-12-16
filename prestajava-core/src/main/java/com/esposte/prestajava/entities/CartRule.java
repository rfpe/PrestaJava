package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.MultiLangField;
import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'cart_rules' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class CartRule implements PSEntity {

    private Integer id;
    private Integer idCustomer;
    private String dateFrom;
    private String dateTo;
    private String description;
    private String quantity;
    private String quantityPerUser;
    private String priority;
    private String partialUse;
    private String code;
    private String minimumAmount;
    private String minimumAmountTax;
    private String minimumAmountCurrency;
    private String minimumAmountShipping;
    private String countryRestriction;
    private String carrierRestriction;
    private String groupRestriction;
    private String cartRuleRestriction;
    private String productRestriction;
    private String shopRestriction;
    private String freeShipping;
    private String reductionPercent;
    private String reductionAmount;
    private java.math.BigDecimal reductionTax;
    private String reductionCurrency;
    private String reductionProduct;
    private String reductionExcludeSpecial;
    private String giftProduct;
    private String giftProductAttribute;
    private String highlight;
    private Boolean active;
    private java.time.LocalDateTime dateAdd;
    private java.time.LocalDateTime dateUpd;
    private MultiLangField name;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_customer",
            "date_from",
            "date_to",
            "description",
            "quantity",
            "quantity_per_user",
            "priority",
            "partial_use",
            "code",
            "minimum_amount",
            "minimum_amount_tax",
            "minimum_amount_currency",
            "minimum_amount_shipping",
            "country_restriction",
            "carrier_restriction",
            "group_restriction",
            "cart_rule_restriction",
            "product_restriction",
            "shop_restriction",
            "free_shipping",
            "reduction_percent",
            "reduction_amount",
            "reduction_tax",
            "reduction_currency",
            "reduction_product",
            "reduction_exclude_special",
            "gift_product",
            "gift_product_attribute",
            "highlight",
            "active",
            "date_add",
            "date_upd",
            "name");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "cart_rules"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("cart_rule");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_customer", idCustomer);
        XmlHelper.writeString(el, "date_from", dateFrom);
        XmlHelper.writeString(el, "date_to", dateTo);
        XmlHelper.writeString(el, "description", description);
        XmlHelper.writeString(el, "quantity", quantity == null || quantity.isEmpty() ? null : quantity);
        XmlHelper.writeString(el, "quantity_per_user", quantityPerUser == null || quantityPerUser.isEmpty() ? null : quantityPerUser);
        XmlHelper.writeString(el, "priority", priority == null || priority.isEmpty() ? null : priority);
        XmlHelper.writeString(el, "partial_use", partialUse == null || partialUse.isEmpty() ? null : partialUse);
        XmlHelper.writeString(el, "code", code);
        XmlHelper.writeString(el, "minimum_amount", minimumAmount == null || minimumAmount.isEmpty() ? null : minimumAmount);
        XmlHelper.writeString(el, "minimum_amount_tax", minimumAmountTax == null || minimumAmountTax.isEmpty() ? null : minimumAmountTax);
        XmlHelper.writeString(el, "minimum_amount_currency", minimumAmountCurrency == null || minimumAmountCurrency.isEmpty() ? null : minimumAmountCurrency);
        XmlHelper.writeString(el, "minimum_amount_shipping", minimumAmountShipping == null || minimumAmountShipping.isEmpty() ? null : minimumAmountShipping);
        XmlHelper.writeString(el, "country_restriction", countryRestriction == null || countryRestriction.isEmpty() ? null : countryRestriction);
        XmlHelper.writeString(el, "carrier_restriction", carrierRestriction == null || carrierRestriction.isEmpty() ? null : carrierRestriction);
        XmlHelper.writeString(el, "group_restriction", groupRestriction == null || groupRestriction.isEmpty() ? null : groupRestriction);
        XmlHelper.writeString(el, "cart_rule_restriction", cartRuleRestriction == null || cartRuleRestriction.isEmpty() ? null : cartRuleRestriction);
        XmlHelper.writeString(el, "product_restriction", productRestriction == null || productRestriction.isEmpty() ? null : productRestriction);
        XmlHelper.writeString(el, "shop_restriction", shopRestriction == null || shopRestriction.isEmpty() ? null : shopRestriction);
        XmlHelper.writeString(el, "free_shipping", freeShipping == null || freeShipping.isEmpty() ? null : freeShipping);
        XmlHelper.writeString(el, "reduction_percent", reductionPercent);
        XmlHelper.writeString(el, "reduction_amount", reductionAmount == null || reductionAmount.isEmpty() ? null : reductionAmount);
        XmlHelper.writeDecimal(el, "reduction_tax", reductionTax);
        XmlHelper.writeString(el, "reduction_currency", reductionCurrency == null || reductionCurrency.isEmpty() ? null : reductionCurrency);
        XmlHelper.writeString(el, "reduction_product", reductionProduct == null || reductionProduct.isEmpty() ? null : reductionProduct);
        XmlHelper.writeString(el, "reduction_exclude_special", reductionExcludeSpecial == null || reductionExcludeSpecial.isEmpty() ? null : reductionExcludeSpecial);
        XmlHelper.writeString(el, "gift_product", giftProduct == null || giftProduct.isEmpty() ? null : giftProduct);
        XmlHelper.writeString(el, "gift_product_attribute", giftProductAttribute == null || giftProductAttribute.isEmpty() ? null : giftProductAttribute);
        XmlHelper.writeString(el, "highlight", highlight == null || highlight.isEmpty() ? null : highlight);
        XmlHelper.writeBoolean(el, "active", active);
        XmlHelper.writeString(el, "date_add", dateAdd != null ? dateAdd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        XmlHelper.writeString(el, "date_upd", dateUpd != null ? dateUpd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        XmlHelper.writeMultiLang(el, "name", name);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idCustomer = XmlHelper.readInt(el, "id_customer");
        this.dateFrom = XmlHelper.readString(el, "date_from");
        this.dateTo = XmlHelper.readString(el, "date_to");
        this.description = XmlHelper.readString(el, "description");
        this.quantity = XmlHelper.readString(el, "quantity");
        this.quantityPerUser = XmlHelper.readString(el, "quantity_per_user");
        this.priority = XmlHelper.readString(el, "priority");
        this.partialUse = XmlHelper.readString(el, "partial_use");
        this.code = XmlHelper.readString(el, "code");
        this.minimumAmount = XmlHelper.readString(el, "minimum_amount");
        this.minimumAmountTax = XmlHelper.readString(el, "minimum_amount_tax");
        this.minimumAmountCurrency = XmlHelper.readString(el, "minimum_amount_currency");
        this.minimumAmountShipping = XmlHelper.readString(el, "minimum_amount_shipping");
        this.countryRestriction = XmlHelper.readString(el, "country_restriction");
        this.carrierRestriction = XmlHelper.readString(el, "carrier_restriction");
        this.groupRestriction = XmlHelper.readString(el, "group_restriction");
        this.cartRuleRestriction = XmlHelper.readString(el, "cart_rule_restriction");
        this.productRestriction = XmlHelper.readString(el, "product_restriction");
        this.shopRestriction = XmlHelper.readString(el, "shop_restriction");
        this.freeShipping = XmlHelper.readString(el, "free_shipping");
        this.reductionPercent = XmlHelper.readString(el, "reduction_percent");
        this.reductionAmount = XmlHelper.readString(el, "reduction_amount");
        this.reductionTax = XmlHelper.readDecimal(el, "reduction_tax");
        this.reductionCurrency = XmlHelper.readString(el, "reduction_currency");
        this.reductionProduct = XmlHelper.readString(el, "reduction_product");
        this.reductionExcludeSpecial = XmlHelper.readString(el, "reduction_exclude_special");
        this.giftProduct = XmlHelper.readString(el, "gift_product");
        this.giftProductAttribute = XmlHelper.readString(el, "gift_product_attribute");
        this.highlight = XmlHelper.readString(el, "highlight");
        this.active = XmlHelper.readBoolean(el, "active");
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
        if (dateFrom == null) throw new IllegalStateException("'date_from' is required");
        if (dateTo == null) throw new IllegalStateException("'date_to' is required");
        if (name == null) throw new IllegalStateException("'name' is required");
    }

    public Integer getIdCustomer() { return idCustomer; }

    public void setIdCustomer(Integer idCustomer) { this.idCustomer = idCustomer; }

    public String getDateFrom() { return dateFrom; }

    public void setDateFrom(String dateFrom) { this.dateFrom = dateFrom; }

    public String getDateTo() { return dateTo; }

    public void setDateTo(String dateTo) { this.dateTo = dateTo; }

    public String getDescription() { return description; }

    public void setDescription(String description) { this.description = description; }

    public String getQuantity() { return quantity; }

    public void setQuantity(String quantity) { this.quantity = quantity; }

    public String getQuantityPerUser() { return quantityPerUser; }

    public void setQuantityPerUser(String quantityPerUser) { this.quantityPerUser = quantityPerUser; }

    public String getPriority() { return priority; }

    public void setPriority(String priority) { this.priority = priority; }

    public String getPartialUse() { return partialUse; }

    public void setPartialUse(String partialUse) { this.partialUse = partialUse; }

    public String getCode() { return code; }

    public void setCode(String code) { this.code = code; }

    public String getMinimumAmount() { return minimumAmount; }

    public void setMinimumAmount(String minimumAmount) { this.minimumAmount = minimumAmount; }

    public String getMinimumAmountTax() { return minimumAmountTax; }

    public void setMinimumAmountTax(String minimumAmountTax) { this.minimumAmountTax = minimumAmountTax; }

    public String getMinimumAmountCurrency() { return minimumAmountCurrency; }

    public void setMinimumAmountCurrency(String minimumAmountCurrency) { this.minimumAmountCurrency = minimumAmountCurrency; }

    public String getMinimumAmountShipping() { return minimumAmountShipping; }

    public void setMinimumAmountShipping(String minimumAmountShipping) { this.minimumAmountShipping = minimumAmountShipping; }

    public String getCountryRestriction() { return countryRestriction; }

    public void setCountryRestriction(String countryRestriction) { this.countryRestriction = countryRestriction; }

    public String getCarrierRestriction() { return carrierRestriction; }

    public void setCarrierRestriction(String carrierRestriction) { this.carrierRestriction = carrierRestriction; }

    public String getGroupRestriction() { return groupRestriction; }

    public void setGroupRestriction(String groupRestriction) { this.groupRestriction = groupRestriction; }

    public String getCartRuleRestriction() { return cartRuleRestriction; }

    public void setCartRuleRestriction(String cartRuleRestriction) { this.cartRuleRestriction = cartRuleRestriction; }

    public String getProductRestriction() { return productRestriction; }

    public void setProductRestriction(String productRestriction) { this.productRestriction = productRestriction; }

    public String getShopRestriction() { return shopRestriction; }

    public void setShopRestriction(String shopRestriction) { this.shopRestriction = shopRestriction; }

    public String getFreeShipping() { return freeShipping; }

    public void setFreeShipping(String freeShipping) { this.freeShipping = freeShipping; }

    public String getReductionPercent() { return reductionPercent; }

    public void setReductionPercent(String reductionPercent) { this.reductionPercent = reductionPercent; }

    public String getReductionAmount() { return reductionAmount; }

    public void setReductionAmount(String reductionAmount) { this.reductionAmount = reductionAmount; }

    public java.math.BigDecimal getReductionTax() { return reductionTax; }

    public void setReductionTax(java.math.BigDecimal reductionTax) { this.reductionTax = reductionTax; }

    public String getReductionCurrency() { return reductionCurrency; }

    public void setReductionCurrency(String reductionCurrency) { this.reductionCurrency = reductionCurrency; }

    public String getReductionProduct() { return reductionProduct; }

    public void setReductionProduct(String reductionProduct) { this.reductionProduct = reductionProduct; }

    public String getReductionExcludeSpecial() { return reductionExcludeSpecial; }

    public void setReductionExcludeSpecial(String reductionExcludeSpecial) { this.reductionExcludeSpecial = reductionExcludeSpecial; }

    public String getGiftProduct() { return giftProduct; }

    public void setGiftProduct(String giftProduct) { this.giftProduct = giftProduct; }

    public String getGiftProductAttribute() { return giftProductAttribute; }

    public void setGiftProductAttribute(String giftProductAttribute) { this.giftProductAttribute = giftProductAttribute; }

    public String getHighlight() { return highlight; }

    public void setHighlight(String highlight) { this.highlight = highlight; }

    public Boolean getActive() { return active; }

    public void setActive(Boolean active) { this.active = active; }

    public java.time.LocalDateTime getDateAdd() { return dateAdd; }

    public void setDateAdd(java.time.LocalDateTime dateAdd) { this.dateAdd = dateAdd; }

    public java.time.LocalDateTime getDateUpd() { return dateUpd; }

    public void setDateUpd(java.time.LocalDateTime dateUpd) { this.dateUpd = dateUpd; }

    public MultiLangField getName() { return name; }

    public void setName(MultiLangField name) { this.name = name; }

}
