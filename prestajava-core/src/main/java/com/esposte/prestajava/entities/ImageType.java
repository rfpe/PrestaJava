package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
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
        XmlHelper.writeString(el, "categories", categories);
        XmlHelper.writeString(el, "products", products);
        XmlHelper.writeString(el, "manufacturers", manufacturers);
        XmlHelper.writeString(el, "suppliers", suppliers);
        XmlHelper.writeString(el, "stores", stores);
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
    }

    /**
     * Validates required fields and max-size constraints before sending to the API.
     * @throws IllegalStateException if validation fails
     */
    public void validate() {
        if (name == null) throw new IllegalStateException("'name' is required");
        if (name != null && name.length() > 64) throw new IllegalStateException("'name' exceeds max length of 64");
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
