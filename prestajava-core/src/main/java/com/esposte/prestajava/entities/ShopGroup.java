package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'shop_groups' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class ShopGroup implements PSEntity {

    private Integer id;
    private String name;
    private String color;
    private String shareCustomer;
    private String shareOrder;
    private String shareStock;
    private Boolean active;
    private Boolean deleted;

    @Override
    public String resourceName() { return "shop_groups"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("shop_group");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeString(el, "name", name);
        XmlHelper.writeString(el, "color", color);
        XmlHelper.writeString(el, "share_customer", shareCustomer);
        XmlHelper.writeString(el, "share_order", shareOrder);
        XmlHelper.writeString(el, "share_stock", shareStock);
        XmlHelper.writeBoolean(el, "active", active);
        XmlHelper.writeBoolean(el, "deleted", deleted);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.name = XmlHelper.readString(el, "name");
        this.color = XmlHelper.readString(el, "color");
        this.shareCustomer = XmlHelper.readString(el, "share_customer");
        this.shareOrder = XmlHelper.readString(el, "share_order");
        this.shareStock = XmlHelper.readString(el, "share_stock");
        this.active = XmlHelper.readBoolean(el, "active");
        this.deleted = XmlHelper.readBoolean(el, "deleted");
    }

    /**
     * Validates required fields and max-size constraints before sending to the API.
     * @throws IllegalStateException if validation fails
     */
    public void validate() {
        if (name == null) throw new IllegalStateException("'name' is required");
        if (name != null && name.length() > 64) throw new IllegalStateException("'name' exceeds max length of 64");
    }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getColor() { return color; }

    public void setColor(String color) { this.color = color; }

    public String getShareCustomer() { return shareCustomer; }

    public void setShareCustomer(String shareCustomer) { this.shareCustomer = shareCustomer; }

    public String getShareOrder() { return shareOrder; }

    public void setShareOrder(String shareOrder) { this.shareOrder = shareOrder; }

    public String getShareStock() { return shareStock; }

    public void setShareStock(String shareStock) { this.shareStock = shareStock; }

    public Boolean getActive() { return active; }

    public void setActive(Boolean active) { this.active = active; }

    public Boolean getDeleted() { return deleted; }

    public void setDeleted(Boolean deleted) { this.deleted = deleted; }

}
