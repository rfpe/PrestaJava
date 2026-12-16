package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.MultiLangField;
import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'supply_order_states' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class SupplyOrderState implements PSEntity {

    private Integer id;
    private String deliveryNote;
    private String editable;
    private String receiptState;
    private String pendingReceipt;
    private String enclosed;
    private String color;
    private MultiLangField name;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "delivery_note",
            "editable",
            "receipt_state",
            "pending_receipt",
            "enclosed",
            "color",
            "name");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "supply_order_states"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("supply_order_state");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeString(el, "delivery_note", deliveryNote == null || deliveryNote.isEmpty() ? null : deliveryNote);
        XmlHelper.writeString(el, "editable", editable == null || editable.isEmpty() ? null : editable);
        XmlHelper.writeString(el, "receipt_state", receiptState == null || receiptState.isEmpty() ? null : receiptState);
        XmlHelper.writeString(el, "pending_receipt", pendingReceipt == null || pendingReceipt.isEmpty() ? null : pendingReceipt);
        XmlHelper.writeString(el, "enclosed", enclosed == null || enclosed.isEmpty() ? null : enclosed);
        XmlHelper.writeString(el, "color", color);
        XmlHelper.writeMultiLang(el, "name", name);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.deliveryNote = XmlHelper.readString(el, "delivery_note");
        this.editable = XmlHelper.readString(el, "editable");
        this.receiptState = XmlHelper.readString(el, "receipt_state");
        this.pendingReceipt = XmlHelper.readString(el, "pending_receipt");
        this.enclosed = XmlHelper.readString(el, "enclosed");
        this.color = XmlHelper.readString(el, "color");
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
        if (name == null) throw new IllegalStateException("'name' is required");
    }

    public String getDeliveryNote() { return deliveryNote; }

    public void setDeliveryNote(String deliveryNote) { this.deliveryNote = deliveryNote; }

    public String getEditable() { return editable; }

    public void setEditable(String editable) { this.editable = editable; }

    public String getReceiptState() { return receiptState; }

    public void setReceiptState(String receiptState) { this.receiptState = receiptState; }

    public String getPendingReceipt() { return pendingReceipt; }

    public void setPendingReceipt(String pendingReceipt) { this.pendingReceipt = pendingReceipt; }

    public String getEnclosed() { return enclosed; }

    public void setEnclosed(String enclosed) { this.enclosed = enclosed; }

    public String getColor() { return color; }

    public void setColor(String color) { this.color = color; }

    public MultiLangField getName() { return name; }

    public void setName(MultiLangField name) { this.name = name; }

}
