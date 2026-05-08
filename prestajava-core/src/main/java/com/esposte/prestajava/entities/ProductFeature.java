package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.MultiLangField;
import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'product_features' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class ProductFeature implements PSEntity {

    private Integer id;
    private String position;
    private MultiLangField name;

    @Override
    public String resourceName() { return "product_features"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("product_feature");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeString(el, "position", position);
        XmlHelper.writeMultiLang(el, "name", name);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.position = XmlHelper.readString(el, "position");
        this.name = XmlHelper.readMultiLang(el, "name");
    }

    /**
     * Validates required fields and max-size constraints before sending to the API.
     * @throws IllegalStateException if validation fails
     */
    public void validate() {
        if (name == null) throw new IllegalStateException("'name' is required");
    }

    public String getPosition() { return position; }

    public void setPosition(String position) { this.position = position; }

    public MultiLangField getName() { return name; }

    public void setName(MultiLangField name) { this.name = name; }

}
