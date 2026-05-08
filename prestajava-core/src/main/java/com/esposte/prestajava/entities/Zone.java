package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'zones' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class Zone implements PSEntity {

    private Integer id;
    private String name;
    private Boolean active;

    @Override
    public String resourceName() { return "zones"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("zone");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeString(el, "name", name);
        XmlHelper.writeBoolean(el, "active", active);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.name = XmlHelper.readString(el, "name");
        this.active = XmlHelper.readBoolean(el, "active");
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

    public Boolean getActive() { return active; }

    public void setActive(Boolean active) { this.active = active; }

}
