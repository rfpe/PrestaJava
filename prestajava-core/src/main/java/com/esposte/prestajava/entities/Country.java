package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.MultiLangField;
import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'countries' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class Country implements PSEntity {

    private Integer id;
    private Integer idZone;
    private Integer idCurrency;
    private String callPrefix;
    private String isoCode;
    private Boolean active;
    private String containsStates;
    private String needIdentificationNumber;
    private String needZipCode;
    private String zipCodeFormat;
    private String displayTaxLabel;
    private MultiLangField name;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_zone",
            "id_currency",
            "call_prefix",
            "iso_code",
            "active",
            "contains_states",
            "need_identification_number",
            "need_zip_code",
            "zip_code_format",
            "display_tax_label",
            "name");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "countries"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("country");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_zone", idZone);
        XmlHelper.writeInt(el, "id_currency", idCurrency);
        XmlHelper.writeString(el, "call_prefix", callPrefix == null || callPrefix.isEmpty() ? null : callPrefix);
        XmlHelper.writeString(el, "iso_code", isoCode);
        XmlHelper.writeBoolean(el, "active", active);
        XmlHelper.writeString(el, "contains_states", containsStates == null || containsStates.isEmpty() ? null : containsStates);
        XmlHelper.writeString(el, "need_identification_number", needIdentificationNumber == null || needIdentificationNumber.isEmpty() ? null : needIdentificationNumber);
        XmlHelper.writeString(el, "need_zip_code", needZipCode == null || needZipCode.isEmpty() ? null : needZipCode);
        XmlHelper.writeString(el, "zip_code_format", zipCodeFormat);
        XmlHelper.writeString(el, "display_tax_label", displayTaxLabel == null || displayTaxLabel.isEmpty() ? null : displayTaxLabel);
        XmlHelper.writeMultiLang(el, "name", name);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idZone = XmlHelper.readInt(el, "id_zone");
        this.idCurrency = XmlHelper.readInt(el, "id_currency");
        this.callPrefix = XmlHelper.readString(el, "call_prefix");
        this.isoCode = XmlHelper.readString(el, "iso_code");
        this.active = XmlHelper.readBoolean(el, "active");
        this.containsStates = XmlHelper.readString(el, "contains_states");
        this.needIdentificationNumber = XmlHelper.readString(el, "need_identification_number");
        this.needZipCode = XmlHelper.readString(el, "need_zip_code");
        this.zipCodeFormat = XmlHelper.readString(el, "zip_code_format");
        this.displayTaxLabel = XmlHelper.readString(el, "display_tax_label");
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
        if (idZone == null) throw new IllegalStateException("'id_zone' is required");
        if (isoCode == null) throw new IllegalStateException("'iso_code' is required");
        if (containsStates == null) throw new IllegalStateException("'contains_states' is required");
        if (needIdentificationNumber == null) throw new IllegalStateException("'need_identification_number' is required");
        if (displayTaxLabel == null) throw new IllegalStateException("'display_tax_label' is required");
        if (name == null) throw new IllegalStateException("'name' is required");
    }

    public Integer getIdZone() { return idZone; }

    public void setIdZone(Integer idZone) { this.idZone = idZone; }

    public Integer getIdCurrency() { return idCurrency; }

    public void setIdCurrency(Integer idCurrency) { this.idCurrency = idCurrency; }

    public String getCallPrefix() { return callPrefix; }

    public void setCallPrefix(String callPrefix) { this.callPrefix = callPrefix; }

    public String getIsoCode() { return isoCode; }

    public void setIsoCode(String isoCode) { this.isoCode = isoCode; }

    public Boolean getActive() { return active; }

    public void setActive(Boolean active) { this.active = active; }

    public String getContainsStates() { return containsStates; }

    public void setContainsStates(String containsStates) { this.containsStates = containsStates; }

    public String getNeedIdentificationNumber() { return needIdentificationNumber; }

    public void setNeedIdentificationNumber(String needIdentificationNumber) { this.needIdentificationNumber = needIdentificationNumber; }

    public String getNeedZipCode() { return needZipCode; }

    public void setNeedZipCode(String needZipCode) { this.needZipCode = needZipCode; }

    public String getZipCodeFormat() { return zipCodeFormat; }

    public void setZipCodeFormat(String zipCodeFormat) { this.zipCodeFormat = zipCodeFormat; }

    public String getDisplayTaxLabel() { return displayTaxLabel; }

    public void setDisplayTaxLabel(String displayTaxLabel) { this.displayTaxLabel = displayTaxLabel; }

    public MultiLangField getName() { return name; }

    public void setName(MultiLangField name) { this.name = name; }

}
