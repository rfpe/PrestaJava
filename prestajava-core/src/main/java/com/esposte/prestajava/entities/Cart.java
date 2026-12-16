package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'carts' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class Cart implements PSEntity {

    private Integer id;
    private Integer idAddressDelivery;
    private Integer idAddressInvoice;
    private Integer idCurrency;
    private Integer idCustomer;
    private Integer idGuest;
    private Integer idLang;
    private Integer idShopGroup;
    private Integer idShop;
    private Integer idCarrier;
    private Boolean recyclable;
    private Boolean gift;
    private String giftMessage;
    private String mobileTheme;
    private String deliveryOption;
    private String secureKey;
    private String allowSeperatedPackage;
    private java.time.LocalDateTime dateAdd;
    private java.time.LocalDateTime dateUpd;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_address_delivery",
            "id_address_invoice",
            "id_currency",
            "id_customer",
            "id_guest",
            "id_lang",
            "id_shop_group",
            "id_shop",
            "id_carrier",
            "recyclable",
            "gift",
            "gift_message",
            "mobile_theme",
            "delivery_option",
            "secure_key",
            "allow_seperated_package",
            "date_add",
            "date_upd");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "carts"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("cart");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_address_delivery", idAddressDelivery);
        XmlHelper.writeInt(el, "id_address_invoice", idAddressInvoice);
        XmlHelper.writeInt(el, "id_currency", idCurrency);
        XmlHelper.writeInt(el, "id_customer", idCustomer);
        XmlHelper.writeInt(el, "id_guest", idGuest);
        XmlHelper.writeInt(el, "id_lang", idLang);
        XmlHelper.writeInt(el, "id_shop_group", idShopGroup);
        XmlHelper.writeInt(el, "id_shop", idShop);
        XmlHelper.writeInt(el, "id_carrier", idCarrier);
        XmlHelper.writeBoolean(el, "recyclable", recyclable);
        XmlHelper.writeBoolean(el, "gift", gift);
        XmlHelper.writeString(el, "gift_message", giftMessage);
        XmlHelper.writeString(el, "mobile_theme", mobileTheme == null || mobileTheme.isEmpty() ? null : mobileTheme);
        XmlHelper.writeString(el, "delivery_option", deliveryOption);
        XmlHelper.writeString(el, "secure_key", secureKey);
        XmlHelper.writeString(el, "allow_seperated_package", allowSeperatedPackage == null || allowSeperatedPackage.isEmpty() ? null : allowSeperatedPackage);
        XmlHelper.writeString(el, "date_add", dateAdd != null ? dateAdd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        XmlHelper.writeString(el, "date_upd", dateUpd != null ? dateUpd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idAddressDelivery = XmlHelper.readInt(el, "id_address_delivery");
        this.idAddressInvoice = XmlHelper.readInt(el, "id_address_invoice");
        this.idCurrency = XmlHelper.readInt(el, "id_currency");
        this.idCustomer = XmlHelper.readInt(el, "id_customer");
        this.idGuest = XmlHelper.readInt(el, "id_guest");
        this.idLang = XmlHelper.readInt(el, "id_lang");
        this.idShopGroup = XmlHelper.readInt(el, "id_shop_group");
        this.idShop = XmlHelper.readInt(el, "id_shop");
        this.idCarrier = XmlHelper.readInt(el, "id_carrier");
        this.recyclable = XmlHelper.readBoolean(el, "recyclable");
        this.gift = XmlHelper.readBoolean(el, "gift");
        this.giftMessage = XmlHelper.readString(el, "gift_message");
        this.mobileTheme = XmlHelper.readString(el, "mobile_theme");
        this.deliveryOption = XmlHelper.readString(el, "delivery_option");
        this.secureKey = XmlHelper.readString(el, "secure_key");
        this.allowSeperatedPackage = XmlHelper.readString(el, "allow_seperated_package");
        { String _v = XmlHelper.readString(el, "date_add"); this.dateAdd = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDateTime.parse(_v.replace(" ", "T")) : null; }
        { String _v = XmlHelper.readString(el, "date_upd"); this.dateUpd = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDateTime.parse(_v.replace(" ", "T")) : null; }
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
        if (idCurrency == null) throw new IllegalStateException("'id_currency' is required");
        if (idLang == null) throw new IllegalStateException("'id_lang' is required");
    }

    public Integer getIdAddressDelivery() { return idAddressDelivery; }

    public void setIdAddressDelivery(Integer idAddressDelivery) { this.idAddressDelivery = idAddressDelivery; }

    public Integer getIdAddressInvoice() { return idAddressInvoice; }

    public void setIdAddressInvoice(Integer idAddressInvoice) { this.idAddressInvoice = idAddressInvoice; }

    public Integer getIdCurrency() { return idCurrency; }

    public void setIdCurrency(Integer idCurrency) { this.idCurrency = idCurrency; }

    public Integer getIdCustomer() { return idCustomer; }

    public void setIdCustomer(Integer idCustomer) { this.idCustomer = idCustomer; }

    public Integer getIdGuest() { return idGuest; }

    public void setIdGuest(Integer idGuest) { this.idGuest = idGuest; }

    public Integer getIdLang() { return idLang; }

    public void setIdLang(Integer idLang) { this.idLang = idLang; }

    public Integer getIdShopGroup() { return idShopGroup; }

    public void setIdShopGroup(Integer idShopGroup) { this.idShopGroup = idShopGroup; }

    public Integer getIdShop() { return idShop; }

    public void setIdShop(Integer idShop) { this.idShop = idShop; }

    public Integer getIdCarrier() { return idCarrier; }

    public void setIdCarrier(Integer idCarrier) { this.idCarrier = idCarrier; }

    public Boolean getRecyclable() { return recyclable; }

    public void setRecyclable(Boolean recyclable) { this.recyclable = recyclable; }

    public Boolean getGift() { return gift; }

    public void setGift(Boolean gift) { this.gift = gift; }

    public String getGiftMessage() { return giftMessage; }

    public void setGiftMessage(String giftMessage) { this.giftMessage = giftMessage; }

    public String getMobileTheme() { return mobileTheme; }

    public void setMobileTheme(String mobileTheme) { this.mobileTheme = mobileTheme; }

    public String getDeliveryOption() { return deliveryOption; }

    public void setDeliveryOption(String deliveryOption) { this.deliveryOption = deliveryOption; }

    public String getSecureKey() { return secureKey; }

    public void setSecureKey(String secureKey) { this.secureKey = secureKey; }

    public String getAllowSeperatedPackage() { return allowSeperatedPackage; }

    public void setAllowSeperatedPackage(String allowSeperatedPackage) { this.allowSeperatedPackage = allowSeperatedPackage; }

    public java.time.LocalDateTime getDateAdd() { return dateAdd; }

    public void setDateAdd(java.time.LocalDateTime dateAdd) { this.dateAdd = dateAdd; }

    public java.time.LocalDateTime getDateUpd() { return dateUpd; }

    public void setDateUpd(java.time.LocalDateTime dateUpd) { this.dateUpd = dateUpd; }

}
