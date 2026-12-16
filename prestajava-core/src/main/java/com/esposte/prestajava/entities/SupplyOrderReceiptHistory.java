package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'supply_order_receipt_histories' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class SupplyOrderReceiptHistory implements PSEntity {

    private Integer id;
    private Integer idSupplyOrderDetail;
    private Integer idEmployee;
    private Integer idSupplyOrderState;
    private String employeeFirstname;
    private String employeeLastname;
    private String quantity;
    private java.time.LocalDateTime dateAdd;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_supply_order_detail",
            "id_employee",
            "id_supply_order_state",
            "employee_firstname",
            "employee_lastname",
            "quantity",
            "date_add");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "supply_order_receipt_histories"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("supply_order_receipt_history");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_supply_order_detail", idSupplyOrderDetail);
        XmlHelper.writeInt(el, "id_employee", idEmployee);
        XmlHelper.writeInt(el, "id_supply_order_state", idSupplyOrderState);
        XmlHelper.writeString(el, "employee_firstname", employeeFirstname);
        XmlHelper.writeString(el, "employee_lastname", employeeLastname);
        XmlHelper.writeString(el, "quantity", quantity == null || quantity.isEmpty() ? null : quantity);
        XmlHelper.writeString(el, "date_add", dateAdd != null ? dateAdd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idSupplyOrderDetail = XmlHelper.readInt(el, "id_supply_order_detail");
        this.idEmployee = XmlHelper.readInt(el, "id_employee");
        this.idSupplyOrderState = XmlHelper.readInt(el, "id_supply_order_state");
        this.employeeFirstname = XmlHelper.readString(el, "employee_firstname");
        this.employeeLastname = XmlHelper.readString(el, "employee_lastname");
        this.quantity = XmlHelper.readString(el, "quantity");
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
        if (idSupplyOrderDetail == null) throw new IllegalStateException("'id_supply_order_detail' is required");
        if (idEmployee == null) throw new IllegalStateException("'id_employee' is required");
        if (idSupplyOrderState == null) throw new IllegalStateException("'id_supply_order_state' is required");
        if (quantity == null) throw new IllegalStateException("'quantity' is required");
    }

    public Integer getIdSupplyOrderDetail() { return idSupplyOrderDetail; }

    public void setIdSupplyOrderDetail(Integer idSupplyOrderDetail) { this.idSupplyOrderDetail = idSupplyOrderDetail; }

    public Integer getIdEmployee() { return idEmployee; }

    public void setIdEmployee(Integer idEmployee) { this.idEmployee = idEmployee; }

    public Integer getIdSupplyOrderState() { return idSupplyOrderState; }

    public void setIdSupplyOrderState(Integer idSupplyOrderState) { this.idSupplyOrderState = idSupplyOrderState; }

    public String getEmployeeFirstname() { return employeeFirstname; }

    public void setEmployeeFirstname(String employeeFirstname) { this.employeeFirstname = employeeFirstname; }

    public String getEmployeeLastname() { return employeeLastname; }

    public void setEmployeeLastname(String employeeLastname) { this.employeeLastname = employeeLastname; }

    public String getQuantity() { return quantity; }

    public void setQuantity(String quantity) { this.quantity = quantity; }

    public java.time.LocalDateTime getDateAdd() { return dateAdd; }

    public void setDateAdd(java.time.LocalDateTime dateAdd) { this.dateAdd = dateAdd; }

}
