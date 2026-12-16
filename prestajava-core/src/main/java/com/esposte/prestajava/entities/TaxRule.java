package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'tax_rules' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class TaxRule implements PSEntity {

    private Integer id;
    private Integer idTaxRulesGroup;
    private Integer idState;
    private Integer idCountry;
    private String zipcodeFrom;
    private String zipcodeTo;
    private Integer idTax;
    private String behavior;
    private String description;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_tax_rules_group",
            "id_state",
            "id_country",
            "zipcode_from",
            "zipcode_to",
            "id_tax",
            "behavior",
            "description");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "tax_rules"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("tax_rule");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_tax_rules_group", idTaxRulesGroup);
        XmlHelper.writeInt(el, "id_state", idState);
        XmlHelper.writeInt(el, "id_country", idCountry);
        XmlHelper.writeString(el, "zipcode_from", zipcodeFrom);
        XmlHelper.writeString(el, "zipcode_to", zipcodeTo);
        XmlHelper.writeInt(el, "id_tax", idTax);
        XmlHelper.writeString(el, "behavior", behavior == null || behavior.isEmpty() ? null : behavior);
        XmlHelper.writeString(el, "description", description);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idTaxRulesGroup = XmlHelper.readInt(el, "id_tax_rules_group");
        this.idState = XmlHelper.readInt(el, "id_state");
        this.idCountry = XmlHelper.readInt(el, "id_country");
        this.zipcodeFrom = XmlHelper.readString(el, "zipcode_from");
        this.zipcodeTo = XmlHelper.readString(el, "zipcode_to");
        this.idTax = XmlHelper.readInt(el, "id_tax");
        this.behavior = XmlHelper.readString(el, "behavior");
        this.description = XmlHelper.readString(el, "description");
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
        if (idTaxRulesGroup == null) throw new IllegalStateException("'id_tax_rules_group' is required");
        if (idCountry == null) throw new IllegalStateException("'id_country' is required");
        if (idTax == null) throw new IllegalStateException("'id_tax' is required");
    }

    public Integer getIdTaxRulesGroup() { return idTaxRulesGroup; }

    public void setIdTaxRulesGroup(Integer idTaxRulesGroup) { this.idTaxRulesGroup = idTaxRulesGroup; }

    public Integer getIdState() { return idState; }

    public void setIdState(Integer idState) { this.idState = idState; }

    public Integer getIdCountry() { return idCountry; }

    public void setIdCountry(Integer idCountry) { this.idCountry = idCountry; }

    public String getZipcodeFrom() { return zipcodeFrom; }

    public void setZipcodeFrom(String zipcodeFrom) { this.zipcodeFrom = zipcodeFrom; }

    public String getZipcodeTo() { return zipcodeTo; }

    public void setZipcodeTo(String zipcodeTo) { this.zipcodeTo = zipcodeTo; }

    public Integer getIdTax() { return idTax; }

    public void setIdTax(Integer idTax) { this.idTax = idTax; }

    public String getBehavior() { return behavior; }

    public void setBehavior(String behavior) { this.behavior = behavior; }

    public String getDescription() { return description; }

    public void setDescription(String description) { this.description = description; }

}
