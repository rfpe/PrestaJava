package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.MultiLangField;
import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'suppliers' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class Supplier implements PSEntity {

    private Integer id;
    private String linkRewrite;
    private String name;
    private Boolean active;
    private java.time.LocalDateTime dateAdd;
    private java.time.LocalDateTime dateUpd;
    private MultiLangField description;
    private MultiLangField metaTitle;
    private MultiLangField metaDescription;
    private MultiLangField metaKeywords;

    @Override
    public String resourceName() { return "suppliers"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("supplier");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeString(el, "link_rewrite", linkRewrite);
        XmlHelper.writeString(el, "name", name);
        XmlHelper.writeBoolean(el, "active", active);
        XmlHelper.writeString(el, "date_add", dateAdd != null ? dateAdd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        XmlHelper.writeString(el, "date_upd", dateUpd != null ? dateUpd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        XmlHelper.writeMultiLang(el, "description", description);
        XmlHelper.writeMultiLang(el, "meta_title", metaTitle);
        XmlHelper.writeMultiLang(el, "meta_description", metaDescription);
        XmlHelper.writeMultiLang(el, "meta_keywords", metaKeywords);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.linkRewrite = XmlHelper.readString(el, "link_rewrite");
        this.name = XmlHelper.readString(el, "name");
        this.active = XmlHelper.readBoolean(el, "active");
        { String _v = XmlHelper.readString(el, "date_add"); this.dateAdd = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDateTime.parse(_v.replace(" ", "T")) : null; }
        { String _v = XmlHelper.readString(el, "date_upd"); this.dateUpd = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDateTime.parse(_v.replace(" ", "T")) : null; }
        this.description = XmlHelper.readMultiLang(el, "description");
        this.metaTitle = XmlHelper.readMultiLang(el, "meta_title");
        this.metaDescription = XmlHelper.readMultiLang(el, "meta_description");
        this.metaKeywords = XmlHelper.readMultiLang(el, "meta_keywords");
    }

    /**
     * Validates required fields and max-size constraints before sending to the API.
     * @throws IllegalStateException if validation fails
     */
    public void validate() {
        if (name == null) throw new IllegalStateException("'name' is required");
        if (name != null && name.length() > 64) throw new IllegalStateException("'name' exceeds max length of 64");
    }

    public String getLinkRewrite() { return linkRewrite; }

    public void setLinkRewrite(String linkRewrite) { this.linkRewrite = linkRewrite; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public Boolean getActive() { return active; }

    public void setActive(Boolean active) { this.active = active; }

    public java.time.LocalDateTime getDateAdd() { return dateAdd; }

    public void setDateAdd(java.time.LocalDateTime dateAdd) { this.dateAdd = dateAdd; }

    public java.time.LocalDateTime getDateUpd() { return dateUpd; }

    public void setDateUpd(java.time.LocalDateTime dateUpd) { this.dateUpd = dateUpd; }

    public MultiLangField getDescription() { return description; }

    public void setDescription(MultiLangField description) { this.description = description; }

    public MultiLangField getMetaTitle() { return metaTitle; }

    public void setMetaTitle(MultiLangField metaTitle) { this.metaTitle = metaTitle; }

    public MultiLangField getMetaDescription() { return metaDescription; }

    public void setMetaDescription(MultiLangField metaDescription) { this.metaDescription = metaDescription; }

    public MultiLangField getMetaKeywords() { return metaKeywords; }

    public void setMetaKeywords(MultiLangField metaKeywords) { this.metaKeywords = metaKeywords; }

}
