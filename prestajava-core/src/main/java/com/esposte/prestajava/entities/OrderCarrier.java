package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'order_carriers' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class OrderCarrier implements PSEntity {

    private Integer id;
    private Integer idOrder;
    private Integer idCarrier;
    private Integer idOrderInvoice;
    private java.math.BigDecimal weight;
    private String shippingCostTaxExcl;
    private String shippingCostTaxIncl;
    private String trackingNumber;
    private java.time.LocalDateTime dateAdd;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_order",
            "id_carrier",
            "id_order_invoice",
            "weight",
            "shipping_cost_tax_excl",
            "shipping_cost_tax_incl",
            "tracking_number",
            "date_add");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "order_carriers"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("order_carrier");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_order", idOrder);
        XmlHelper.writeInt(el, "id_carrier", idCarrier);
        XmlHelper.writeInt(el, "id_order_invoice", idOrderInvoice);
        XmlHelper.writeDecimal(el, "weight", weight);
        XmlHelper.writeString(el, "shipping_cost_tax_excl", shippingCostTaxExcl == null || shippingCostTaxExcl.isEmpty() ? null : shippingCostTaxExcl);
        XmlHelper.writeString(el, "shipping_cost_tax_incl", shippingCostTaxIncl == null || shippingCostTaxIncl.isEmpty() ? null : shippingCostTaxIncl);
        XmlHelper.writeString(el, "tracking_number", trackingNumber);
        XmlHelper.writeString(el, "date_add", dateAdd != null ? dateAdd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idOrder = XmlHelper.readInt(el, "id_order");
        this.idCarrier = XmlHelper.readInt(el, "id_carrier");
        this.idOrderInvoice = XmlHelper.readInt(el, "id_order_invoice");
        this.weight = XmlHelper.readDecimal(el, "weight");
        this.shippingCostTaxExcl = XmlHelper.readString(el, "shipping_cost_tax_excl");
        this.shippingCostTaxIncl = XmlHelper.readString(el, "shipping_cost_tax_incl");
        this.trackingNumber = XmlHelper.readString(el, "tracking_number");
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
        if (idOrder == null) throw new IllegalStateException("'id_order' is required");
        if (idCarrier == null) throw new IllegalStateException("'id_carrier' is required");
    }

    public Integer getIdOrder() { return idOrder; }

    public void setIdOrder(Integer idOrder) { this.idOrder = idOrder; }

    public Integer getIdCarrier() { return idCarrier; }

    public void setIdCarrier(Integer idCarrier) { this.idCarrier = idCarrier; }

    public Integer getIdOrderInvoice() { return idOrderInvoice; }

    public void setIdOrderInvoice(Integer idOrderInvoice) { this.idOrderInvoice = idOrderInvoice; }

    public java.math.BigDecimal getWeight() { return weight; }

    public void setWeight(java.math.BigDecimal weight) { this.weight = weight; }

    public String getShippingCostTaxExcl() { return shippingCostTaxExcl; }

    public void setShippingCostTaxExcl(String shippingCostTaxExcl) { this.shippingCostTaxExcl = shippingCostTaxExcl; }

    public String getShippingCostTaxIncl() { return shippingCostTaxIncl; }

    public void setShippingCostTaxIncl(String shippingCostTaxIncl) { this.shippingCostTaxIncl = shippingCostTaxIncl; }

    public String getTrackingNumber() { return trackingNumber; }

    public void setTrackingNumber(String trackingNumber) { this.trackingNumber = trackingNumber; }

    public java.time.LocalDateTime getDateAdd() { return dateAdd; }

    public void setDateAdd(java.time.LocalDateTime dateAdd) { this.dateAdd = dateAdd; }

}
