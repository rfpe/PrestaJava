package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'configurations' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class Configuration implements PSEntity {

    private Integer id;
    private String value;
    private String name;
    private Integer idShopGroup;
    private Integer idShop;
    private java.time.LocalDateTime dateAdd;
    private java.time.LocalDateTime dateUpd;

    @Override
    public String resourceName() { return "configurations"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("configuration");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeString(el, "value", value);
        XmlHelper.writeString(el, "name", name);
        XmlHelper.writeInt(el, "id_shop_group", idShopGroup);
        XmlHelper.writeInt(el, "id_shop", idShop);
        XmlHelper.writeString(el, "date_add", dateAdd != null ? dateAdd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        XmlHelper.writeString(el, "date_upd", dateUpd != null ? dateUpd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.value = XmlHelper.readString(el, "value");
        this.name = XmlHelper.readString(el, "name");
        this.idShopGroup = XmlHelper.readInt(el, "id_shop_group");
        this.idShop = XmlHelper.readInt(el, "id_shop");
        { String _v = XmlHelper.readString(el, "date_add"); this.dateAdd = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDateTime.parse(_v.replace(" ", "T")) : null; }
        { String _v = XmlHelper.readString(el, "date_upd"); this.dateUpd = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDateTime.parse(_v.replace(" ", "T")) : null; }
    }

    /**
     * Validates required fields and max-size constraints before sending to the API.
     * @throws IllegalStateException if validation fails
     */
    public void validate() {
        if (name == null) throw new IllegalStateException("'name' is required");
        if (name != null && name.length() > 254) throw new IllegalStateException("'name' exceeds max length of 254");
    }

    public String getValue() { return value; }

    public void setValue(String value) { this.value = value; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public Integer getIdShopGroup() { return idShopGroup; }

    public void setIdShopGroup(Integer idShopGroup) { this.idShopGroup = idShopGroup; }

    public Integer getIdShop() { return idShop; }

    public void setIdShop(Integer idShop) { this.idShop = idShop; }

    public java.time.LocalDateTime getDateAdd() { return dateAdd; }

    public void setDateAdd(java.time.LocalDateTime dateAdd) { this.dateAdd = dateAdd; }

    public java.time.LocalDateTime getDateUpd() { return dateUpd; }

    public void setDateUpd(java.time.LocalDateTime dateUpd) { this.dateUpd = dateUpd; }

}
