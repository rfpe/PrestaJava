package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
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

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "name",
            "active");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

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
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.name = XmlHelper.readString(el, "name");
        this.active = XmlHelper.readBoolean(el, "active");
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

}
