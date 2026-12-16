package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'image_types' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class ImageType implements PSEntity {

    private Integer id;
    private String name;
    private java.math.BigDecimal width;
    private java.math.BigDecimal height;
    private String categories;
    private String products;
    private String manufacturers;
    private String suppliers;
    private String stores;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "name",
            "width",
            "height",
            "categories",
            "products",
            "manufacturers",
            "suppliers",
            "stores");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "image_types"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("image_type");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeString(el, "name", name);
        XmlHelper.writeDecimal(el, "width", width);
        XmlHelper.writeDecimal(el, "height", height);
        XmlHelper.writeString(el, "categories", categories == null || categories.isEmpty() ? null : categories);
        XmlHelper.writeString(el, "products", products == null || products.isEmpty() ? null : products);
        XmlHelper.writeString(el, "manufacturers", manufacturers == null || manufacturers.isEmpty() ? null : manufacturers);
        XmlHelper.writeString(el, "suppliers", suppliers == null || suppliers.isEmpty() ? null : suppliers);
        XmlHelper.writeString(el, "stores", stores == null || stores.isEmpty() ? null : stores);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.name = XmlHelper.readString(el, "name");
        this.width = XmlHelper.readDecimal(el, "width");
        this.height = XmlHelper.readDecimal(el, "height");
        this.categories = XmlHelper.readString(el, "categories");
        this.products = XmlHelper.readString(el, "products");
        this.manufacturers = XmlHelper.readString(el, "manufacturers");
        this.suppliers = XmlHelper.readString(el, "suppliers");
        this.stores = XmlHelper.readString(el, "stores");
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
        if (width == null) throw new IllegalStateException("'width' is required");
        if (height == null) throw new IllegalStateException("'height' is required");
    }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public java.math.BigDecimal getWidth() { return width; }

    public void setWidth(java.math.BigDecimal width) { this.width = width; }

    public java.math.BigDecimal getHeight() { return height; }

    public void setHeight(java.math.BigDecimal height) { this.height = height; }

    public String getCategories() { return categories; }

    public void setCategories(String categories) { this.categories = categories; }

    public String getProducts() { return products; }

    public void setProducts(String products) { this.products = products; }

    public String getManufacturers() { return manufacturers; }

    public void setManufacturers(String manufacturers) { this.manufacturers = manufacturers; }

    public String getSuppliers() { return suppliers; }

    public void setSuppliers(String suppliers) { this.suppliers = suppliers; }

    public String getStores() { return stores; }

    public void setStores(String stores) { this.stores = stores; }

}
