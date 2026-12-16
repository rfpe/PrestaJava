package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.MultiLangField;
import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'categories' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class Category implements PSEntity {

    private Integer id;
    private Integer idParent;
    private String levelDepth;
    private String nbProductsRecursive;
    private Boolean active;
    private Integer idShopDefault;
    private Boolean isRootCategory;
    private String position;
    private java.time.LocalDateTime dateAdd;
    private java.time.LocalDateTime dateUpd;
    private MultiLangField name;
    private MultiLangField linkRewrite;
    private MultiLangField description;
    private MultiLangField additionalDescription;
    private MultiLangField metaTitle;
    private MultiLangField metaDescription;
    private MultiLangField metaKeywords;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_parent",
            "level_depth",
            "nb_products_recursive",
            "active",
            "id_shop_default",
            "is_root_category",
            "position",
            "date_add",
            "date_upd",
            "name",
            "link_rewrite",
            "description",
            "additional_description",
            "meta_title",
            "meta_description",
            "meta_keywords");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "categories"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("category");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_parent", idParent);
        XmlHelper.writeBoolean(el, "active", active);
        XmlHelper.writeInt(el, "id_shop_default", idShopDefault);
        XmlHelper.writeBoolean(el, "is_root_category", isRootCategory);
        XmlHelper.writeString(el, "position", position);
        XmlHelper.writeString(el, "date_add", dateAdd != null ? dateAdd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        XmlHelper.writeString(el, "date_upd", dateUpd != null ? dateUpd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        XmlHelper.writeMultiLang(el, "name", name);
        XmlHelper.writeMultiLang(el, "link_rewrite", linkRewrite);
        XmlHelper.writeMultiLang(el, "description", description);
        XmlHelper.writeMultiLang(el, "additional_description", additionalDescription);
        XmlHelper.writeMultiLang(el, "meta_title", metaTitle);
        XmlHelper.writeMultiLang(el, "meta_description", metaDescription);
        XmlHelper.writeMultiLang(el, "meta_keywords", metaKeywords);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idParent = XmlHelper.readInt(el, "id_parent");
        this.levelDepth = XmlHelper.readString(el, "level_depth");
        this.nbProductsRecursive = XmlHelper.readString(el, "nb_products_recursive");
        this.active = XmlHelper.readBoolean(el, "active");
        this.idShopDefault = XmlHelper.readInt(el, "id_shop_default");
        this.isRootCategory = XmlHelper.readBoolean(el, "is_root_category");
        this.position = XmlHelper.readString(el, "position");
        { String _v = XmlHelper.readString(el, "date_add"); this.dateAdd = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDateTime.parse(_v.replace(" ", "T")) : null; }
        { String _v = XmlHelper.readString(el, "date_upd"); this.dateUpd = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDateTime.parse(_v.replace(" ", "T")) : null; }
        this.name = XmlHelper.readMultiLang(el, "name");
        this.linkRewrite = XmlHelper.readMultiLang(el, "link_rewrite");
        this.description = XmlHelper.readMultiLang(el, "description");
        this.additionalDescription = XmlHelper.readMultiLang(el, "additional_description");
        this.metaTitle = XmlHelper.readMultiLang(el, "meta_title");
        this.metaDescription = XmlHelper.readMultiLang(el, "meta_description");
        this.metaKeywords = XmlHelper.readMultiLang(el, "meta_keywords");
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
        if (active == null) throw new IllegalStateException("'active' is required");
        if (name == null) throw new IllegalStateException("'name' is required");
        if (linkRewrite == null) throw new IllegalStateException("'link_rewrite' is required");
    }

    public Integer getIdParent() { return idParent; }

    public void setIdParent(Integer idParent) { this.idParent = idParent; }

    public String getLevelDepth() { return levelDepth; }

    public void setLevelDepth(String levelDepth) { this.levelDepth = levelDepth; }

    public String getNbProductsRecursive() { return nbProductsRecursive; }

    public void setNbProductsRecursive(String nbProductsRecursive) { this.nbProductsRecursive = nbProductsRecursive; }

    public Boolean getActive() { return active; }

    public void setActive(Boolean active) { this.active = active; }

    public Integer getIdShopDefault() { return idShopDefault; }

    public void setIdShopDefault(Integer idShopDefault) { this.idShopDefault = idShopDefault; }

    public Boolean getIsRootCategory() { return isRootCategory; }

    public void setIsRootCategory(Boolean isRootCategory) { this.isRootCategory = isRootCategory; }

    public String getPosition() { return position; }

    public void setPosition(String position) { this.position = position; }

    public java.time.LocalDateTime getDateAdd() { return dateAdd; }

    public void setDateAdd(java.time.LocalDateTime dateAdd) { this.dateAdd = dateAdd; }

    public java.time.LocalDateTime getDateUpd() { return dateUpd; }

    public void setDateUpd(java.time.LocalDateTime dateUpd) { this.dateUpd = dateUpd; }

    public MultiLangField getName() { return name; }

    public void setName(MultiLangField name) { this.name = name; }

    public MultiLangField getLinkRewrite() { return linkRewrite; }

    public void setLinkRewrite(MultiLangField linkRewrite) { this.linkRewrite = linkRewrite; }

    public MultiLangField getDescription() { return description; }

    public void setDescription(MultiLangField description) { this.description = description; }

    public MultiLangField getAdditionalDescription() { return additionalDescription; }

    public void setAdditionalDescription(MultiLangField additionalDescription) { this.additionalDescription = additionalDescription; }

    public MultiLangField getMetaTitle() { return metaTitle; }

    public void setMetaTitle(MultiLangField metaTitle) { this.metaTitle = metaTitle; }

    public MultiLangField getMetaDescription() { return metaDescription; }

    public void setMetaDescription(MultiLangField metaDescription) { this.metaDescription = metaDescription; }

    public MultiLangField getMetaKeywords() { return metaKeywords; }

    public void setMetaKeywords(MultiLangField metaKeywords) { this.metaKeywords = metaKeywords; }

}
