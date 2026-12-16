package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.MultiLangField;
import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'product_options' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class ProductOption implements PSEntity {

    private Integer id;
    private String isColorGroup;
    private String groupType;
    private String position;
    private MultiLangField name;
    private MultiLangField publicName;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "is_color_group",
            "group_type",
            "position",
            "name",
            "public_name");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "product_options"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("product_option");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeString(el, "is_color_group", isColorGroup == null || isColorGroup.isEmpty() ? null : isColorGroup);
        XmlHelper.writeString(el, "group_type", groupType);
        XmlHelper.writeString(el, "position", position == null || position.isEmpty() ? null : position);
        XmlHelper.writeMultiLang(el, "name", name);
        XmlHelper.writeMultiLang(el, "public_name", publicName);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.isColorGroup = XmlHelper.readString(el, "is_color_group");
        this.groupType = XmlHelper.readString(el, "group_type");
        this.position = XmlHelper.readString(el, "position");
        this.name = XmlHelper.readMultiLang(el, "name");
        this.publicName = XmlHelper.readMultiLang(el, "public_name");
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
        if (groupType == null) throw new IllegalStateException("'group_type' is required");
        if (name == null) throw new IllegalStateException("'name' is required");
        if (publicName == null) throw new IllegalStateException("'public_name' is required");
    }

    public String getIsColorGroup() { return isColorGroup; }

    public void setIsColorGroup(String isColorGroup) { this.isColorGroup = isColorGroup; }

    public String getGroupType() { return groupType; }

    public void setGroupType(String groupType) { this.groupType = groupType; }

    public String getPosition() { return position; }

    public void setPosition(String position) { this.position = position; }

    public MultiLangField getName() { return name; }

    public void setName(MultiLangField name) { this.name = name; }

    public MultiLangField getPublicName() { return publicName; }

    public void setPublicName(MultiLangField publicName) { this.publicName = publicName; }

}
