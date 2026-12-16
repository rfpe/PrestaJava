package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'customizations' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class Customization implements PSEntity {

    private Integer id;
    private Integer idAddressDelivery;
    private Integer idCart;
    private Integer idProduct;
    private Integer idProductAttribute;
    private String quantity;
    private String quantityRefunded;
    private String quantityReturned;
    private String inCart;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_address_delivery",
            "id_cart",
            "id_product",
            "id_product_attribute",
            "quantity",
            "quantity_refunded",
            "quantity_returned",
            "in_cart");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "customizations"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("customization");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_address_delivery", idAddressDelivery);
        XmlHelper.writeInt(el, "id_cart", idCart);
        XmlHelper.writeInt(el, "id_product", idProduct);
        XmlHelper.writeInt(el, "id_product_attribute", idProductAttribute);
        XmlHelper.writeString(el, "quantity", quantity == null || quantity.isEmpty() ? null : quantity);
        XmlHelper.writeString(el, "quantity_refunded", quantityRefunded == null || quantityRefunded.isEmpty() ? null : quantityRefunded);
        XmlHelper.writeString(el, "quantity_returned", quantityReturned == null || quantityReturned.isEmpty() ? null : quantityReturned);
        XmlHelper.writeString(el, "in_cart", inCart == null || inCart.isEmpty() ? null : inCart);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idAddressDelivery = XmlHelper.readInt(el, "id_address_delivery");
        this.idCart = XmlHelper.readInt(el, "id_cart");
        this.idProduct = XmlHelper.readInt(el, "id_product");
        this.idProductAttribute = XmlHelper.readInt(el, "id_product_attribute");
        this.quantity = XmlHelper.readString(el, "quantity");
        this.quantityRefunded = XmlHelper.readString(el, "quantity_refunded");
        this.quantityReturned = XmlHelper.readString(el, "quantity_returned");
        this.inCart = XmlHelper.readString(el, "in_cart");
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
        if (idCart == null) throw new IllegalStateException("'id_cart' is required");
        if (idProduct == null) throw new IllegalStateException("'id_product' is required");
        if (idProductAttribute == null) throw new IllegalStateException("'id_product_attribute' is required");
        if (quantity == null) throw new IllegalStateException("'quantity' is required");
        if (quantityRefunded == null) throw new IllegalStateException("'quantity_refunded' is required");
        if (quantityReturned == null) throw new IllegalStateException("'quantity_returned' is required");
        if (inCart == null) throw new IllegalStateException("'in_cart' is required");
    }

    public Integer getIdAddressDelivery() { return idAddressDelivery; }

    public void setIdAddressDelivery(Integer idAddressDelivery) { this.idAddressDelivery = idAddressDelivery; }

    public Integer getIdCart() { return idCart; }

    public void setIdCart(Integer idCart) { this.idCart = idCart; }

    public Integer getIdProduct() { return idProduct; }

    public void setIdProduct(Integer idProduct) { this.idProduct = idProduct; }

    public Integer getIdProductAttribute() { return idProductAttribute; }

    public void setIdProductAttribute(Integer idProductAttribute) { this.idProductAttribute = idProductAttribute; }

    public String getQuantity() { return quantity; }

    public void setQuantity(String quantity) { this.quantity = quantity; }

    public String getQuantityRefunded() { return quantityRefunded; }

    public void setQuantityRefunded(String quantityRefunded) { this.quantityRefunded = quantityRefunded; }

    public String getQuantityReturned() { return quantityReturned; }

    public void setQuantityReturned(String quantityReturned) { this.quantityReturned = quantityReturned; }

    public String getInCart() { return inCart; }

    public void setInCart(String inCart) { this.inCart = inCart; }

}
