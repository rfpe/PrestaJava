package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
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

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_shop_group",
            "id_category",
            "active",
            "deleted",
            "name",
            "color",
            "theme_name");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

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
        unmappedFields.appendTo(el);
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
        if (idShopGroup == null) throw new IllegalStateException("'id_shop_group' is required");
        if (idCategory == null) throw new IllegalStateException("'id_category' is required");
        if (name == null) throw new IllegalStateException("'name' is required");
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
