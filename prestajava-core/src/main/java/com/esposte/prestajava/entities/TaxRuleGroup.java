package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'tax_rule_groups' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class TaxRuleGroup implements PSEntity {

    private Integer id;
    private String name;
    private Boolean active;
    private Boolean deleted;
    private java.time.LocalDateTime dateAdd;
    private java.time.LocalDateTime dateUpd;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "name",
            "active",
            "deleted",
            "date_add",
            "date_upd");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "tax_rule_groups"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("tax_rule_group");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeString(el, "name", name);
        XmlHelper.writeBoolean(el, "active", active);
        XmlHelper.writeBoolean(el, "deleted", deleted);
        XmlHelper.writeString(el, "date_add", dateAdd != null ? dateAdd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        XmlHelper.writeString(el, "date_upd", dateUpd != null ? dateUpd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.name = XmlHelper.readString(el, "name");
        this.active = XmlHelper.readBoolean(el, "active");
        this.deleted = XmlHelper.readBoolean(el, "deleted");
        { String _v = XmlHelper.readString(el, "date_add"); this.dateAdd = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDateTime.parse(_v.replace(" ", "T")) : null; }
        { String _v = XmlHelper.readString(el, "date_upd"); this.dateUpd = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDateTime.parse(_v.replace(" ", "T")) : null; }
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
    }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public Boolean getActive() { return active; }

    public void setActive(Boolean active) { this.active = active; }

    public Boolean getDeleted() { return deleted; }

    public void setDeleted(Boolean deleted) { this.deleted = deleted; }

    public java.time.LocalDateTime getDateAdd() { return dateAdd; }

    public void setDateAdd(java.time.LocalDateTime dateAdd) { this.dateAdd = dateAdd; }

    public java.time.LocalDateTime getDateUpd() { return dateUpd; }

    public void setDateUpd(java.time.LocalDateTime dateUpd) { this.dateUpd = dateUpd; }

}
