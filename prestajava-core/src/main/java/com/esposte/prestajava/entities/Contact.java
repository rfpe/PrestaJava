package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.MultiLangField;
import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'contacts' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class Contact implements PSEntity {

    private Integer id;
    private String email;
    private String customerService;
    private MultiLangField name;
    private MultiLangField description;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "email",
            "customer_service",
            "name",
            "description");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "contacts"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("contact");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeString(el, "email", email);
        XmlHelper.writeString(el, "customer_service", customerService == null || customerService.isEmpty() ? null : customerService);
        XmlHelper.writeMultiLang(el, "name", name);
        XmlHelper.writeMultiLang(el, "description", description);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.email = XmlHelper.readString(el, "email");
        this.customerService = XmlHelper.readString(el, "customer_service");
        this.name = XmlHelper.readMultiLang(el, "name");
        this.description = XmlHelper.readMultiLang(el, "description");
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

    public String getEmail() { return email; }

    public void setEmail(String email) { this.email = email; }

    public String getCustomerService() { return customerService; }

    public void setCustomerService(String customerService) { this.customerService = customerService; }

    public MultiLangField getName() { return name; }

    public void setName(MultiLangField name) { this.name = name; }

    public MultiLangField getDescription() { return description; }

    public void setDescription(MultiLangField description) { this.description = description; }

}
