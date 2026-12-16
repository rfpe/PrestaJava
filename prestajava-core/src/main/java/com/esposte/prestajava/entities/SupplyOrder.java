package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'supply_orders' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class SupplyOrder implements PSEntity {

    private Integer id;
    private Integer idSupplier;
    private Integer idLang;
    private Integer idWarehouse;
    private Integer idSupplyOrderState;
    private Integer idCurrency;
    private String supplierName;
    private String reference;
    private String dateDeliveryExpected;
    private String totalTe;
    private String totalWithDiscountTe;
    private String totalTi;
    private String totalTax;
    private String discountRate;
    private String discountValueTe;
    private String isTemplate;
    private java.time.LocalDateTime dateAdd;
    private java.time.LocalDateTime dateUpd;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_supplier",
            "id_lang",
            "id_warehouse",
            "id_supply_order_state",
            "id_currency",
            "supplier_name",
            "reference",
            "date_delivery_expected",
            "total_te",
            "total_with_discount_te",
            "total_ti",
            "total_tax",
            "discount_rate",
            "discount_value_te",
            "is_template",
            "date_add",
            "date_upd");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "supply_orders"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("supply_order");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_supplier", idSupplier);
        XmlHelper.writeInt(el, "id_lang", idLang);
        XmlHelper.writeInt(el, "id_warehouse", idWarehouse);
        XmlHelper.writeInt(el, "id_supply_order_state", idSupplyOrderState);
        XmlHelper.writeInt(el, "id_currency", idCurrency);
        XmlHelper.writeString(el, "supplier_name", supplierName);
        XmlHelper.writeString(el, "reference", reference);
        XmlHelper.writeString(el, "date_delivery_expected", dateDeliveryExpected);
        XmlHelper.writeString(el, "total_te", totalTe == null || totalTe.isEmpty() ? null : totalTe);
        XmlHelper.writeString(el, "total_with_discount_te", totalWithDiscountTe == null || totalWithDiscountTe.isEmpty() ? null : totalWithDiscountTe);
        XmlHelper.writeString(el, "total_ti", totalTi == null || totalTi.isEmpty() ? null : totalTi);
        XmlHelper.writeString(el, "total_tax", totalTax == null || totalTax.isEmpty() ? null : totalTax);
        XmlHelper.writeString(el, "discount_rate", discountRate == null || discountRate.isEmpty() ? null : discountRate);
        XmlHelper.writeString(el, "discount_value_te", discountValueTe == null || discountValueTe.isEmpty() ? null : discountValueTe);
        XmlHelper.writeString(el, "is_template", isTemplate == null || isTemplate.isEmpty() ? null : isTemplate);
        XmlHelper.writeString(el, "date_add", dateAdd != null ? dateAdd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        XmlHelper.writeString(el, "date_upd", dateUpd != null ? dateUpd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idSupplier = XmlHelper.readInt(el, "id_supplier");
        this.idLang = XmlHelper.readInt(el, "id_lang");
        this.idWarehouse = XmlHelper.readInt(el, "id_warehouse");
        this.idSupplyOrderState = XmlHelper.readInt(el, "id_supply_order_state");
        this.idCurrency = XmlHelper.readInt(el, "id_currency");
        this.supplierName = XmlHelper.readString(el, "supplier_name");
        this.reference = XmlHelper.readString(el, "reference");
        this.dateDeliveryExpected = XmlHelper.readString(el, "date_delivery_expected");
        this.totalTe = XmlHelper.readString(el, "total_te");
        this.totalWithDiscountTe = XmlHelper.readString(el, "total_with_discount_te");
        this.totalTi = XmlHelper.readString(el, "total_ti");
        this.totalTax = XmlHelper.readString(el, "total_tax");
        this.discountRate = XmlHelper.readString(el, "discount_rate");
        this.discountValueTe = XmlHelper.readString(el, "discount_value_te");
        this.isTemplate = XmlHelper.readString(el, "is_template");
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
        if (idSupplier == null) throw new IllegalStateException("'id_supplier' is required");
        if (idLang == null) throw new IllegalStateException("'id_lang' is required");
        if (idWarehouse == null) throw new IllegalStateException("'id_warehouse' is required");
        if (idSupplyOrderState == null) throw new IllegalStateException("'id_supply_order_state' is required");
        if (idCurrency == null) throw new IllegalStateException("'id_currency' is required");
        if (reference == null) throw new IllegalStateException("'reference' is required");
        if (dateDeliveryExpected == null) throw new IllegalStateException("'date_delivery_expected' is required");
    }

    public Integer getIdSupplier() { return idSupplier; }

    public void setIdSupplier(Integer idSupplier) { this.idSupplier = idSupplier; }

    public Integer getIdLang() { return idLang; }

    public void setIdLang(Integer idLang) { this.idLang = idLang; }

    public Integer getIdWarehouse() { return idWarehouse; }

    public void setIdWarehouse(Integer idWarehouse) { this.idWarehouse = idWarehouse; }

    public Integer getIdSupplyOrderState() { return idSupplyOrderState; }

    public void setIdSupplyOrderState(Integer idSupplyOrderState) { this.idSupplyOrderState = idSupplyOrderState; }

    public Integer getIdCurrency() { return idCurrency; }

    public void setIdCurrency(Integer idCurrency) { this.idCurrency = idCurrency; }

    public String getSupplierName() { return supplierName; }

    public void setSupplierName(String supplierName) { this.supplierName = supplierName; }

    public String getReference() { return reference; }

    public void setReference(String reference) { this.reference = reference; }

    public String getDateDeliveryExpected() { return dateDeliveryExpected; }

    public void setDateDeliveryExpected(String dateDeliveryExpected) { this.dateDeliveryExpected = dateDeliveryExpected; }

    public String getTotalTe() { return totalTe; }

    public void setTotalTe(String totalTe) { this.totalTe = totalTe; }

    public String getTotalWithDiscountTe() { return totalWithDiscountTe; }

    public void setTotalWithDiscountTe(String totalWithDiscountTe) { this.totalWithDiscountTe = totalWithDiscountTe; }

    public String getTotalTi() { return totalTi; }

    public void setTotalTi(String totalTi) { this.totalTi = totalTi; }

    public String getTotalTax() { return totalTax; }

    public void setTotalTax(String totalTax) { this.totalTax = totalTax; }

    public String getDiscountRate() { return discountRate; }

    public void setDiscountRate(String discountRate) { this.discountRate = discountRate; }

    public String getDiscountValueTe() { return discountValueTe; }

    public void setDiscountValueTe(String discountValueTe) { this.discountValueTe = discountValueTe; }

    public String getIsTemplate() { return isTemplate; }

    public void setIsTemplate(String isTemplate) { this.isTemplate = isTemplate; }

    public java.time.LocalDateTime getDateAdd() { return dateAdd; }

    public void setDateAdd(java.time.LocalDateTime dateAdd) { this.dateAdd = dateAdd; }

    public java.time.LocalDateTime getDateUpd() { return dateUpd; }

    public void setDateUpd(java.time.LocalDateTime dateUpd) { this.dateUpd = dateUpd; }

}
