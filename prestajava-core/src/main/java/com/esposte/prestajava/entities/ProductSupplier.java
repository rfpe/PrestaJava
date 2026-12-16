package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'product_suppliers' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class ProductSupplier implements PSEntity {

    private Integer id;
    private Integer idProduct;
    private Integer idProductAttribute;
    private Integer idSupplier;
    private Integer idCurrency;
    private String productSupplierReference;
    private String productSupplierPriceTe;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_product",
            "id_product_attribute",
            "id_supplier",
            "id_currency",
            "product_supplier_reference",
            "product_supplier_price_te");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "product_suppliers"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("product_supplier");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_product", idProduct);
        XmlHelper.writeInt(el, "id_product_attribute", idProductAttribute);
        XmlHelper.writeInt(el, "id_supplier", idSupplier);
        XmlHelper.writeInt(el, "id_currency", idCurrency);
        XmlHelper.writeString(el, "product_supplier_reference", productSupplierReference);
        XmlHelper.writeString(el, "product_supplier_price_te", productSupplierPriceTe == null || productSupplierPriceTe.isEmpty() ? null : productSupplierPriceTe);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idProduct = XmlHelper.readInt(el, "id_product");
        this.idProductAttribute = XmlHelper.readInt(el, "id_product_attribute");
        this.idSupplier = XmlHelper.readInt(el, "id_supplier");
        this.idCurrency = XmlHelper.readInt(el, "id_currency");
        this.productSupplierReference = XmlHelper.readString(el, "product_supplier_reference");
        this.productSupplierPriceTe = XmlHelper.readString(el, "product_supplier_price_te");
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
        if (idProductAttribute == null) throw new IllegalStateException("'id_product_attribute' is required");
        if (idSupplier == null) throw new IllegalStateException("'id_supplier' is required");
    }

    public Integer getIdProduct() { return idProduct; }

    public void setIdProduct(Integer idProduct) { this.idProduct = idProduct; }

    public Integer getIdProductAttribute() { return idProductAttribute; }

    public void setIdProductAttribute(Integer idProductAttribute) { this.idProductAttribute = idProductAttribute; }

    public Integer getIdSupplier() { return idSupplier; }

    public void setIdSupplier(Integer idSupplier) { this.idSupplier = idSupplier; }

    public Integer getIdCurrency() { return idCurrency; }

    public void setIdCurrency(Integer idCurrency) { this.idCurrency = idCurrency; }

    public String getProductSupplierReference() { return productSupplierReference; }

    public void setProductSupplierReference(String productSupplierReference) { this.productSupplierReference = productSupplierReference; }

    public String getProductSupplierPriceTe() { return productSupplierPriceTe; }

    public void setProductSupplierPriceTe(String productSupplierPriceTe) { this.productSupplierPriceTe = productSupplierPriceTe; }

}
