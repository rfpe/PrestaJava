package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'order_invoices' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class OrderInvoice implements PSEntity {

    private Integer id;
    private Integer idOrder;
    private String number;
    private String deliveryNumber;
    private java.time.LocalDate deliveryDate;
    private String totalDiscountTaxExcl;
    private String totalDiscountTaxIncl;
    private java.math.BigDecimal totalPaidTaxExcl;
    private java.math.BigDecimal totalPaidTaxIncl;
    private java.math.BigDecimal totalProducts;
    private java.math.BigDecimal totalProductsWt;
    private java.math.BigDecimal totalShippingTaxExcl;
    private java.math.BigDecimal totalShippingTaxIncl;
    private String shippingTaxComputationMethod;
    private java.math.BigDecimal totalWrappingTaxExcl;
    private java.math.BigDecimal totalWrappingTaxIncl;
    private String shopAddress;
    private String note;
    private java.time.LocalDateTime dateAdd;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_order",
            "number",
            "delivery_number",
            "delivery_date",
            "total_discount_tax_excl",
            "total_discount_tax_incl",
            "total_paid_tax_excl",
            "total_paid_tax_incl",
            "total_products",
            "total_products_wt",
            "total_shipping_tax_excl",
            "total_shipping_tax_incl",
            "shipping_tax_computation_method",
            "total_wrapping_tax_excl",
            "total_wrapping_tax_incl",
            "shop_address",
            "note",
            "date_add");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "order_invoices"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("order_invoice");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_order", idOrder);
        XmlHelper.writeString(el, "number", number == null || number.isEmpty() ? null : number);
        XmlHelper.writeString(el, "delivery_number", deliveryNumber == null || deliveryNumber.isEmpty() ? null : deliveryNumber);
        XmlHelper.writeString(el, "delivery_date", deliveryDate != null ? deliveryDate.toString() : null);
        XmlHelper.writeString(el, "total_discount_tax_excl", totalDiscountTaxExcl);
        XmlHelper.writeString(el, "total_discount_tax_incl", totalDiscountTaxIncl);
        XmlHelper.writeDecimal(el, "total_paid_tax_excl", totalPaidTaxExcl);
        XmlHelper.writeDecimal(el, "total_paid_tax_incl", totalPaidTaxIncl);
        XmlHelper.writeDecimal(el, "total_products", totalProducts);
        XmlHelper.writeDecimal(el, "total_products_wt", totalProductsWt);
        XmlHelper.writeDecimal(el, "total_shipping_tax_excl", totalShippingTaxExcl);
        XmlHelper.writeDecimal(el, "total_shipping_tax_incl", totalShippingTaxIncl);
        XmlHelper.writeString(el, "shipping_tax_computation_method", shippingTaxComputationMethod);
        XmlHelper.writeDecimal(el, "total_wrapping_tax_excl", totalWrappingTaxExcl);
        XmlHelper.writeDecimal(el, "total_wrapping_tax_incl", totalWrappingTaxIncl);
        XmlHelper.writeString(el, "shop_address", shopAddress);
        XmlHelper.writeString(el, "note", note);
        XmlHelper.writeString(el, "date_add", dateAdd != null ? dateAdd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idOrder = XmlHelper.readInt(el, "id_order");
        this.number = XmlHelper.readString(el, "number");
        this.deliveryNumber = XmlHelper.readString(el, "delivery_number");
        { String _v = XmlHelper.readString(el, "delivery_date"); this.deliveryDate = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDate.parse(_v) : null; }
        this.totalDiscountTaxExcl = XmlHelper.readString(el, "total_discount_tax_excl");
        this.totalDiscountTaxIncl = XmlHelper.readString(el, "total_discount_tax_incl");
        this.totalPaidTaxExcl = XmlHelper.readDecimal(el, "total_paid_tax_excl");
        this.totalPaidTaxIncl = XmlHelper.readDecimal(el, "total_paid_tax_incl");
        this.totalProducts = XmlHelper.readDecimal(el, "total_products");
        this.totalProductsWt = XmlHelper.readDecimal(el, "total_products_wt");
        this.totalShippingTaxExcl = XmlHelper.readDecimal(el, "total_shipping_tax_excl");
        this.totalShippingTaxIncl = XmlHelper.readDecimal(el, "total_shipping_tax_incl");
        this.shippingTaxComputationMethod = XmlHelper.readString(el, "shipping_tax_computation_method");
        this.totalWrappingTaxExcl = XmlHelper.readDecimal(el, "total_wrapping_tax_excl");
        this.totalWrappingTaxIncl = XmlHelper.readDecimal(el, "total_wrapping_tax_incl");
        this.shopAddress = XmlHelper.readString(el, "shop_address");
        this.note = XmlHelper.readString(el, "note");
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
        if (number == null) throw new IllegalStateException("'number' is required");
    }

    public Integer getIdOrder() { return idOrder; }

    public void setIdOrder(Integer idOrder) { this.idOrder = idOrder; }

    public String getNumber() { return number; }

    public void setNumber(String number) { this.number = number; }

    public String getDeliveryNumber() { return deliveryNumber; }

    public void setDeliveryNumber(String deliveryNumber) { this.deliveryNumber = deliveryNumber; }

    public java.time.LocalDate getDeliveryDate() { return deliveryDate; }

    public void setDeliveryDate(java.time.LocalDate deliveryDate) { this.deliveryDate = deliveryDate; }

    public String getTotalDiscountTaxExcl() { return totalDiscountTaxExcl; }

    public void setTotalDiscountTaxExcl(String totalDiscountTaxExcl) { this.totalDiscountTaxExcl = totalDiscountTaxExcl; }

    public String getTotalDiscountTaxIncl() { return totalDiscountTaxIncl; }

    public void setTotalDiscountTaxIncl(String totalDiscountTaxIncl) { this.totalDiscountTaxIncl = totalDiscountTaxIncl; }

    public java.math.BigDecimal getTotalPaidTaxExcl() { return totalPaidTaxExcl; }

    public void setTotalPaidTaxExcl(java.math.BigDecimal totalPaidTaxExcl) { this.totalPaidTaxExcl = totalPaidTaxExcl; }

    public java.math.BigDecimal getTotalPaidTaxIncl() { return totalPaidTaxIncl; }

    public void setTotalPaidTaxIncl(java.math.BigDecimal totalPaidTaxIncl) { this.totalPaidTaxIncl = totalPaidTaxIncl; }

    public java.math.BigDecimal getTotalProducts() { return totalProducts; }

    public void setTotalProducts(java.math.BigDecimal totalProducts) { this.totalProducts = totalProducts; }

    public java.math.BigDecimal getTotalProductsWt() { return totalProductsWt; }

    public void setTotalProductsWt(java.math.BigDecimal totalProductsWt) { this.totalProductsWt = totalProductsWt; }

    public java.math.BigDecimal getTotalShippingTaxExcl() { return totalShippingTaxExcl; }

    public void setTotalShippingTaxExcl(java.math.BigDecimal totalShippingTaxExcl) { this.totalShippingTaxExcl = totalShippingTaxExcl; }

    public java.math.BigDecimal getTotalShippingTaxIncl() { return totalShippingTaxIncl; }

    public void setTotalShippingTaxIncl(java.math.BigDecimal totalShippingTaxIncl) { this.totalShippingTaxIncl = totalShippingTaxIncl; }

    public String getShippingTaxComputationMethod() { return shippingTaxComputationMethod; }

    public void setShippingTaxComputationMethod(String shippingTaxComputationMethod) { this.shippingTaxComputationMethod = shippingTaxComputationMethod; }

    public java.math.BigDecimal getTotalWrappingTaxExcl() { return totalWrappingTaxExcl; }

    public void setTotalWrappingTaxExcl(java.math.BigDecimal totalWrappingTaxExcl) { this.totalWrappingTaxExcl = totalWrappingTaxExcl; }

    public java.math.BigDecimal getTotalWrappingTaxIncl() { return totalWrappingTaxIncl; }

    public void setTotalWrappingTaxIncl(java.math.BigDecimal totalWrappingTaxIncl) { this.totalWrappingTaxIncl = totalWrappingTaxIncl; }

    public String getShopAddress() { return shopAddress; }

    public void setShopAddress(String shopAddress) { this.shopAddress = shopAddress; }

    public String getNote() { return note; }

    public void setNote(String note) { this.note = note; }

    public java.time.LocalDateTime getDateAdd() { return dateAdd; }

    public void setDateAdd(java.time.LocalDateTime dateAdd) { this.dateAdd = dateAdd; }

}
