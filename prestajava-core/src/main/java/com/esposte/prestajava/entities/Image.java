package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'images' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class Image implements PSEntity {

    private Integer id;
    private String general;
    private String products;
    private String categories;
    private String manufacturers;
    private String suppliers;
    private String stores;
    private String customizations;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "general",
            "products",
            "categories",
            "manufacturers",
            "suppliers",
            "stores",
            "customizations");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "images"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("image");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeString(el, "general", general);
        XmlHelper.writeString(el, "products", products);
        XmlHelper.writeString(el, "categories", categories);
        XmlHelper.writeString(el, "manufacturers", manufacturers);
        XmlHelper.writeString(el, "suppliers", suppliers);
        XmlHelper.writeString(el, "stores", stores);
        XmlHelper.writeString(el, "customizations", customizations);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.general = XmlHelper.readString(el, "general");
        this.products = XmlHelper.readString(el, "products");
        this.categories = XmlHelper.readString(el, "categories");
        this.manufacturers = XmlHelper.readString(el, "manufacturers");
        this.suppliers = XmlHelper.readString(el, "suppliers");
        this.stores = XmlHelper.readString(el, "stores");
        this.customizations = XmlHelper.readString(el, "customizations");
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
        // no required fields for this resource
    }

    public String getGeneral() { return general; }

    public void setGeneral(String general) { this.general = general; }

    public String getProducts() { return products; }

    public void setProducts(String products) { this.products = products; }

    public String getCategories() { return categories; }

    public void setCategories(String categories) { this.categories = categories; }

    public String getManufacturers() { return manufacturers; }

    public void setManufacturers(String manufacturers) { this.manufacturers = manufacturers; }

    public String getSuppliers() { return suppliers; }

    public void setSuppliers(String suppliers) { this.suppliers = suppliers; }

    public String getStores() { return stores; }

    public void setStores(String stores) { this.stores = stores; }

    public String getCustomizations() { return customizations; }

    public void setCustomizations(String customizations) { this.customizations = customizations; }

}
