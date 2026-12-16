package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'supply_order_details' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class SupplyOrderDetail implements PSEntity {

    private Integer id;
    private Integer idSupplyOrder;
    private Integer idProduct;
    private Integer idProductAttribute;
    private String reference;
    private String supplierReference;
    private String name;
    private String ean13;
    private String isbn;
    private String upc;
    private String mpn;
    private String exchangeRate;
    private String unitPriceTe;
    private String quantityExpected;
    private String quantityReceived;
    private String priceTe;
    private String discountRate;
    private String discountValueTe;
    private String priceWithDiscountTe;
    private String taxRate;
    private String taxValue;
    private String priceTi;
    private String taxValueWithOrderDiscount;
    private String priceWithOrderDiscountTe;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_supply_order",
            "id_product",
            "id_product_attribute",
            "reference",
            "supplier_reference",
            "name",
            "ean13",
            "isbn",
            "upc",
            "mpn",
            "exchange_rate",
            "unit_price_te",
            "quantity_expected",
            "quantity_received",
            "price_te",
            "discount_rate",
            "discount_value_te",
            "price_with_discount_te",
            "tax_rate",
            "tax_value",
            "price_ti",
            "tax_value_with_order_discount",
            "price_with_order_discount_te");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "supply_order_details"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("supply_order_detail");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_supply_order", idSupplyOrder);
        XmlHelper.writeInt(el, "id_product", idProduct);
        XmlHelper.writeInt(el, "id_product_attribute", idProductAttribute);
        XmlHelper.writeString(el, "reference", reference);
        XmlHelper.writeString(el, "supplier_reference", supplierReference);
        XmlHelper.writeString(el, "name", name);
        XmlHelper.writeString(el, "ean13", ean13);
        XmlHelper.writeString(el, "isbn", isbn);
        XmlHelper.writeString(el, "upc", upc);
        XmlHelper.writeString(el, "mpn", mpn);
        XmlHelper.writeString(el, "exchange_rate", exchangeRate == null || exchangeRate.isEmpty() ? null : exchangeRate);
        XmlHelper.writeString(el, "unit_price_te", unitPriceTe == null || unitPriceTe.isEmpty() ? null : unitPriceTe);
        XmlHelper.writeString(el, "quantity_expected", quantityExpected == null || quantityExpected.isEmpty() ? null : quantityExpected);
        XmlHelper.writeString(el, "quantity_received", quantityReceived == null || quantityReceived.isEmpty() ? null : quantityReceived);
        XmlHelper.writeString(el, "price_te", priceTe == null || priceTe.isEmpty() ? null : priceTe);
        XmlHelper.writeString(el, "discount_rate", discountRate == null || discountRate.isEmpty() ? null : discountRate);
        XmlHelper.writeString(el, "discount_value_te", discountValueTe == null || discountValueTe.isEmpty() ? null : discountValueTe);
        XmlHelper.writeString(el, "price_with_discount_te", priceWithDiscountTe == null || priceWithDiscountTe.isEmpty() ? null : priceWithDiscountTe);
        XmlHelper.writeString(el, "tax_rate", taxRate == null || taxRate.isEmpty() ? null : taxRate);
        XmlHelper.writeString(el, "tax_value", taxValue == null || taxValue.isEmpty() ? null : taxValue);
        XmlHelper.writeString(el, "price_ti", priceTi == null || priceTi.isEmpty() ? null : priceTi);
        XmlHelper.writeString(el, "tax_value_with_order_discount", taxValueWithOrderDiscount == null || taxValueWithOrderDiscount.isEmpty() ? null : taxValueWithOrderDiscount);
        XmlHelper.writeString(el, "price_with_order_discount_te", priceWithOrderDiscountTe == null || priceWithOrderDiscountTe.isEmpty() ? null : priceWithOrderDiscountTe);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idSupplyOrder = XmlHelper.readInt(el, "id_supply_order");
        this.idProduct = XmlHelper.readInt(el, "id_product");
        this.idProductAttribute = XmlHelper.readInt(el, "id_product_attribute");
        this.reference = XmlHelper.readString(el, "reference");
        this.supplierReference = XmlHelper.readString(el, "supplier_reference");
        this.name = XmlHelper.readString(el, "name");
        this.ean13 = XmlHelper.readString(el, "ean13");
        this.isbn = XmlHelper.readString(el, "isbn");
        this.upc = XmlHelper.readString(el, "upc");
        this.mpn = XmlHelper.readString(el, "mpn");
        this.exchangeRate = XmlHelper.readString(el, "exchange_rate");
        this.unitPriceTe = XmlHelper.readString(el, "unit_price_te");
        this.quantityExpected = XmlHelper.readString(el, "quantity_expected");
        this.quantityReceived = XmlHelper.readString(el, "quantity_received");
        this.priceTe = XmlHelper.readString(el, "price_te");
        this.discountRate = XmlHelper.readString(el, "discount_rate");
        this.discountValueTe = XmlHelper.readString(el, "discount_value_te");
        this.priceWithDiscountTe = XmlHelper.readString(el, "price_with_discount_te");
        this.taxRate = XmlHelper.readString(el, "tax_rate");
        this.taxValue = XmlHelper.readString(el, "tax_value");
        this.priceTi = XmlHelper.readString(el, "price_ti");
        this.taxValueWithOrderDiscount = XmlHelper.readString(el, "tax_value_with_order_discount");
        this.priceWithOrderDiscountTe = XmlHelper.readString(el, "price_with_order_discount_te");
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
        if (idSupplyOrder == null) throw new IllegalStateException("'id_supply_order' is required");
        if (idProduct == null) throw new IllegalStateException("'id_product' is required");
        if (idProductAttribute == null) throw new IllegalStateException("'id_product_attribute' is required");
        if (name == null) throw new IllegalStateException("'name' is required");
        if (exchangeRate == null) throw new IllegalStateException("'exchange_rate' is required");
        if (unitPriceTe == null) throw new IllegalStateException("'unit_price_te' is required");
        if (quantityExpected == null) throw new IllegalStateException("'quantity_expected' is required");
        if (priceTe == null) throw new IllegalStateException("'price_te' is required");
        if (discountRate == null) throw new IllegalStateException("'discount_rate' is required");
        if (discountValueTe == null) throw new IllegalStateException("'discount_value_te' is required");
        if (priceWithDiscountTe == null) throw new IllegalStateException("'price_with_discount_te' is required");
        if (taxRate == null) throw new IllegalStateException("'tax_rate' is required");
        if (taxValue == null) throw new IllegalStateException("'tax_value' is required");
        if (priceTi == null) throw new IllegalStateException("'price_ti' is required");
        if (taxValueWithOrderDiscount == null) throw new IllegalStateException("'tax_value_with_order_discount' is required");
        if (priceWithOrderDiscountTe == null) throw new IllegalStateException("'price_with_order_discount_te' is required");
    }

    public Integer getIdSupplyOrder() { return idSupplyOrder; }

    public void setIdSupplyOrder(Integer idSupplyOrder) { this.idSupplyOrder = idSupplyOrder; }

    public Integer getIdProduct() { return idProduct; }

    public void setIdProduct(Integer idProduct) { this.idProduct = idProduct; }

    public Integer getIdProductAttribute() { return idProductAttribute; }

    public void setIdProductAttribute(Integer idProductAttribute) { this.idProductAttribute = idProductAttribute; }

    public String getReference() { return reference; }

    public void setReference(String reference) { this.reference = reference; }

    public String getSupplierReference() { return supplierReference; }

    public void setSupplierReference(String supplierReference) { this.supplierReference = supplierReference; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getEan13() { return ean13; }

    public void setEan13(String ean13) { this.ean13 = ean13; }

    public String getIsbn() { return isbn; }

    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getUpc() { return upc; }

    public void setUpc(String upc) { this.upc = upc; }

    public String getMpn() { return mpn; }

    public void setMpn(String mpn) { this.mpn = mpn; }

    public String getExchangeRate() { return exchangeRate; }

    public void setExchangeRate(String exchangeRate) { this.exchangeRate = exchangeRate; }

    public String getUnitPriceTe() { return unitPriceTe; }

    public void setUnitPriceTe(String unitPriceTe) { this.unitPriceTe = unitPriceTe; }

    public String getQuantityExpected() { return quantityExpected; }

    public void setQuantityExpected(String quantityExpected) { this.quantityExpected = quantityExpected; }

    public String getQuantityReceived() { return quantityReceived; }

    public void setQuantityReceived(String quantityReceived) { this.quantityReceived = quantityReceived; }

    public String getPriceTe() { return priceTe; }

    public void setPriceTe(String priceTe) { this.priceTe = priceTe; }

    public String getDiscountRate() { return discountRate; }

    public void setDiscountRate(String discountRate) { this.discountRate = discountRate; }

    public String getDiscountValueTe() { return discountValueTe; }

    public void setDiscountValueTe(String discountValueTe) { this.discountValueTe = discountValueTe; }

    public String getPriceWithDiscountTe() { return priceWithDiscountTe; }

    public void setPriceWithDiscountTe(String priceWithDiscountTe) { this.priceWithDiscountTe = priceWithDiscountTe; }

    public String getTaxRate() { return taxRate; }

    public void setTaxRate(String taxRate) { this.taxRate = taxRate; }

    public String getTaxValue() { return taxValue; }

    public void setTaxValue(String taxValue) { this.taxValue = taxValue; }

    public String getPriceTi() { return priceTi; }

    public void setPriceTi(String priceTi) { this.priceTi = priceTi; }

    public String getTaxValueWithOrderDiscount() { return taxValueWithOrderDiscount; }

    public void setTaxValueWithOrderDiscount(String taxValueWithOrderDiscount) { this.taxValueWithOrderDiscount = taxValueWithOrderDiscount; }

    public String getPriceWithOrderDiscountTe() { return priceWithOrderDiscountTe; }

    public void setPriceWithOrderDiscountTe(String priceWithOrderDiscountTe) { this.priceWithOrderDiscountTe = priceWithOrderDiscountTe; }

}
