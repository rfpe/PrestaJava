package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'order_payments' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class OrderPayment implements PSEntity {

    private Integer id;
    private String orderReference;
    private Integer idCurrency;
    private String amount;
    private String paymentMethod;
    private java.math.BigDecimal conversionRate;
    private String transactionId;
    private String cardNumber;
    private String cardBrand;
    private String cardExpiration;
    private String cardHolder;
    private java.time.LocalDateTime dateAdd;
    private Integer idEmployee;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "order_reference",
            "id_currency",
            "amount",
            "payment_method",
            "conversion_rate",
            "transaction_id",
            "card_number",
            "card_brand",
            "card_expiration",
            "card_holder",
            "date_add",
            "id_employee");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "order_payments"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("order_payment");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeString(el, "order_reference", orderReference);
        XmlHelper.writeInt(el, "id_currency", idCurrency);
        XmlHelper.writeString(el, "amount", amount == null || amount.isEmpty() ? null : amount);
        XmlHelper.writeString(el, "payment_method", paymentMethod);
        XmlHelper.writeDecimal(el, "conversion_rate", conversionRate);
        XmlHelper.writeString(el, "transaction_id", transactionId);
        XmlHelper.writeString(el, "card_number", cardNumber);
        XmlHelper.writeString(el, "card_brand", cardBrand);
        XmlHelper.writeString(el, "card_expiration", cardExpiration);
        XmlHelper.writeString(el, "card_holder", cardHolder);
        XmlHelper.writeString(el, "date_add", dateAdd != null ? dateAdd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        XmlHelper.writeInt(el, "id_employee", idEmployee);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.orderReference = XmlHelper.readString(el, "order_reference");
        this.idCurrency = XmlHelper.readInt(el, "id_currency");
        this.amount = XmlHelper.readString(el, "amount");
        this.paymentMethod = XmlHelper.readString(el, "payment_method");
        this.conversionRate = XmlHelper.readDecimal(el, "conversion_rate");
        this.transactionId = XmlHelper.readString(el, "transaction_id");
        this.cardNumber = XmlHelper.readString(el, "card_number");
        this.cardBrand = XmlHelper.readString(el, "card_brand");
        this.cardExpiration = XmlHelper.readString(el, "card_expiration");
        this.cardHolder = XmlHelper.readString(el, "card_holder");
        { String _v = XmlHelper.readString(el, "date_add"); this.dateAdd = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDateTime.parse(_v.replace(" ", "T")) : null; }
        this.idEmployee = XmlHelper.readInt(el, "id_employee");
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
        if (idCurrency == null) throw new IllegalStateException("'id_currency' is required");
        if (amount == null) throw new IllegalStateException("'amount' is required");
    }

    public String getOrderReference() { return orderReference; }

    public void setOrderReference(String orderReference) { this.orderReference = orderReference; }

    public Integer getIdCurrency() { return idCurrency; }

    public void setIdCurrency(Integer idCurrency) { this.idCurrency = idCurrency; }

    public String getAmount() { return amount; }

    public void setAmount(String amount) { this.amount = amount; }

    public String getPaymentMethod() { return paymentMethod; }

    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public java.math.BigDecimal getConversionRate() { return conversionRate; }

    public void setConversionRate(java.math.BigDecimal conversionRate) { this.conversionRate = conversionRate; }

    public String getTransactionId() { return transactionId; }

    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }

    public String getCardNumber() { return cardNumber; }

    public void setCardNumber(String cardNumber) { this.cardNumber = cardNumber; }

    public String getCardBrand() { return cardBrand; }

    public void setCardBrand(String cardBrand) { this.cardBrand = cardBrand; }

    public String getCardExpiration() { return cardExpiration; }

    public void setCardExpiration(String cardExpiration) { this.cardExpiration = cardExpiration; }

    public String getCardHolder() { return cardHolder; }

    public void setCardHolder(String cardHolder) { this.cardHolder = cardHolder; }

    public java.time.LocalDateTime getDateAdd() { return dateAdd; }

    public void setDateAdd(java.time.LocalDateTime dateAdd) { this.dateAdd = dateAdd; }

    public Integer getIdEmployee() { return idEmployee; }

    public void setIdEmployee(Integer idEmployee) { this.idEmployee = idEmployee; }

}
