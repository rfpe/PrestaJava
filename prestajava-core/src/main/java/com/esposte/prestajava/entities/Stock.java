package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'stocks' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class Stock implements PSEntity {

    private Integer id;
    private Integer idWarehouse;
    private Integer idProduct;
    private Integer idProductAttribute;
    private String realQuantity;
    private String reference;
    private String ean13;
    private String isbn;
    private String upc;
    private String mpn;
    private String physicalQuantity;
    private String usableQuantity;
    private String priceTe;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_warehouse",
            "id_product",
            "id_product_attribute",
            "real_quantity",
            "reference",
            "ean13",
            "isbn",
            "upc",
            "mpn",
            "physical_quantity",
            "usable_quantity",
            "price_te");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "stocks"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("stock");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_warehouse", idWarehouse);
        XmlHelper.writeInt(el, "id_product", idProduct);
        XmlHelper.writeInt(el, "id_product_attribute", idProductAttribute);
        XmlHelper.writeString(el, "reference", reference);
        XmlHelper.writeString(el, "ean13", ean13);
        XmlHelper.writeString(el, "isbn", isbn);
        XmlHelper.writeString(el, "upc", upc);
        XmlHelper.writeString(el, "mpn", mpn);
        XmlHelper.writeString(el, "physical_quantity", physicalQuantity == null || physicalQuantity.isEmpty() ? null : physicalQuantity);
        XmlHelper.writeString(el, "usable_quantity", usableQuantity == null || usableQuantity.isEmpty() ? null : usableQuantity);
        XmlHelper.writeString(el, "price_te", priceTe == null || priceTe.isEmpty() ? null : priceTe);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idWarehouse = XmlHelper.readInt(el, "id_warehouse");
        this.idProduct = XmlHelper.readInt(el, "id_product");
        this.idProductAttribute = XmlHelper.readInt(el, "id_product_attribute");
        this.realQuantity = XmlHelper.readString(el, "real_quantity");
        this.reference = XmlHelper.readString(el, "reference");
        this.ean13 = XmlHelper.readString(el, "ean13");
        this.isbn = XmlHelper.readString(el, "isbn");
        this.upc = XmlHelper.readString(el, "upc");
        this.mpn = XmlHelper.readString(el, "mpn");
        this.physicalQuantity = XmlHelper.readString(el, "physical_quantity");
        this.usableQuantity = XmlHelper.readString(el, "usable_quantity");
        this.priceTe = XmlHelper.readString(el, "price_te");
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
        if (idWarehouse == null) throw new IllegalStateException("'id_warehouse' is required");
        if (idProduct == null) throw new IllegalStateException("'id_product' is required");
        if (idProductAttribute == null) throw new IllegalStateException("'id_product_attribute' is required");
        if (physicalQuantity == null) throw new IllegalStateException("'physical_quantity' is required");
        if (usableQuantity == null) throw new IllegalStateException("'usable_quantity' is required");
        if (priceTe == null) throw new IllegalStateException("'price_te' is required");
    }

    public Integer getIdWarehouse() { return idWarehouse; }

    public void setIdWarehouse(Integer idWarehouse) { this.idWarehouse = idWarehouse; }

    public Integer getIdProduct() { return idProduct; }

    public void setIdProduct(Integer idProduct) { this.idProduct = idProduct; }

    public Integer getIdProductAttribute() { return idProductAttribute; }

    public void setIdProductAttribute(Integer idProductAttribute) { this.idProductAttribute = idProductAttribute; }

    public String getRealQuantity() { return realQuantity; }

    public void setRealQuantity(String realQuantity) { this.realQuantity = realQuantity; }

    public String getReference() { return reference; }

    public void setReference(String reference) { this.reference = reference; }

    public String getEan13() { return ean13; }

    public void setEan13(String ean13) { this.ean13 = ean13; }

    public String getIsbn() { return isbn; }

    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getUpc() { return upc; }

    public void setUpc(String upc) { this.upc = upc; }

    public String getMpn() { return mpn; }

    public void setMpn(String mpn) { this.mpn = mpn; }

    public String getPhysicalQuantity() { return physicalQuantity; }

    public void setPhysicalQuantity(String physicalQuantity) { this.physicalQuantity = physicalQuantity; }

    public String getUsableQuantity() { return usableQuantity; }

    public void setUsableQuantity(String usableQuantity) { this.usableQuantity = usableQuantity; }

    public String getPriceTe() { return priceTe; }

    public void setPriceTe(String priceTe) { this.priceTe = priceTe; }

}
