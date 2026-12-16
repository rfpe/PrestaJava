package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'states' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class State implements PSEntity {

    private Integer id;
    private Integer idZone;
    private Integer idCountry;
    private String isoCode;
    private String name;
    private Boolean active;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_zone",
            "id_country",
            "iso_code",
            "name",
            "active");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "states"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("state");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_zone", idZone);
        XmlHelper.writeInt(el, "id_country", idCountry);
        XmlHelper.writeString(el, "iso_code", isoCode);
        XmlHelper.writeString(el, "name", name);
        XmlHelper.writeBoolean(el, "active", active);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idZone = XmlHelper.readInt(el, "id_zone");
        this.idCountry = XmlHelper.readInt(el, "id_country");
        this.isoCode = XmlHelper.readString(el, "iso_code");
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
        if (idZone == null) throw new IllegalStateException("'id_zone' is required");
        if (idCountry == null) throw new IllegalStateException("'id_country' is required");
        if (isoCode == null) throw new IllegalStateException("'iso_code' is required");
        if (name == null) throw new IllegalStateException("'name' is required");
    }

    public Integer getIdZone() { return idZone; }

    public void setIdZone(Integer idZone) { this.idZone = idZone; }

    public Integer getIdCountry() { return idCountry; }

    public void setIdCountry(Integer idCountry) { this.idCountry = idCountry; }

    public String getIsoCode() { return isoCode; }

    public void setIsoCode(String isoCode) { this.isoCode = isoCode; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public Boolean getActive() { return active; }

    public void setActive(Boolean active) { this.active = active; }

}
