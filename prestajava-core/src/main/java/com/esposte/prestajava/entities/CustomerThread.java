package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'customer_threads' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class CustomerThread implements PSEntity {

    private Integer id;
    private Integer idLang;
    private Integer idShop;
    private Integer idCustomer;
    private Integer idOrder;
    private Integer idProduct;
    private Integer idContact;
    private String email;
    private String token;
    private String status;
    private java.time.LocalDateTime dateAdd;
    private java.time.LocalDateTime dateUpd;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_lang",
            "id_shop",
            "id_customer",
            "id_order",
            "id_product",
            "id_contact",
            "email",
            "token",
            "status",
            "date_add",
            "date_upd");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "customer_threads"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("customer_thread");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_lang", idLang);
        XmlHelper.writeInt(el, "id_shop", idShop);
        XmlHelper.writeInt(el, "id_customer", idCustomer);
        XmlHelper.writeInt(el, "id_order", idOrder);
        XmlHelper.writeInt(el, "id_product", idProduct);
        XmlHelper.writeInt(el, "id_contact", idContact);
        XmlHelper.writeString(el, "email", email);
        XmlHelper.writeString(el, "token", token);
        XmlHelper.writeString(el, "status", status);
        XmlHelper.writeString(el, "date_add", dateAdd != null ? dateAdd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        XmlHelper.writeString(el, "date_upd", dateUpd != null ? dateUpd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idLang = XmlHelper.readInt(el, "id_lang");
        this.idShop = XmlHelper.readInt(el, "id_shop");
        this.idCustomer = XmlHelper.readInt(el, "id_customer");
        this.idOrder = XmlHelper.readInt(el, "id_order");
        this.idProduct = XmlHelper.readInt(el, "id_product");
        this.idContact = XmlHelper.readInt(el, "id_contact");
        this.email = XmlHelper.readString(el, "email");
        this.token = XmlHelper.readString(el, "token");
        this.status = XmlHelper.readString(el, "status");
        { String _v = XmlHelper.readString(el, "date_add"); this.dateAdd = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDateTime.parse(_v.replace(" ", "T")) : null; }
        { String _v = XmlHelper.readString(el, "date_upd"); this.dateUpd = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDateTime.parse(_v.replace(" ", "T")) : null; }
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
        if (idLang == null) throw new IllegalStateException("'id_lang' is required");
        if (idContact == null) throw new IllegalStateException("'id_contact' is required");
        if (token == null) throw new IllegalStateException("'token' is required");
    }

    public Integer getIdLang() { return idLang; }

    public void setIdLang(Integer idLang) { this.idLang = idLang; }

    public Integer getIdShop() { return idShop; }

    public void setIdShop(Integer idShop) { this.idShop = idShop; }

    public Integer getIdCustomer() { return idCustomer; }

    public void setIdCustomer(Integer idCustomer) { this.idCustomer = idCustomer; }

    public Integer getIdOrder() { return idOrder; }

    public void setIdOrder(Integer idOrder) { this.idOrder = idOrder; }

    public Integer getIdProduct() { return idProduct; }

    public void setIdProduct(Integer idProduct) { this.idProduct = idProduct; }

    public Integer getIdContact() { return idContact; }

    public void setIdContact(Integer idContact) { this.idContact = idContact; }

    public String getEmail() { return email; }

    public void setEmail(String email) { this.email = email; }

    public String getToken() { return token; }

    public void setToken(String token) { this.token = token; }

    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    public java.time.LocalDateTime getDateAdd() { return dateAdd; }

    public void setDateAdd(java.time.LocalDateTime dateAdd) { this.dateAdd = dateAdd; }

    public java.time.LocalDateTime getDateUpd() { return dateUpd; }

    public void setDateUpd(java.time.LocalDateTime dateUpd) { this.dateUpd = dateUpd; }

}
