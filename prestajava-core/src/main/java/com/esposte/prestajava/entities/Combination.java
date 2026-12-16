package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.MultiLangField;
import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'combinations' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class Combination implements PSEntity {

    private Integer id;
    private Integer idProduct;
    private String ean13;
    private String isbn;
    private String upc;
    private String mpn;
    private String reference;
    private String supplierReference;
    private java.math.BigDecimal wholesalePrice;
    private java.math.BigDecimal price;
    private String ecotax;
    private java.math.BigDecimal weight;
    private String unitPriceImpact;
    private String minimalQuantity;
    private String lowStockThreshold;
    private Boolean lowStockAlert;
    private String defaultOn;
    private java.time.LocalDate availableDate;
    private MultiLangField availableNow;
    private MultiLangField availableLater;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_product",
            "ean13",
            "isbn",
            "upc",
            "mpn",
            "reference",
            "supplier_reference",
            "wholesale_price",
            "price",
            "ecotax",
            "weight",
            "unit_price_impact",
            "minimal_quantity",
            "low_stock_threshold",
            "low_stock_alert",
            "default_on",
            "available_date",
            "available_now",
            "available_later");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "combinations"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("combination");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_product", idProduct);
        XmlHelper.writeString(el, "ean13", ean13);
        XmlHelper.writeString(el, "isbn", isbn);
        XmlHelper.writeString(el, "upc", upc);
        XmlHelper.writeString(el, "mpn", mpn);
        XmlHelper.writeString(el, "reference", reference);
        XmlHelper.writeString(el, "supplier_reference", supplierReference);
        XmlHelper.writeDecimal(el, "wholesale_price", wholesalePrice);
        XmlHelper.writeDecimal(el, "price", price);
        XmlHelper.writeString(el, "ecotax", ecotax == null || ecotax.isEmpty() ? null : ecotax);
        XmlHelper.writeDecimal(el, "weight", weight);
        XmlHelper.writeString(el, "unit_price_impact", unitPriceImpact == null || unitPriceImpact.isEmpty() ? null : unitPriceImpact);
        XmlHelper.writeString(el, "minimal_quantity", minimalQuantity == null || minimalQuantity.isEmpty() ? null : minimalQuantity);
        XmlHelper.writeString(el, "low_stock_threshold", lowStockThreshold == null || lowStockThreshold.isEmpty() ? null : lowStockThreshold);
        XmlHelper.writeBoolean(el, "low_stock_alert", lowStockAlert);
        XmlHelper.writeString(el, "default_on", defaultOn == null || defaultOn.isEmpty() ? null : defaultOn);
        XmlHelper.writeString(el, "available_date", availableDate != null ? availableDate.toString() : null);
        XmlHelper.writeMultiLang(el, "available_now", availableNow);
        XmlHelper.writeMultiLang(el, "available_later", availableLater);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idProduct = XmlHelper.readInt(el, "id_product");
        this.ean13 = XmlHelper.readString(el, "ean13");
        this.isbn = XmlHelper.readString(el, "isbn");
        this.upc = XmlHelper.readString(el, "upc");
        this.mpn = XmlHelper.readString(el, "mpn");
        this.reference = XmlHelper.readString(el, "reference");
        this.supplierReference = XmlHelper.readString(el, "supplier_reference");
        this.wholesalePrice = XmlHelper.readDecimal(el, "wholesale_price");
        this.price = XmlHelper.readDecimal(el, "price");
        this.ecotax = XmlHelper.readString(el, "ecotax");
        this.weight = XmlHelper.readDecimal(el, "weight");
        this.unitPriceImpact = XmlHelper.readString(el, "unit_price_impact");
        this.minimalQuantity = XmlHelper.readString(el, "minimal_quantity");
        this.lowStockThreshold = XmlHelper.readString(el, "low_stock_threshold");
        this.lowStockAlert = XmlHelper.readBoolean(el, "low_stock_alert");
        this.defaultOn = XmlHelper.readString(el, "default_on");
        { String _v = XmlHelper.readString(el, "available_date"); this.availableDate = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDate.parse(_v) : null; }
        this.availableNow = XmlHelper.readMultiLang(el, "available_now");
        this.availableLater = XmlHelper.readMultiLang(el, "available_later");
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
        if (idProduct == null) throw new IllegalStateException("'id_product' is required");
        if (minimalQuantity == null) throw new IllegalStateException("'minimal_quantity' is required");
    }

    public Integer getIdProduct() { return idProduct; }

    public void setIdProduct(Integer idProduct) { this.idProduct = idProduct; }

    public String getEan13() { return ean13; }

    public void setEan13(String ean13) { this.ean13 = ean13; }

    public String getIsbn() { return isbn; }

    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getUpc() { return upc; }

    public void setUpc(String upc) { this.upc = upc; }

    public String getMpn() { return mpn; }

    public void setMpn(String mpn) { this.mpn = mpn; }

    public String getReference() { return reference; }

    public void setReference(String reference) { this.reference = reference; }

    public String getSupplierReference() { return supplierReference; }

    public void setSupplierReference(String supplierReference) { this.supplierReference = supplierReference; }

    public java.math.BigDecimal getWholesalePrice() { return wholesalePrice; }

    public void setWholesalePrice(java.math.BigDecimal wholesalePrice) { this.wholesalePrice = wholesalePrice; }

    public java.math.BigDecimal getPrice() { return price; }

    public void setPrice(java.math.BigDecimal price) { this.price = price; }

    public String getEcotax() { return ecotax; }

    public void setEcotax(String ecotax) { this.ecotax = ecotax; }

    public java.math.BigDecimal getWeight() { return weight; }

    public void setWeight(java.math.BigDecimal weight) { this.weight = weight; }

    public String getUnitPriceImpact() { return unitPriceImpact; }

    public void setUnitPriceImpact(String unitPriceImpact) { this.unitPriceImpact = unitPriceImpact; }

    public String getMinimalQuantity() { return minimalQuantity; }

    public void setMinimalQuantity(String minimalQuantity) { this.minimalQuantity = minimalQuantity; }

    public String getLowStockThreshold() { return lowStockThreshold; }

    public void setLowStockThreshold(String lowStockThreshold) { this.lowStockThreshold = lowStockThreshold; }

    public Boolean getLowStockAlert() { return lowStockAlert; }

    public void setLowStockAlert(Boolean lowStockAlert) { this.lowStockAlert = lowStockAlert; }

    public String getDefaultOn() { return defaultOn; }

    public void setDefaultOn(String defaultOn) { this.defaultOn = defaultOn; }

    public java.time.LocalDate getAvailableDate() { return availableDate; }

    public void setAvailableDate(java.time.LocalDate availableDate) { this.availableDate = availableDate; }

    public MultiLangField getAvailableNow() { return availableNow; }

    public void setAvailableNow(MultiLangField availableNow) { this.availableNow = availableNow; }

    public MultiLangField getAvailableLater() { return availableLater; }

    public void setAvailableLater(MultiLangField availableLater) { this.availableLater = availableLater; }

}
