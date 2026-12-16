package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.MultiLangField;
import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'order_states' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class OrderState implements PSEntity {

    private Integer id;
    private String unremovable;
    private String delivery;
    private String hidden;
    private String sendEmail;
    private String moduleName;
    private String invoice;
    private String color;
    private String logable;
    private String shipped;
    private String paid;
    private String pdfDelivery;
    private String pdfInvoice;
    private Boolean deleted;
    private MultiLangField name;
    private MultiLangField template;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "unremovable",
            "delivery",
            "hidden",
            "send_email",
            "module_name",
            "invoice",
            "color",
            "logable",
            "shipped",
            "paid",
            "pdf_delivery",
            "pdf_invoice",
            "deleted",
            "name",
            "template");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "order_states"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("order_state");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeString(el, "unremovable", unremovable == null || unremovable.isEmpty() ? null : unremovable);
        XmlHelper.writeString(el, "delivery", delivery == null || delivery.isEmpty() ? null : delivery);
        XmlHelper.writeString(el, "hidden", hidden == null || hidden.isEmpty() ? null : hidden);
        XmlHelper.writeString(el, "send_email", sendEmail == null || sendEmail.isEmpty() ? null : sendEmail);
        XmlHelper.writeString(el, "module_name", moduleName);
        XmlHelper.writeString(el, "invoice", invoice == null || invoice.isEmpty() ? null : invoice);
        XmlHelper.writeString(el, "color", color);
        XmlHelper.writeString(el, "logable", logable == null || logable.isEmpty() ? null : logable);
        XmlHelper.writeString(el, "shipped", shipped == null || shipped.isEmpty() ? null : shipped);
        XmlHelper.writeString(el, "paid", paid == null || paid.isEmpty() ? null : paid);
        XmlHelper.writeString(el, "pdf_delivery", pdfDelivery == null || pdfDelivery.isEmpty() ? null : pdfDelivery);
        XmlHelper.writeString(el, "pdf_invoice", pdfInvoice == null || pdfInvoice.isEmpty() ? null : pdfInvoice);
        XmlHelper.writeBoolean(el, "deleted", deleted);
        XmlHelper.writeMultiLang(el, "name", name);
        XmlHelper.writeMultiLang(el, "template", template);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.unremovable = XmlHelper.readString(el, "unremovable");
        this.delivery = XmlHelper.readString(el, "delivery");
        this.hidden = XmlHelper.readString(el, "hidden");
        this.sendEmail = XmlHelper.readString(el, "send_email");
        this.moduleName = XmlHelper.readString(el, "module_name");
        this.invoice = XmlHelper.readString(el, "invoice");
        this.color = XmlHelper.readString(el, "color");
        this.logable = XmlHelper.readString(el, "logable");
        this.shipped = XmlHelper.readString(el, "shipped");
        this.paid = XmlHelper.readString(el, "paid");
        this.pdfDelivery = XmlHelper.readString(el, "pdf_delivery");
        this.pdfInvoice = XmlHelper.readString(el, "pdf_invoice");
        this.deleted = XmlHelper.readBoolean(el, "deleted");
        this.name = XmlHelper.readMultiLang(el, "name");
        this.template = XmlHelper.readMultiLang(el, "template");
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

    public String getUnremovable() { return unremovable; }

    public void setUnremovable(String unremovable) { this.unremovable = unremovable; }

    public String getDelivery() { return delivery; }

    public void setDelivery(String delivery) { this.delivery = delivery; }

    public String getHidden() { return hidden; }

    public void setHidden(String hidden) { this.hidden = hidden; }

    public String getSendEmail() { return sendEmail; }

    public void setSendEmail(String sendEmail) { this.sendEmail = sendEmail; }

    public String getModuleName() { return moduleName; }

    public void setModuleName(String moduleName) { this.moduleName = moduleName; }

    public String getInvoice() { return invoice; }

    public void setInvoice(String invoice) { this.invoice = invoice; }

    public String getColor() { return color; }

    public void setColor(String color) { this.color = color; }

    public String getLogable() { return logable; }

    public void setLogable(String logable) { this.logable = logable; }

    public String getShipped() { return shipped; }

    public void setShipped(String shipped) { this.shipped = shipped; }

    public String getPaid() { return paid; }

    public void setPaid(String paid) { this.paid = paid; }

    public String getPdfDelivery() { return pdfDelivery; }

    public void setPdfDelivery(String pdfDelivery) { this.pdfDelivery = pdfDelivery; }

    public String getPdfInvoice() { return pdfInvoice; }

    public void setPdfInvoice(String pdfInvoice) { this.pdfInvoice = pdfInvoice; }

    public Boolean getDeleted() { return deleted; }

    public void setDeleted(Boolean deleted) { this.deleted = deleted; }

    public MultiLangField getName() { return name; }

    public void setName(MultiLangField name) { this.name = name; }

    public MultiLangField getTemplate() { return template; }

    public void setTemplate(MultiLangField template) { this.template = template; }

}
