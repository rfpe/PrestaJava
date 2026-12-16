package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.MultiLangField;
import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'product_option_values' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class ProductOptionValue implements PSEntity {

    private Integer id;
    private Integer idAttributeGroup;
    private String color;
    private String position;
    private MultiLangField name;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_attribute_group",
            "color",
            "position",
            "name");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "product_option_values"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("product_option_value");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_attribute_group", idAttributeGroup);
        XmlHelper.writeString(el, "color", color);
        XmlHelper.writeString(el, "position", position == null || position.isEmpty() ? null : position);
        XmlHelper.writeMultiLang(el, "name", name);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idAttributeGroup = XmlHelper.readInt(el, "id_attribute_group");
        this.color = XmlHelper.readString(el, "color");
        this.position = XmlHelper.readString(el, "position");
        this.name = XmlHelper.readMultiLang(el, "name");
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
        if (idAttributeGroup == null) throw new IllegalStateException("'id_attribute_group' is required");
        if (name == null) throw new IllegalStateException("'name' is required");
    }

    public Integer getIdAttributeGroup() { return idAttributeGroup; }

    public void setIdAttributeGroup(Integer idAttributeGroup) { this.idAttributeGroup = idAttributeGroup; }

    public String getColor() { return color; }

    public void setColor(String color) { this.color = color; }

    public String getPosition() { return position; }

    public void setPosition(String position) { this.position = position; }

    public MultiLangField getName() { return name; }

    public void setName(MultiLangField name) { this.name = name; }

}
