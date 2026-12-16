package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'order_histories' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class OrderHistory implements PSEntity {

    private Integer id;
    private Integer idEmployee;
    private Integer idOrderState;
    private Integer idOrder;
    private java.time.LocalDateTime dateAdd;

    @Override
    public String resourceName() { return "order_histories"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("order_history");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_employee", idEmployee);
        XmlHelper.writeInt(el, "id_order_state", idOrderState);
        XmlHelper.writeInt(el, "id_order", idOrder);
        XmlHelper.writeString(el, "date_add", dateAdd != null ? dateAdd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idEmployee = XmlHelper.readInt(el, "id_employee");
        this.idOrderState = XmlHelper.readInt(el, "id_order_state");
        this.idOrder = XmlHelper.readInt(el, "id_order");
        { String _v = XmlHelper.readString(el, "date_add"); this.dateAdd = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDateTime.parse(_v.replace(" ", "T")) : null; }
    }

    /**
     * Validates required fields and max-size constraints before sending to the API.
     * @throws IllegalStateException if validation fails
     */
    public void validate() {
        if (idOrderState == null) throw new IllegalStateException("'id_order_state' is required");
        if (idOrder == null) throw new IllegalStateException("'id_order' is required");
    }

    public Integer getIdEmployee() { return idEmployee; }

    public void setIdEmployee(Integer idEmployee) { this.idEmployee = idEmployee; }

    public Integer getIdOrderState() { return idOrderState; }

    public void setIdOrderState(Integer idOrderState) { this.idOrderState = idOrderState; }

    public Integer getIdOrder() { return idOrder; }

    public void setIdOrder(Integer idOrder) { this.idOrder = idOrder; }

    public java.time.LocalDateTime getDateAdd() { return dateAdd; }

    public void setDateAdd(java.time.LocalDateTime dateAdd) { this.dateAdd = dateAdd; }

}
