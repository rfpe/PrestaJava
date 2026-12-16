package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'warehouse_product_locations' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class WarehouseProductLocation implements PSEntity {

    private Integer id;
    private Integer idProduct;
    private Integer idProductAttribute;
    private Integer idWarehouse;
    private String location;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_product",
            "id_product_attribute",
            "id_warehouse",
            "location");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "warehouse_product_locations"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("warehouse_product_location");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_product", idProduct);
        XmlHelper.writeInt(el, "id_product_attribute", idProductAttribute);
        XmlHelper.writeInt(el, "id_warehouse", idWarehouse);
        XmlHelper.writeString(el, "location", location);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idProduct = XmlHelper.readInt(el, "id_product");
        this.idProductAttribute = XmlHelper.readInt(el, "id_product_attribute");
        this.idWarehouse = XmlHelper.readInt(el, "id_warehouse");
        this.location = XmlHelper.readString(el, "location");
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
        if (idWarehouse == null) throw new IllegalStateException("'id_warehouse' is required");
    }

    public Integer getIdProduct() { return idProduct; }

    public void setIdProduct(Integer idProduct) { this.idProduct = idProduct; }

    public Integer getIdProductAttribute() { return idProductAttribute; }

    public void setIdProductAttribute(Integer idProductAttribute) { this.idProductAttribute = idProductAttribute; }

    public Integer getIdWarehouse() { return idWarehouse; }

    public void setIdWarehouse(Integer idWarehouse) { this.idWarehouse = idWarehouse; }

    public String getLocation() { return location; }

    public void setLocation(String location) { this.location = location; }

}
