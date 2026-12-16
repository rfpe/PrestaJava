package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'orders' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class Order implements PSEntity {

    private Integer id;
    private Integer idAddressDelivery;
    private Integer idAddressInvoice;
    private Integer idCart;
    private Integer idCurrency;
    private Integer idLang;
    private Integer idCustomer;
    private Integer idCarrier;
    private Integer currentState;
    private String module;
    private String invoiceNumber;
    private java.time.LocalDate invoiceDate;
    private String deliveryNumber;
    private java.time.LocalDate deliveryDate;
    private String valid;
    private java.time.LocalDateTime dateAdd;
    private java.time.LocalDateTime dateUpd;
    private String shippingNumber;
    private String note;
    private Integer idShopGroup;
    private Integer idShop;
    private String secureKey;
    private String payment;
    private Boolean recyclable;
    private Boolean gift;
    private String giftMessage;
    private String mobileTheme;
    private java.math.BigDecimal totalDiscounts;
    private java.math.BigDecimal totalDiscountsTaxIncl;
    private java.math.BigDecimal totalDiscountsTaxExcl;
    private java.math.BigDecimal totalPaid;
    private java.math.BigDecimal totalPaidTaxIncl;
    private java.math.BigDecimal totalPaidTaxExcl;
    private java.math.BigDecimal totalPaidReal;
    private java.math.BigDecimal totalProducts;
    private java.math.BigDecimal totalProductsWt;
    private java.math.BigDecimal totalShipping;
    private java.math.BigDecimal totalShippingTaxIncl;
    private java.math.BigDecimal totalShippingTaxExcl;
    private java.math.BigDecimal carrierTaxRate;
    private java.math.BigDecimal totalWrapping;
    private java.math.BigDecimal totalWrappingTaxIncl;
    private java.math.BigDecimal totalWrappingTaxExcl;
    private String roundMode;
    private String roundType;
    private java.math.BigDecimal conversionRate;
    private String reference;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_address_delivery",
            "id_address_invoice",
            "id_cart",
            "id_currency",
            "id_lang",
            "id_customer",
            "id_carrier",
            "current_state",
            "module",
            "invoice_number",
            "invoice_date",
            "delivery_number",
            "delivery_date",
            "valid",
            "date_add",
            "date_upd",
            "shipping_number",
            "note",
            "id_shop_group",
            "id_shop",
            "secure_key",
            "payment",
            "recyclable",
            "gift",
            "gift_message",
            "mobile_theme",
            "total_discounts",
            "total_discounts_tax_incl",
            "total_discounts_tax_excl",
            "total_paid",
            "total_paid_tax_incl",
            "total_paid_tax_excl",
            "total_paid_real",
            "total_products",
            "total_products_wt",
            "total_shipping",
            "total_shipping_tax_incl",
            "total_shipping_tax_excl",
            "carrier_tax_rate",
            "total_wrapping",
            "total_wrapping_tax_incl",
            "total_wrapping_tax_excl",
            "round_mode",
            "round_type",
            "conversion_rate",
            "reference");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "orders"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("order");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_address_delivery", idAddressDelivery);
        XmlHelper.writeInt(el, "id_address_invoice", idAddressInvoice);
        XmlHelper.writeInt(el, "id_cart", idCart);
        XmlHelper.writeInt(el, "id_currency", idCurrency);
        XmlHelper.writeInt(el, "id_lang", idLang);
        XmlHelper.writeInt(el, "id_customer", idCustomer);
        XmlHelper.writeInt(el, "id_carrier", idCarrier);
        XmlHelper.writeInt(el, "current_state", currentState);
        XmlHelper.writeString(el, "module", module);
        XmlHelper.writeString(el, "invoice_number", invoiceNumber);
        XmlHelper.writeString(el, "invoice_date", invoiceDate != null ? invoiceDate.toString() : null);
        XmlHelper.writeString(el, "delivery_number", deliveryNumber);
        XmlHelper.writeString(el, "delivery_date", deliveryDate != null ? deliveryDate.toString() : null);
        XmlHelper.writeString(el, "valid", valid);
        XmlHelper.writeString(el, "date_add", dateAdd != null ? dateAdd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        XmlHelper.writeString(el, "date_upd", dateUpd != null ? dateUpd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        XmlHelper.writeString(el, "shipping_number", shippingNumber);
        XmlHelper.writeString(el, "note", note);
        XmlHelper.writeInt(el, "id_shop_group", idShopGroup);
        XmlHelper.writeInt(el, "id_shop", idShop);
        XmlHelper.writeString(el, "secure_key", secureKey);
        XmlHelper.writeString(el, "payment", payment);
        XmlHelper.writeBoolean(el, "recyclable", recyclable);
        XmlHelper.writeBoolean(el, "gift", gift);
        XmlHelper.writeString(el, "gift_message", giftMessage);
        XmlHelper.writeString(el, "mobile_theme", mobileTheme == null || mobileTheme.isEmpty() ? null : mobileTheme);
        XmlHelper.writeDecimal(el, "total_discounts", totalDiscounts);
        XmlHelper.writeDecimal(el, "total_discounts_tax_incl", totalDiscountsTaxIncl);
        XmlHelper.writeDecimal(el, "total_discounts_tax_excl", totalDiscountsTaxExcl);
        XmlHelper.writeDecimal(el, "total_paid", totalPaid);
        XmlHelper.writeDecimal(el, "total_paid_tax_incl", totalPaidTaxIncl);
        XmlHelper.writeDecimal(el, "total_paid_tax_excl", totalPaidTaxExcl);
        XmlHelper.writeDecimal(el, "total_paid_real", totalPaidReal);
        XmlHelper.writeDecimal(el, "total_products", totalProducts);
        XmlHelper.writeDecimal(el, "total_products_wt", totalProductsWt);
        XmlHelper.writeDecimal(el, "total_shipping", totalShipping);
        XmlHelper.writeDecimal(el, "total_shipping_tax_incl", totalShippingTaxIncl);
        XmlHelper.writeDecimal(el, "total_shipping_tax_excl", totalShippingTaxExcl);
        XmlHelper.writeDecimal(el, "carrier_tax_rate", carrierTaxRate);
        XmlHelper.writeDecimal(el, "total_wrapping", totalWrapping);
        XmlHelper.writeDecimal(el, "total_wrapping_tax_incl", totalWrappingTaxIncl);
        XmlHelper.writeDecimal(el, "total_wrapping_tax_excl", totalWrappingTaxExcl);
        XmlHelper.writeString(el, "round_mode", roundMode == null || roundMode.isEmpty() ? null : roundMode);
        XmlHelper.writeString(el, "round_type", roundType == null || roundType.isEmpty() ? null : roundType);
        XmlHelper.writeDecimal(el, "conversion_rate", conversionRate);
        XmlHelper.writeString(el, "reference", reference);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idAddressDelivery = XmlHelper.readInt(el, "id_address_delivery");
        this.idAddressInvoice = XmlHelper.readInt(el, "id_address_invoice");
        this.idCart = XmlHelper.readInt(el, "id_cart");
        this.idCurrency = XmlHelper.readInt(el, "id_currency");
        this.idLang = XmlHelper.readInt(el, "id_lang");
        this.idCustomer = XmlHelper.readInt(el, "id_customer");
        this.idCarrier = XmlHelper.readInt(el, "id_carrier");
        this.currentState = XmlHelper.readInt(el, "current_state");
        this.module = XmlHelper.readString(el, "module");
        this.invoiceNumber = XmlHelper.readString(el, "invoice_number");
        { String _v = XmlHelper.readString(el, "invoice_date"); this.invoiceDate = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDate.parse(_v) : null; }
        this.deliveryNumber = XmlHelper.readString(el, "delivery_number");
        { String _v = XmlHelper.readString(el, "delivery_date"); this.deliveryDate = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDate.parse(_v) : null; }
        this.valid = XmlHelper.readString(el, "valid");
        { String _v = XmlHelper.readString(el, "date_add"); this.dateAdd = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDateTime.parse(_v.replace(" ", "T")) : null; }
        { String _v = XmlHelper.readString(el, "date_upd"); this.dateUpd = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDateTime.parse(_v.replace(" ", "T")) : null; }
        this.shippingNumber = XmlHelper.readString(el, "shipping_number");
        this.note = XmlHelper.readString(el, "note");
        this.idShopGroup = XmlHelper.readInt(el, "id_shop_group");
        this.idShop = XmlHelper.readInt(el, "id_shop");
        this.secureKey = XmlHelper.readString(el, "secure_key");
        this.payment = XmlHelper.readString(el, "payment");
        this.recyclable = XmlHelper.readBoolean(el, "recyclable");
        this.gift = XmlHelper.readBoolean(el, "gift");
        this.giftMessage = XmlHelper.readString(el, "gift_message");
        this.mobileTheme = XmlHelper.readString(el, "mobile_theme");
        this.totalDiscounts = XmlHelper.readDecimal(el, "total_discounts");
        this.totalDiscountsTaxIncl = XmlHelper.readDecimal(el, "total_discounts_tax_incl");
        this.totalDiscountsTaxExcl = XmlHelper.readDecimal(el, "total_discounts_tax_excl");
        this.totalPaid = XmlHelper.readDecimal(el, "total_paid");
        this.totalPaidTaxIncl = XmlHelper.readDecimal(el, "total_paid_tax_incl");
        this.totalPaidTaxExcl = XmlHelper.readDecimal(el, "total_paid_tax_excl");
        this.totalPaidReal = XmlHelper.readDecimal(el, "total_paid_real");
        this.totalProducts = XmlHelper.readDecimal(el, "total_products");
        this.totalProductsWt = XmlHelper.readDecimal(el, "total_products_wt");
        this.totalShipping = XmlHelper.readDecimal(el, "total_shipping");
        this.totalShippingTaxIncl = XmlHelper.readDecimal(el, "total_shipping_tax_incl");
        this.totalShippingTaxExcl = XmlHelper.readDecimal(el, "total_shipping_tax_excl");
        this.carrierTaxRate = XmlHelper.readDecimal(el, "carrier_tax_rate");
        this.totalWrapping = XmlHelper.readDecimal(el, "total_wrapping");
        this.totalWrappingTaxIncl = XmlHelper.readDecimal(el, "total_wrapping_tax_incl");
        this.totalWrappingTaxExcl = XmlHelper.readDecimal(el, "total_wrapping_tax_excl");
        this.roundMode = XmlHelper.readString(el, "round_mode");
        this.roundType = XmlHelper.readString(el, "round_type");
        this.conversionRate = XmlHelper.readDecimal(el, "conversion_rate");
        this.reference = XmlHelper.readString(el, "reference");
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
        if (idAddressDelivery == null) throw new IllegalStateException("'id_address_delivery' is required");
        if (idAddressInvoice == null) throw new IllegalStateException("'id_address_invoice' is required");
        if (idCart == null) throw new IllegalStateException("'id_cart' is required");
        if (idCurrency == null) throw new IllegalStateException("'id_currency' is required");
        if (idLang == null) throw new IllegalStateException("'id_lang' is required");
        if (idCustomer == null) throw new IllegalStateException("'id_customer' is required");
        if (idCarrier == null) throw new IllegalStateException("'id_carrier' is required");
        if (module == null) throw new IllegalStateException("'module' is required");
        if (payment == null) throw new IllegalStateException("'payment' is required");
        if (totalPaid == null) throw new IllegalStateException("'total_paid' is required");
        if (totalPaidReal == null) throw new IllegalStateException("'total_paid_real' is required");
        if (totalProducts == null) throw new IllegalStateException("'total_products' is required");
        if (totalProductsWt == null) throw new IllegalStateException("'total_products_wt' is required");
        if (conversionRate == null) throw new IllegalStateException("'conversion_rate' is required");
    }

    public Integer getIdAddressDelivery() { return idAddressDelivery; }

    public void setIdAddressDelivery(Integer idAddressDelivery) { this.idAddressDelivery = idAddressDelivery; }

    public Integer getIdAddressInvoice() { return idAddressInvoice; }

    public void setIdAddressInvoice(Integer idAddressInvoice) { this.idAddressInvoice = idAddressInvoice; }

    public Integer getIdCart() { return idCart; }

    public void setIdCart(Integer idCart) { this.idCart = idCart; }

    public Integer getIdCurrency() { return idCurrency; }

    public void setIdCurrency(Integer idCurrency) { this.idCurrency = idCurrency; }

    public Integer getIdLang() { return idLang; }

    public void setIdLang(Integer idLang) { this.idLang = idLang; }

    public Integer getIdCustomer() { return idCustomer; }

    public void setIdCustomer(Integer idCustomer) { this.idCustomer = idCustomer; }

    public Integer getIdCarrier() { return idCarrier; }

    public void setIdCarrier(Integer idCarrier) { this.idCarrier = idCarrier; }

    public Integer getCurrentState() { return currentState; }

    public void setCurrentState(Integer currentState) { this.currentState = currentState; }

    public String getModule() { return module; }

    public void setModule(String module) { this.module = module; }

    public String getInvoiceNumber() { return invoiceNumber; }

    public void setInvoiceNumber(String invoiceNumber) { this.invoiceNumber = invoiceNumber; }

    public java.time.LocalDate getInvoiceDate() { return invoiceDate; }

    public void setInvoiceDate(java.time.LocalDate invoiceDate) { this.invoiceDate = invoiceDate; }

    public String getDeliveryNumber() { return deliveryNumber; }

    public void setDeliveryNumber(String deliveryNumber) { this.deliveryNumber = deliveryNumber; }

    public java.time.LocalDate getDeliveryDate() { return deliveryDate; }

    public void setDeliveryDate(java.time.LocalDate deliveryDate) { this.deliveryDate = deliveryDate; }

    public String getValid() { return valid; }

    public void setValid(String valid) { this.valid = valid; }

    public java.time.LocalDateTime getDateAdd() { return dateAdd; }

    public void setDateAdd(java.time.LocalDateTime dateAdd) { this.dateAdd = dateAdd; }

    public java.time.LocalDateTime getDateUpd() { return dateUpd; }

    public void setDateUpd(java.time.LocalDateTime dateUpd) { this.dateUpd = dateUpd; }

    public String getShippingNumber() { return shippingNumber; }

    public void setShippingNumber(String shippingNumber) { this.shippingNumber = shippingNumber; }

    public String getNote() { return note; }

    public void setNote(String note) { this.note = note; }

    public Integer getIdShopGroup() { return idShopGroup; }

    public void setIdShopGroup(Integer idShopGroup) { this.idShopGroup = idShopGroup; }

    public Integer getIdShop() { return idShop; }

    public void setIdShop(Integer idShop) { this.idShop = idShop; }

    public String getSecureKey() { return secureKey; }

    public void setSecureKey(String secureKey) { this.secureKey = secureKey; }

    public String getPayment() { return payment; }

    public void setPayment(String payment) { this.payment = payment; }

    public Boolean getRecyclable() { return recyclable; }

    public void setRecyclable(Boolean recyclable) { this.recyclable = recyclable; }

    public Boolean getGift() { return gift; }

    public void setGift(Boolean gift) { this.gift = gift; }

    public String getGiftMessage() { return giftMessage; }

    public void setGiftMessage(String giftMessage) { this.giftMessage = giftMessage; }

    public String getMobileTheme() { return mobileTheme; }

    public void setMobileTheme(String mobileTheme) { this.mobileTheme = mobileTheme; }

    public java.math.BigDecimal getTotalDiscounts() { return totalDiscounts; }

    public void setTotalDiscounts(java.math.BigDecimal totalDiscounts) { this.totalDiscounts = totalDiscounts; }

    public java.math.BigDecimal getTotalDiscountsTaxIncl() { return totalDiscountsTaxIncl; }

    public void setTotalDiscountsTaxIncl(java.math.BigDecimal totalDiscountsTaxIncl) { this.totalDiscountsTaxIncl = totalDiscountsTaxIncl; }

    public java.math.BigDecimal getTotalDiscountsTaxExcl() { return totalDiscountsTaxExcl; }

    public void setTotalDiscountsTaxExcl(java.math.BigDecimal totalDiscountsTaxExcl) { this.totalDiscountsTaxExcl = totalDiscountsTaxExcl; }

    public java.math.BigDecimal getTotalPaid() { return totalPaid; }

    public void setTotalPaid(java.math.BigDecimal totalPaid) { this.totalPaid = totalPaid; }

    public java.math.BigDecimal getTotalPaidTaxIncl() { return totalPaidTaxIncl; }

    public void setTotalPaidTaxIncl(java.math.BigDecimal totalPaidTaxIncl) { this.totalPaidTaxIncl = totalPaidTaxIncl; }

    public java.math.BigDecimal getTotalPaidTaxExcl() { return totalPaidTaxExcl; }

    public void setTotalPaidTaxExcl(java.math.BigDecimal totalPaidTaxExcl) { this.totalPaidTaxExcl = totalPaidTaxExcl; }

    public java.math.BigDecimal getTotalPaidReal() { return totalPaidReal; }

    public void setTotalPaidReal(java.math.BigDecimal totalPaidReal) { this.totalPaidReal = totalPaidReal; }

    public java.math.BigDecimal getTotalProducts() { return totalProducts; }

    public void setTotalProducts(java.math.BigDecimal totalProducts) { this.totalProducts = totalProducts; }

    public java.math.BigDecimal getTotalProductsWt() { return totalProductsWt; }

    public void setTotalProductsWt(java.math.BigDecimal totalProductsWt) { this.totalProductsWt = totalProductsWt; }

    public java.math.BigDecimal getTotalShipping() { return totalShipping; }

    public void setTotalShipping(java.math.BigDecimal totalShipping) { this.totalShipping = totalShipping; }

    public java.math.BigDecimal getTotalShippingTaxIncl() { return totalShippingTaxIncl; }

    public void setTotalShippingTaxIncl(java.math.BigDecimal totalShippingTaxIncl) { this.totalShippingTaxIncl = totalShippingTaxIncl; }

    public java.math.BigDecimal getTotalShippingTaxExcl() { return totalShippingTaxExcl; }

    public void setTotalShippingTaxExcl(java.math.BigDecimal totalShippingTaxExcl) { this.totalShippingTaxExcl = totalShippingTaxExcl; }

    public java.math.BigDecimal getCarrierTaxRate() { return carrierTaxRate; }

    public void setCarrierTaxRate(java.math.BigDecimal carrierTaxRate) { this.carrierTaxRate = carrierTaxRate; }

    public java.math.BigDecimal getTotalWrapping() { return totalWrapping; }

    public void setTotalWrapping(java.math.BigDecimal totalWrapping) { this.totalWrapping = totalWrapping; }

    public java.math.BigDecimal getTotalWrappingTaxIncl() { return totalWrappingTaxIncl; }

    public void setTotalWrappingTaxIncl(java.math.BigDecimal totalWrappingTaxIncl) { this.totalWrappingTaxIncl = totalWrappingTaxIncl; }

    public java.math.BigDecimal getTotalWrappingTaxExcl() { return totalWrappingTaxExcl; }

    public void setTotalWrappingTaxExcl(java.math.BigDecimal totalWrappingTaxExcl) { this.totalWrappingTaxExcl = totalWrappingTaxExcl; }

    public String getRoundMode() { return roundMode; }

    public void setRoundMode(String roundMode) { this.roundMode = roundMode; }

    public String getRoundType() { return roundType; }

    public void setRoundType(String roundType) { this.roundType = roundType; }

    public java.math.BigDecimal getConversionRate() { return conversionRate; }

    public void setConversionRate(java.math.BigDecimal conversionRate) { this.conversionRate = conversionRate; }

    public String getReference() { return reference; }

    public void setReference(String reference) { this.reference = reference; }

}
