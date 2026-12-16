package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.MultiLangField;
import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'product_feature_values' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class ProductFeatureValue implements PSEntity {

    private Integer id;
    private Integer idFeature;
    private String custom;
    private MultiLangField value;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_feature",
            "custom",
            "value");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "product_feature_values"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("product_feature_value");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_feature", idFeature);
        XmlHelper.writeString(el, "custom", custom == null || custom.isEmpty() ? null : custom);
        XmlHelper.writeMultiLang(el, "value", value);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idFeature = XmlHelper.readInt(el, "id_feature");
        this.custom = XmlHelper.readString(el, "custom");
        this.value = XmlHelper.readMultiLang(el, "value");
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
        if (idFeature == null) throw new IllegalStateException("'id_feature' is required");
        if (value == null) throw new IllegalStateException("'value' is required");
    }

    public Integer getIdFeature() { return idFeature; }

    public void setIdFeature(Integer idFeature) { this.idFeature = idFeature; }

    public String getCustom() { return custom; }

    public void setCustom(String custom) { this.custom = custom; }

    public MultiLangField getValue() { return value; }

    public void setValue(MultiLangField value) { this.value = value; }

}
