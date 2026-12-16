package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.MultiLangField;
import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'taxes' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class Taxe implements PSEntity {

    private Integer id;
    private String rate;
    private Boolean active;
    private Boolean deleted;
    private MultiLangField name;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "rate",
            "active",
            "deleted",
            "name");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "taxes"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("taxe");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeString(el, "rate", rate == null || rate.isEmpty() ? null : rate);
        XmlHelper.writeBoolean(el, "active", active);
        XmlHelper.writeBoolean(el, "deleted", deleted);
        XmlHelper.writeMultiLang(el, "name", name);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.rate = XmlHelper.readString(el, "rate");
        this.active = XmlHelper.readBoolean(el, "active");
        this.deleted = XmlHelper.readBoolean(el, "deleted");
        this.name = XmlHelper.readMultiLang(el, "name");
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
        if (rate == null) throw new IllegalStateException("'rate' is required");
        if (name == null) throw new IllegalStateException("'name' is required");
    }

    public String getRate() { return rate; }

    public void setRate(String rate) { this.rate = rate; }

    public Boolean getActive() { return active; }

    public void setActive(Boolean active) { this.active = active; }

    public Boolean getDeleted() { return deleted; }

    public void setDeleted(Boolean deleted) { this.deleted = deleted; }

    public MultiLangField getName() { return name; }

    public void setName(MultiLangField name) { this.name = name; }

}
