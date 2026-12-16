package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.MultiLangField;
import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'content_management_system' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class ContentManagementSystem implements PSEntity {

    private Integer id;
    private Integer idCmsCategory;
    private String position;
    private String indexation;
    private Boolean active;
    private MultiLangField metaDescription;
    private MultiLangField metaKeywords;
    private MultiLangField metaTitle;
    private MultiLangField headSeoTitle;
    private MultiLangField linkRewrite;
    private MultiLangField content;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_cms_category",
            "position",
            "indexation",
            "active",
            "meta_description",
            "meta_keywords",
            "meta_title",
            "head_seo_title",
            "link_rewrite",
            "content");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "content_management_system"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("content_management_system");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_cms_category", idCmsCategory);
        XmlHelper.writeString(el, "position", position);
        XmlHelper.writeString(el, "indexation", indexation);
        XmlHelper.writeBoolean(el, "active", active);
        XmlHelper.writeMultiLang(el, "meta_description", metaDescription);
        XmlHelper.writeMultiLang(el, "meta_keywords", metaKeywords);
        XmlHelper.writeMultiLang(el, "meta_title", metaTitle);
        XmlHelper.writeMultiLang(el, "head_seo_title", headSeoTitle);
        XmlHelper.writeMultiLang(el, "link_rewrite", linkRewrite);
        XmlHelper.writeMultiLang(el, "content", content);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idCmsCategory = XmlHelper.readInt(el, "id_cms_category");
        this.position = XmlHelper.readString(el, "position");
        this.indexation = XmlHelper.readString(el, "indexation");
        this.active = XmlHelper.readBoolean(el, "active");
        this.metaDescription = XmlHelper.readMultiLang(el, "meta_description");
        this.metaKeywords = XmlHelper.readMultiLang(el, "meta_keywords");
        this.metaTitle = XmlHelper.readMultiLang(el, "meta_title");
        this.headSeoTitle = XmlHelper.readMultiLang(el, "head_seo_title");
        this.linkRewrite = XmlHelper.readMultiLang(el, "link_rewrite");
        this.content = XmlHelper.readMultiLang(el, "content");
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
        if (metaTitle == null) throw new IllegalStateException("'meta_title' is required");
        if (linkRewrite == null) throw new IllegalStateException("'link_rewrite' is required");
    }

    public Integer getIdCmsCategory() { return idCmsCategory; }

    public void setIdCmsCategory(Integer idCmsCategory) { this.idCmsCategory = idCmsCategory; }

    public String getPosition() { return position; }

    public void setPosition(String position) { this.position = position; }

    public String getIndexation() { return indexation; }

    public void setIndexation(String indexation) { this.indexation = indexation; }

    public Boolean getActive() { return active; }

    public void setActive(Boolean active) { this.active = active; }

    public MultiLangField getMetaDescription() { return metaDescription; }

    public void setMetaDescription(MultiLangField metaDescription) { this.metaDescription = metaDescription; }

    public MultiLangField getMetaKeywords() { return metaKeywords; }

    public void setMetaKeywords(MultiLangField metaKeywords) { this.metaKeywords = metaKeywords; }

    public MultiLangField getMetaTitle() { return metaTitle; }

    public void setMetaTitle(MultiLangField metaTitle) { this.metaTitle = metaTitle; }

    public MultiLangField getHeadSeoTitle() { return headSeoTitle; }

    public void setHeadSeoTitle(MultiLangField headSeoTitle) { this.headSeoTitle = headSeoTitle; }

    public MultiLangField getLinkRewrite() { return linkRewrite; }

    public void setLinkRewrite(MultiLangField linkRewrite) { this.linkRewrite = linkRewrite; }

    public MultiLangField getContent() { return content; }

    public void setContent(MultiLangField content) { this.content = content; }

}
