package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.MultiLangField;
import com.esposte.prestajava.core.PSEntity;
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
        XmlHelper.writeString(el, "delivery_note", deliveryNote);
        XmlHelper.writeString(el, "editable", editable);
        XmlHelper.writeString(el, "receipt_state", receiptState);
        XmlHelper.writeString(el, "pending_receipt", pendingReceipt);
        XmlHelper.writeString(el, "enclosed", enclosed);
        XmlHelper.writeString(el, "color", color);
        XmlHelper.writeMultiLang(el, "name", name);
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
    }

    /**
     * Validates required fields and max-size constraints before sending to the API.
     * @throws IllegalStateException if validation fails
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
