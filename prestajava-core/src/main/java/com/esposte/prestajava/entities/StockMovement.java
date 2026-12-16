package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.MultiLangField;
import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'stock_movements' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class StockMovement implements PSEntity {

    private Integer id;
    private Integer idProduct;
    private Integer idProductAttribute;
    private Integer idWarehouse;
    private Integer idCurrency;
    private String managementType;
    private Integer idEmployee;
    private Integer idStock;
    private Integer idStockMvtReason;
    private Integer idOrder;
    private Integer idSupplyOrder;
    private MultiLangField productName;
    private String ean13;
    private String upc;
    private String reference;
    private String mpn;
    private String physicalQuantity;
    private String sign;
    private String lastWa;
    private String currentWa;
    private String priceTe;
    private java.time.LocalDateTime dateAdd;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_product",
            "id_product_attribute",
            "id_warehouse",
            "id_currency",
            "management_type",
            "id_employee",
            "id_stock",
            "id_stock_mvt_reason",
            "id_order",
            "id_supply_order",
            "product_name",
            "ean13",
            "upc",
            "reference",
            "mpn",
            "physical_quantity",
            "sign",
            "last_wa",
            "current_wa",
            "price_te",
            "date_add");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "stock_movements"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("stock_movement");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_product", idProduct);
        XmlHelper.writeInt(el, "id_product_attribute", idProductAttribute);
        XmlHelper.writeInt(el, "id_warehouse", idWarehouse);
        XmlHelper.writeInt(el, "id_currency", idCurrency);
        XmlHelper.writeString(el, "management_type", managementType);
        XmlHelper.writeInt(el, "id_employee", idEmployee);
        XmlHelper.writeInt(el, "id_stock", idStock);
        XmlHelper.writeInt(el, "id_stock_mvt_reason", idStockMvtReason);
        XmlHelper.writeInt(el, "id_order", idOrder);
        XmlHelper.writeInt(el, "id_supply_order", idSupplyOrder);
        XmlHelper.writeMultiLang(el, "product_name", productName);
        XmlHelper.writeString(el, "ean13", ean13);
        XmlHelper.writeString(el, "upc", upc);
        XmlHelper.writeString(el, "reference", reference);
        XmlHelper.writeString(el, "mpn", mpn);
        XmlHelper.writeString(el, "physical_quantity", physicalQuantity == null || physicalQuantity.isEmpty() ? null : physicalQuantity);
        XmlHelper.writeString(el, "sign", sign == null || sign.isEmpty() ? null : sign);
        XmlHelper.writeString(el, "last_wa", lastWa == null || lastWa.isEmpty() ? null : lastWa);
        XmlHelper.writeString(el, "current_wa", currentWa == null || currentWa.isEmpty() ? null : currentWa);
        XmlHelper.writeString(el, "price_te", priceTe == null || priceTe.isEmpty() ? null : priceTe);
        XmlHelper.writeString(el, "date_add", dateAdd != null ? dateAdd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idProduct = XmlHelper.readInt(el, "id_product");
        this.idProductAttribute = XmlHelper.readInt(el, "id_product_attribute");
        this.idWarehouse = XmlHelper.readInt(el, "id_warehouse");
        this.idCurrency = XmlHelper.readInt(el, "id_currency");
        this.managementType = XmlHelper.readString(el, "management_type");
        this.idEmployee = XmlHelper.readInt(el, "id_employee");
        this.idStock = XmlHelper.readInt(el, "id_stock");
        this.idStockMvtReason = XmlHelper.readInt(el, "id_stock_mvt_reason");
        this.idOrder = XmlHelper.readInt(el, "id_order");
        this.idSupplyOrder = XmlHelper.readInt(el, "id_supply_order");
        this.productName = XmlHelper.readMultiLang(el, "product_name");
        this.ean13 = XmlHelper.readString(el, "ean13");
        this.upc = XmlHelper.readString(el, "upc");
        this.reference = XmlHelper.readString(el, "reference");
        this.mpn = XmlHelper.readString(el, "mpn");
        this.physicalQuantity = XmlHelper.readString(el, "physical_quantity");
        this.sign = XmlHelper.readString(el, "sign");
        this.lastWa = XmlHelper.readString(el, "last_wa");
        this.currentWa = XmlHelper.readString(el, "current_wa");
        this.priceTe = XmlHelper.readString(el, "price_te");
        { String _v = XmlHelper.readString(el, "date_add"); this.dateAdd = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDateTime.parse(_v.replace(" ", "T")) : null; }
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
        if (idEmployee == null) throw new IllegalStateException("'id_employee' is required");
        if (idStock == null) throw new IllegalStateException("'id_stock' is required");
        if (idStockMvtReason == null) throw new IllegalStateException("'id_stock_mvt_reason' is required");
        if (physicalQuantity == null) throw new IllegalStateException("'physical_quantity' is required");
        if (sign == null) throw new IllegalStateException("'sign' is required");
        if (priceTe == null) throw new IllegalStateException("'price_te' is required");
        if (dateAdd == null) throw new IllegalStateException("'date_add' is required");
    }

    public Integer getIdProduct() { return idProduct; }

    public void setIdProduct(Integer idProduct) { this.idProduct = idProduct; }

    public Integer getIdProductAttribute() { return idProductAttribute; }

    public void setIdProductAttribute(Integer idProductAttribute) { this.idProductAttribute = idProductAttribute; }

    public Integer getIdWarehouse() { return idWarehouse; }

    public void setIdWarehouse(Integer idWarehouse) { this.idWarehouse = idWarehouse; }

    public Integer getIdCurrency() { return idCurrency; }

    public void setIdCurrency(Integer idCurrency) { this.idCurrency = idCurrency; }

    public String getManagementType() { return managementType; }

    public void setManagementType(String managementType) { this.managementType = managementType; }

    public Integer getIdEmployee() { return idEmployee; }

    public void setIdEmployee(Integer idEmployee) { this.idEmployee = idEmployee; }

    public Integer getIdStock() { return idStock; }

    public void setIdStock(Integer idStock) { this.idStock = idStock; }

    public Integer getIdStockMvtReason() { return idStockMvtReason; }

    public void setIdStockMvtReason(Integer idStockMvtReason) { this.idStockMvtReason = idStockMvtReason; }

    public Integer getIdOrder() { return idOrder; }

    public void setIdOrder(Integer idOrder) { this.idOrder = idOrder; }

    public Integer getIdSupplyOrder() { return idSupplyOrder; }

    public void setIdSupplyOrder(Integer idSupplyOrder) { this.idSupplyOrder = idSupplyOrder; }

    public MultiLangField getProductName() { return productName; }

    public void setProductName(MultiLangField productName) { this.productName = productName; }

    public String getEan13() { return ean13; }

    public void setEan13(String ean13) { this.ean13 = ean13; }

    public String getUpc() { return upc; }

    public void setUpc(String upc) { this.upc = upc; }

    public String getReference() { return reference; }

    public void setReference(String reference) { this.reference = reference; }

    public String getMpn() { return mpn; }

    public void setMpn(String mpn) { this.mpn = mpn; }

    public String getPhysicalQuantity() { return physicalQuantity; }

    public void setPhysicalQuantity(String physicalQuantity) { this.physicalQuantity = physicalQuantity; }

    public String getSign() { return sign; }

    public void setSign(String sign) { this.sign = sign; }

    public String getLastWa() { return lastWa; }

    public void setLastWa(String lastWa) { this.lastWa = lastWa; }

    public String getCurrentWa() { return currentWa; }

    public void setCurrentWa(String currentWa) { this.currentWa = currentWa; }

    public String getPriceTe() { return priceTe; }

    public void setPriceTe(String priceTe) { this.priceTe = priceTe; }

    public java.time.LocalDateTime getDateAdd() { return dateAdd; }

    public void setDateAdd(java.time.LocalDateTime dateAdd) { this.dateAdd = dateAdd; }

}
