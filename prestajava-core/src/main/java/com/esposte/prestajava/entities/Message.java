package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'messages' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class Message implements PSEntity {

    private Integer id;
    private Integer idCart;
    private Integer idOrder;
    private Integer idCustomer;
    private Integer idEmployee;
    private String message;
    private String psPrivate;
    private java.time.LocalDateTime dateAdd;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_cart",
            "id_order",
            "id_customer",
            "id_employee",
            "message",
            "private",
            "date_add");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "messages"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("message");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_cart", idCart);
        XmlHelper.writeInt(el, "id_order", idOrder);
        XmlHelper.writeInt(el, "id_customer", idCustomer);
        XmlHelper.writeInt(el, "id_employee", idEmployee);
        XmlHelper.writeString(el, "message", message);
        XmlHelper.writeString(el, "private", psPrivate == null || psPrivate.isEmpty() ? null : psPrivate);
        XmlHelper.writeString(el, "date_add", dateAdd != null ? dateAdd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idCart = XmlHelper.readInt(el, "id_cart");
        this.idOrder = XmlHelper.readInt(el, "id_order");
        this.idCustomer = XmlHelper.readInt(el, "id_customer");
        this.idEmployee = XmlHelper.readInt(el, "id_employee");
        this.message = XmlHelper.readString(el, "message");
        this.psPrivate = XmlHelper.readString(el, "private");
        { String _v = XmlHelper.readString(el, "date_add"); this.dateAdd = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDateTime.parse(_v.replace(" ", "T")) : null; }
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
        if (message == null) throw new IllegalStateException("'message' is required");
    }

    public Integer getIdCart() { return idCart; }

    public void setIdCart(Integer idCart) { this.idCart = idCart; }

    public Integer getIdOrder() { return idOrder; }

    public void setIdOrder(Integer idOrder) { this.idOrder = idOrder; }

    public Integer getIdCustomer() { return idCustomer; }

    public void setIdCustomer(Integer idCustomer) { this.idCustomer = idCustomer; }

    public Integer getIdEmployee() { return idEmployee; }

    public void setIdEmployee(Integer idEmployee) { this.idEmployee = idEmployee; }

    public String getMessage() { return message; }

    public void setMessage(String message) { this.message = message; }

    public String getPsPrivate() { return psPrivate; }

    public void setPsPrivate(String psPrivate) { this.psPrivate = psPrivate; }

    public java.time.LocalDateTime getDateAdd() { return dateAdd; }

    public void setDateAdd(java.time.LocalDateTime dateAdd) { this.dateAdd = dateAdd; }

}
