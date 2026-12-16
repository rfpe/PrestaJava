package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'order_slip' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class OrderSlip implements PSEntity {

    private Integer id;
    private Integer idCustomer;
    private Integer idOrder;
    private java.math.BigDecimal conversionRate;
    private String totalProductsTaxExcl;
    private String totalProductsTaxIncl;
    private java.math.BigDecimal totalShippingTaxExcl;
    private java.math.BigDecimal totalShippingTaxIncl;
    private String amount;
    private String shippingCost;
    private String shippingCostAmount;
    private String partial;
    private java.time.LocalDateTime dateAdd;
    private java.time.LocalDateTime dateUpd;
    private String orderSlipType;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_customer",
            "id_order",
            "conversion_rate",
            "total_products_tax_excl",
            "total_products_tax_incl",
            "total_shipping_tax_excl",
            "total_shipping_tax_incl",
            "amount",
            "shipping_cost",
            "shipping_cost_amount",
            "partial",
            "date_add",
            "date_upd",
            "order_slip_type");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "order_slip"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("order_slip");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_customer", idCustomer);
        XmlHelper.writeInt(el, "id_order", idOrder);
        XmlHelper.writeDecimal(el, "conversion_rate", conversionRate);
        XmlHelper.writeString(el, "total_products_tax_excl", totalProductsTaxExcl == null || totalProductsTaxExcl.isEmpty() ? null : totalProductsTaxExcl);
        XmlHelper.writeString(el, "total_products_tax_incl", totalProductsTaxIncl == null || totalProductsTaxIncl.isEmpty() ? null : totalProductsTaxIncl);
        XmlHelper.writeDecimal(el, "total_shipping_tax_excl", totalShippingTaxExcl);
        XmlHelper.writeDecimal(el, "total_shipping_tax_incl", totalShippingTaxIncl);
        XmlHelper.writeString(el, "amount", amount == null || amount.isEmpty() ? null : amount);
        XmlHelper.writeString(el, "shipping_cost", shippingCost);
        XmlHelper.writeString(el, "shipping_cost_amount", shippingCostAmount == null || shippingCostAmount.isEmpty() ? null : shippingCostAmount);
        XmlHelper.writeString(el, "partial", partial);
        XmlHelper.writeString(el, "date_add", dateAdd != null ? dateAdd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        XmlHelper.writeString(el, "date_upd", dateUpd != null ? dateUpd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        XmlHelper.writeString(el, "order_slip_type", orderSlipType == null || orderSlipType.isEmpty() ? null : orderSlipType);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idCustomer = XmlHelper.readInt(el, "id_customer");
        this.idOrder = XmlHelper.readInt(el, "id_order");
        this.conversionRate = XmlHelper.readDecimal(el, "conversion_rate");
        this.totalProductsTaxExcl = XmlHelper.readString(el, "total_products_tax_excl");
        this.totalProductsTaxIncl = XmlHelper.readString(el, "total_products_tax_incl");
        this.totalShippingTaxExcl = XmlHelper.readDecimal(el, "total_shipping_tax_excl");
        this.totalShippingTaxIncl = XmlHelper.readDecimal(el, "total_shipping_tax_incl");
        this.amount = XmlHelper.readString(el, "amount");
        this.shippingCost = XmlHelper.readString(el, "shipping_cost");
        this.shippingCostAmount = XmlHelper.readString(el, "shipping_cost_amount");
        this.partial = XmlHelper.readString(el, "partial");
        { String _v = XmlHelper.readString(el, "date_add"); this.dateAdd = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDateTime.parse(_v.replace(" ", "T")) : null; }
        { String _v = XmlHelper.readString(el, "date_upd"); this.dateUpd = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDateTime.parse(_v.replace(" ", "T")) : null; }
        this.orderSlipType = XmlHelper.readString(el, "order_slip_type");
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
        if (idCustomer == null) throw new IllegalStateException("'id_customer' is required");
        if (idOrder == null) throw new IllegalStateException("'id_order' is required");
        if (conversionRate == null) throw new IllegalStateException("'conversion_rate' is required");
        if (totalProductsTaxExcl == null) throw new IllegalStateException("'total_products_tax_excl' is required");
        if (totalProductsTaxIncl == null) throw new IllegalStateException("'total_products_tax_incl' is required");
        if (totalShippingTaxExcl == null) throw new IllegalStateException("'total_shipping_tax_excl' is required");
        if (totalShippingTaxIncl == null) throw new IllegalStateException("'total_shipping_tax_incl' is required");
    }

    public Integer getIdCustomer() { return idCustomer; }

    public void setIdCustomer(Integer idCustomer) { this.idCustomer = idCustomer; }

    public Integer getIdOrder() { return idOrder; }

    public void setIdOrder(Integer idOrder) { this.idOrder = idOrder; }

    public java.math.BigDecimal getConversionRate() { return conversionRate; }

    public void setConversionRate(java.math.BigDecimal conversionRate) { this.conversionRate = conversionRate; }

    public String getTotalProductsTaxExcl() { return totalProductsTaxExcl; }

    public void setTotalProductsTaxExcl(String totalProductsTaxExcl) { this.totalProductsTaxExcl = totalProductsTaxExcl; }

    public String getTotalProductsTaxIncl() { return totalProductsTaxIncl; }

    public void setTotalProductsTaxIncl(String totalProductsTaxIncl) { this.totalProductsTaxIncl = totalProductsTaxIncl; }

    public java.math.BigDecimal getTotalShippingTaxExcl() { return totalShippingTaxExcl; }

    public void setTotalShippingTaxExcl(java.math.BigDecimal totalShippingTaxExcl) { this.totalShippingTaxExcl = totalShippingTaxExcl; }

    public java.math.BigDecimal getTotalShippingTaxIncl() { return totalShippingTaxIncl; }

    public void setTotalShippingTaxIncl(java.math.BigDecimal totalShippingTaxIncl) { this.totalShippingTaxIncl = totalShippingTaxIncl; }

    public String getAmount() { return amount; }

    public void setAmount(String amount) { this.amount = amount; }

    public String getShippingCost() { return shippingCost; }

    public void setShippingCost(String shippingCost) { this.shippingCost = shippingCost; }

    public String getShippingCostAmount() { return shippingCostAmount; }

    public void setShippingCostAmount(String shippingCostAmount) { this.shippingCostAmount = shippingCostAmount; }

    public String getPartial() { return partial; }

    public void setPartial(String partial) { this.partial = partial; }

    public java.time.LocalDateTime getDateAdd() { return dateAdd; }

    public void setDateAdd(java.time.LocalDateTime dateAdd) { this.dateAdd = dateAdd; }

    public java.time.LocalDateTime getDateUpd() { return dateUpd; }

    public void setDateUpd(java.time.LocalDateTime dateUpd) { this.dateUpd = dateUpd; }

    public String getOrderSlipType() { return orderSlipType; }

    public void setOrderSlipType(String orderSlipType) { this.orderSlipType = orderSlipType; }

}
