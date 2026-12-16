package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.MultiLangField;
import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'product_customization_fields' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class ProductCustomizationField implements PSEntity {

    private Integer id;
    private Integer idProduct;
    private String type;
    private String required;
    private String isModule;
    private String isDeleted;
    private MultiLangField name;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_product",
            "type",
            "required",
            "is_module",
            "is_deleted",
            "name");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "product_customization_fields"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("product_customization_field");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_product", idProduct);
        XmlHelper.writeString(el, "type", type == null || type.isEmpty() ? null : type);
        XmlHelper.writeString(el, "required", required == null || required.isEmpty() ? null : required);
        XmlHelper.writeString(el, "is_module", isModule == null || isModule.isEmpty() ? null : isModule);
        XmlHelper.writeString(el, "is_deleted", isDeleted == null || isDeleted.isEmpty() ? null : isDeleted);
        XmlHelper.writeMultiLang(el, "name", name);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idProduct = XmlHelper.readInt(el, "id_product");
        this.type = XmlHelper.readString(el, "type");
        this.required = XmlHelper.readString(el, "required");
        this.isModule = XmlHelper.readString(el, "is_module");
        this.isDeleted = XmlHelper.readString(el, "is_deleted");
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
        if (idProduct == null) throw new IllegalStateException("'id_product' is required");
        if (type == null) throw new IllegalStateException("'type' is required");
        if (required == null) throw new IllegalStateException("'required' is required");
        if (name == null) throw new IllegalStateException("'name' is required");
    }

    public Integer getIdProduct() { return idProduct; }

    public void setIdProduct(Integer idProduct) { this.idProduct = idProduct; }

    public String getType() { return type; }

    public void setType(String type) { this.type = type; }

    public String getRequired() { return required; }

    public void setRequired(String required) { this.required = required; }

    public String getIsModule() { return isModule; }

    public void setIsModule(String isModule) { this.isModule = isModule; }

    public String getIsDeleted() { return isDeleted; }

    public void setIsDeleted(String isDeleted) { this.isDeleted = isDeleted; }

    public MultiLangField getName() { return name; }

    public void setName(MultiLangField name) { this.name = name; }

}
