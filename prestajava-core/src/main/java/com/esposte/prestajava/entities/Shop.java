package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'shops' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class Shop implements PSEntity {

    private Integer id;
    private Integer idShopGroup;
    private Integer idCategory;
    private Boolean active;
    private Boolean deleted;
    private String name;
    private String color;
    private String themeName;

    @Override
    public String resourceName() { return "shops"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("shop");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_shop_group", idShopGroup);
        XmlHelper.writeInt(el, "id_category", idCategory);
        XmlHelper.writeBoolean(el, "active", active);
        XmlHelper.writeBoolean(el, "deleted", deleted);
        XmlHelper.writeString(el, "name", name);
        XmlHelper.writeString(el, "color", color);
        XmlHelper.writeString(el, "theme_name", themeName);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idShopGroup = XmlHelper.readInt(el, "id_shop_group");
        this.idCategory = XmlHelper.readInt(el, "id_category");
        this.active = XmlHelper.readBoolean(el, "active");
        this.deleted = XmlHelper.readBoolean(el, "deleted");
        this.name = XmlHelper.readString(el, "name");
        this.color = XmlHelper.readString(el, "color");
        this.themeName = XmlHelper.readString(el, "theme_name");
    }

    /**
     * Validates required fields and max-size constraints before sending to the API.
     * @throws IllegalStateException if validation fails
     */
    public void validate() {
        if (idShopGroup == null) throw new IllegalStateException("'id_shop_group' is required");
        if (idCategory == null) throw new IllegalStateException("'id_category' is required");
        if (name == null) throw new IllegalStateException("'name' is required");
        if (name != null && name.length() > 64) throw new IllegalStateException("'name' exceeds max length of 64");
    }

    public Integer getIdShopGroup() { return idShopGroup; }

    public void setIdShopGroup(Integer idShopGroup) { this.idShopGroup = idShopGroup; }

    public Integer getIdCategory() { return idCategory; }

    public void setIdCategory(Integer idCategory) { this.idCategory = idCategory; }

    public Boolean getActive() { return active; }

    public void setActive(Boolean active) { this.active = active; }

    public Boolean getDeleted() { return deleted; }

    public void setDeleted(Boolean deleted) { this.deleted = deleted; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getColor() { return color; }

    public void setColor(String color) { this.color = color; }

    public String getThemeName() { return themeName; }

    public void setThemeName(String themeName) { this.themeName = themeName; }

}
