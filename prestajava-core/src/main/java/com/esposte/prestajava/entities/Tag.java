package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'tags' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class Tag implements PSEntity {

    private Integer id;
    private Integer idLang;
    private String name;

    @Override
    public String resourceName() { return "tags"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("tag");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_lang", idLang);
        XmlHelper.writeString(el, "name", name);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idLang = XmlHelper.readInt(el, "id_lang");
        this.name = XmlHelper.readString(el, "name");
    }

    /**
     * Validates required fields and max-size constraints before sending to the API.
     * @throws IllegalStateException if validation fails
     */
    public void validate() {
        if (idLang == null) throw new IllegalStateException("'id_lang' is required");
        if (name == null) throw new IllegalStateException("'name' is required");
        if (name != null && name.length() > 32) throw new IllegalStateException("'name' exceeds max length of 32");
    }

    public Integer getIdLang() { return idLang; }

    public void setIdLang(Integer idLang) { this.idLang = idLang; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

}
