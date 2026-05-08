package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'warehouses' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class Warehouse implements PSEntity {

    private Integer id;
    private Integer idAddress;
    private Integer idEmployee;
    private Integer idCurrency;
    private String valuation;
    private Boolean deleted;
    private String reference;
    private String name;
    private String managementType;

    @Override
    public String resourceName() { return "warehouses"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("warehouse");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_address", idAddress);
        XmlHelper.writeInt(el, "id_employee", idEmployee);
        XmlHelper.writeInt(el, "id_currency", idCurrency);
        XmlHelper.writeBoolean(el, "deleted", deleted);
        XmlHelper.writeString(el, "reference", reference);
        XmlHelper.writeString(el, "name", name);
        XmlHelper.writeString(el, "management_type", managementType);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idAddress = XmlHelper.readInt(el, "id_address");
        this.idEmployee = XmlHelper.readInt(el, "id_employee");
        this.idCurrency = XmlHelper.readInt(el, "id_currency");
        this.valuation = XmlHelper.readString(el, "valuation");
        this.deleted = XmlHelper.readBoolean(el, "deleted");
        this.reference = XmlHelper.readString(el, "reference");
        this.name = XmlHelper.readString(el, "name");
        this.managementType = XmlHelper.readString(el, "management_type");
    }

    /**
     * Validates required fields and max-size constraints before sending to the API.
     * @throws IllegalStateException if validation fails
     */
    public void validate() {
        if (idAddress == null) throw new IllegalStateException("'id_address' is required");
        if (idEmployee == null) throw new IllegalStateException("'id_employee' is required");
        if (idCurrency == null) throw new IllegalStateException("'id_currency' is required");
        if (reference == null) throw new IllegalStateException("'reference' is required");
        if (reference != null && reference.length() > 64) throw new IllegalStateException("'reference' exceeds max length of 64");
        if (name == null) throw new IllegalStateException("'name' is required");
        if (name != null && name.length() > 45) throw new IllegalStateException("'name' exceeds max length of 45");
        if (managementType == null) throw new IllegalStateException("'management_type' is required");
    }

    public Integer getIdAddress() { return idAddress; }

    public void setIdAddress(Integer idAddress) { this.idAddress = idAddress; }

    public Integer getIdEmployee() { return idEmployee; }

    public void setIdEmployee(Integer idEmployee) { this.idEmployee = idEmployee; }

    public Integer getIdCurrency() { return idCurrency; }

    public void setIdCurrency(Integer idCurrency) { this.idCurrency = idCurrency; }

    public String getValuation() { return valuation; }

    public void setValuation(String valuation) { this.valuation = valuation; }

    public Boolean getDeleted() { return deleted; }

    public void setDeleted(Boolean deleted) { this.deleted = deleted; }

    public String getReference() { return reference; }

    public void setReference(String reference) { this.reference = reference; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getManagementType() { return managementType; }

    public void setManagementType(String managementType) { this.managementType = managementType; }

}
