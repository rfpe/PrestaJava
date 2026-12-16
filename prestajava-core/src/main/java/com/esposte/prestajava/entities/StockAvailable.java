package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'stock_availables' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class StockAvailable implements PSEntity {

    private Integer id;
    private Integer idProduct;
    private Integer idProductAttribute;
    private Integer idShop;
    private Integer idShopGroup;
    private String quantity;
    private String dependsOnStock;
    private String outOfStock;
    private String location;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_product",
            "id_product_attribute",
            "id_shop",
            "id_shop_group",
            "quantity",
            "depends_on_stock",
            "out_of_stock",
            "location");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "stock_availables"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("stock_available");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_product", idProduct);
        XmlHelper.writeInt(el, "id_product_attribute", idProductAttribute);
        XmlHelper.writeInt(el, "id_shop", idShop);
        XmlHelper.writeInt(el, "id_shop_group", idShopGroup);
        XmlHelper.writeString(el, "quantity", quantity == null || quantity.isEmpty() ? null : quantity);
        XmlHelper.writeString(el, "depends_on_stock", dependsOnStock == null || dependsOnStock.isEmpty() ? null : dependsOnStock);
        XmlHelper.writeString(el, "out_of_stock", outOfStock == null || outOfStock.isEmpty() ? null : outOfStock);
        XmlHelper.writeString(el, "location", location);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idProduct = XmlHelper.readInt(el, "id_product");
        this.idProductAttribute = XmlHelper.readInt(el, "id_product_attribute");
        this.idShop = XmlHelper.readInt(el, "id_shop");
        this.idShopGroup = XmlHelper.readInt(el, "id_shop_group");
        this.quantity = XmlHelper.readString(el, "quantity");
        this.dependsOnStock = XmlHelper.readString(el, "depends_on_stock");
        this.outOfStock = XmlHelper.readString(el, "out_of_stock");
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
        if (quantity == null) throw new IllegalStateException("'quantity' is required");
        if (dependsOnStock == null) throw new IllegalStateException("'depends_on_stock' is required");
        if (outOfStock == null) throw new IllegalStateException("'out_of_stock' is required");
    }

    public Integer getIdProduct() { return idProduct; }

    public void setIdProduct(Integer idProduct) { this.idProduct = idProduct; }

    public Integer getIdProductAttribute() { return idProductAttribute; }

    public void setIdProductAttribute(Integer idProductAttribute) { this.idProductAttribute = idProductAttribute; }

    public Integer getIdShop() { return idShop; }

    public void setIdShop(Integer idShop) { this.idShop = idShop; }

    public Integer getIdShopGroup() { return idShopGroup; }

    public void setIdShopGroup(Integer idShopGroup) { this.idShopGroup = idShopGroup; }

    public String getQuantity() { return quantity; }

    public void setQuantity(String quantity) { this.quantity = quantity; }

    public String getDependsOnStock() { return dependsOnStock; }

    public void setDependsOnStock(String dependsOnStock) { this.dependsOnStock = dependsOnStock; }

    public String getOutOfStock() { return outOfStock; }

    public void setOutOfStock(String outOfStock) { this.outOfStock = outOfStock; }

    public String getLocation() { return location; }

    public void setLocation(String location) { this.location = location; }

}
