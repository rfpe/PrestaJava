package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.MultiLangField;
import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'carriers' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class Carrier implements PSEntity {

    private Integer id;
    private Boolean deleted;
    private String isModule;
    private Integer idTaxRulesGroup;
    private Integer idReference;
    private String name;
    private Boolean active;
    private String isFree;
    private String url;
    private String shippingHandling;
    private String shippingExternal;
    private String rangeBehavior;
    private String shippingMethod;
    private String maxWidth;
    private String maxHeight;
    private String maxDepth;
    private String maxWeight;
    private String grade;
    private String externalModuleName;
    private String needRange;
    private String position;
    private MultiLangField delay;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "deleted",
            "is_module",
            "id_tax_rules_group",
            "id_reference",
            "name",
            "active",
            "is_free",
            "url",
            "shipping_handling",
            "shipping_external",
            "range_behavior",
            "shipping_method",
            "max_width",
            "max_height",
            "max_depth",
            "max_weight",
            "grade",
            "external_module_name",
            "need_range",
            "position",
            "delay");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "carriers"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("carrier");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeBoolean(el, "deleted", deleted);
        XmlHelper.writeString(el, "is_module", isModule == null || isModule.isEmpty() ? null : isModule);
        XmlHelper.writeInt(el, "id_tax_rules_group", idTaxRulesGroup);
        XmlHelper.writeInt(el, "id_reference", idReference);
        XmlHelper.writeString(el, "name", name);
        XmlHelper.writeBoolean(el, "active", active);
        XmlHelper.writeString(el, "is_free", isFree == null || isFree.isEmpty() ? null : isFree);
        XmlHelper.writeString(el, "url", url);
        XmlHelper.writeString(el, "shipping_handling", shippingHandling == null || shippingHandling.isEmpty() ? null : shippingHandling);
        XmlHelper.writeString(el, "shipping_external", shippingExternal);
        XmlHelper.writeString(el, "range_behavior", rangeBehavior == null || rangeBehavior.isEmpty() ? null : rangeBehavior);
        XmlHelper.writeString(el, "shipping_method", shippingMethod == null || shippingMethod.isEmpty() ? null : shippingMethod);
        XmlHelper.writeString(el, "max_width", maxWidth == null || maxWidth.isEmpty() ? null : maxWidth);
        XmlHelper.writeString(el, "max_height", maxHeight == null || maxHeight.isEmpty() ? null : maxHeight);
        XmlHelper.writeString(el, "max_depth", maxDepth == null || maxDepth.isEmpty() ? null : maxDepth);
        XmlHelper.writeString(el, "max_weight", maxWeight == null || maxWeight.isEmpty() ? null : maxWeight);
        XmlHelper.writeString(el, "grade", grade == null || grade.isEmpty() ? null : grade);
        XmlHelper.writeString(el, "external_module_name", externalModuleName);
        XmlHelper.writeString(el, "need_range", needRange);
        XmlHelper.writeString(el, "position", position);
        XmlHelper.writeMultiLang(el, "delay", delay);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.deleted = XmlHelper.readBoolean(el, "deleted");
        this.isModule = XmlHelper.readString(el, "is_module");
        this.idTaxRulesGroup = XmlHelper.readInt(el, "id_tax_rules_group");
        this.idReference = XmlHelper.readInt(el, "id_reference");
        this.name = XmlHelper.readString(el, "name");
        this.active = XmlHelper.readBoolean(el, "active");
        this.isFree = XmlHelper.readString(el, "is_free");
        this.url = XmlHelper.readString(el, "url");
        this.shippingHandling = XmlHelper.readString(el, "shipping_handling");
        this.shippingExternal = XmlHelper.readString(el, "shipping_external");
        this.rangeBehavior = XmlHelper.readString(el, "range_behavior");
        this.shippingMethod = XmlHelper.readString(el, "shipping_method");
        this.maxWidth = XmlHelper.readString(el, "max_width");
        this.maxHeight = XmlHelper.readString(el, "max_height");
        this.maxDepth = XmlHelper.readString(el, "max_depth");
        this.maxWeight = XmlHelper.readString(el, "max_weight");
        this.grade = XmlHelper.readString(el, "grade");
        this.externalModuleName = XmlHelper.readString(el, "external_module_name");
        this.needRange = XmlHelper.readString(el, "need_range");
        this.position = XmlHelper.readString(el, "position");
        this.delay = XmlHelper.readMultiLang(el, "delay");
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
        if (name == null) throw new IllegalStateException("'name' is required");
        if (active == null) throw new IllegalStateException("'active' is required");
        if (delay == null) throw new IllegalStateException("'delay' is required");
    }

    public Boolean getDeleted() { return deleted; }

    public void setDeleted(Boolean deleted) { this.deleted = deleted; }

    public String getIsModule() { return isModule; }

    public void setIsModule(String isModule) { this.isModule = isModule; }

    public Integer getIdTaxRulesGroup() { return idTaxRulesGroup; }

    public void setIdTaxRulesGroup(Integer idTaxRulesGroup) { this.idTaxRulesGroup = idTaxRulesGroup; }

    public Integer getIdReference() { return idReference; }

    public void setIdReference(Integer idReference) { this.idReference = idReference; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public Boolean getActive() { return active; }

    public void setActive(Boolean active) { this.active = active; }

    public String getIsFree() { return isFree; }

    public void setIsFree(String isFree) { this.isFree = isFree; }

    public String getUrl() { return url; }

    public void setUrl(String url) { this.url = url; }

    public String getShippingHandling() { return shippingHandling; }

    public void setShippingHandling(String shippingHandling) { this.shippingHandling = shippingHandling; }

    public String getShippingExternal() { return shippingExternal; }

    public void setShippingExternal(String shippingExternal) { this.shippingExternal = shippingExternal; }

    public String getRangeBehavior() { return rangeBehavior; }

    public void setRangeBehavior(String rangeBehavior) { this.rangeBehavior = rangeBehavior; }

    public String getShippingMethod() { return shippingMethod; }

    public void setShippingMethod(String shippingMethod) { this.shippingMethod = shippingMethod; }

    public String getMaxWidth() { return maxWidth; }

    public void setMaxWidth(String maxWidth) { this.maxWidth = maxWidth; }

    public String getMaxHeight() { return maxHeight; }

    public void setMaxHeight(String maxHeight) { this.maxHeight = maxHeight; }

    public String getMaxDepth() { return maxDepth; }

    public void setMaxDepth(String maxDepth) { this.maxDepth = maxDepth; }

    public String getMaxWeight() { return maxWeight; }

    public void setMaxWeight(String maxWeight) { this.maxWeight = maxWeight; }

    public String getGrade() { return grade; }

    public void setGrade(String grade) { this.grade = grade; }

    public String getExternalModuleName() { return externalModuleName; }

    public void setExternalModuleName(String externalModuleName) { this.externalModuleName = externalModuleName; }

    public String getNeedRange() { return needRange; }

    public void setNeedRange(String needRange) { this.needRange = needRange; }

    public String getPosition() { return position; }

    public void setPosition(String position) { this.position = position; }

    public MultiLangField getDelay() { return delay; }

    public void setDelay(MultiLangField delay) { this.delay = delay; }

}
