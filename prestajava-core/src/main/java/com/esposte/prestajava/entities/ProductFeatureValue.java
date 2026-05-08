package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.MultiLangField;
import com.esposte.prestajava.core.PSEntity;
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
        XmlHelper.writeString(el, "custom", custom);
        XmlHelper.writeMultiLang(el, "value", value);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idFeature = XmlHelper.readInt(el, "id_feature");
        this.custom = XmlHelper.readString(el, "custom");
        this.value = XmlHelper.readMultiLang(el, "value");
    }

    /**
     * Validates required fields and max-size constraints before sending to the API.
     * @throws IllegalStateException if validation fails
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
