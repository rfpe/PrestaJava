package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'order_cart_rules' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class OrderCartRule implements PSEntity {

    private Integer id;
    private Integer idOrder;
    private Integer idCartRule;
    private Integer idOrderInvoice;
    private String name;
    private String value;
    private String valueTaxExcl;
    private String freeShipping;
    private Boolean deleted;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_order",
            "id_cart_rule",
            "id_order_invoice",
            "name",
            "value",
            "value_tax_excl",
            "free_shipping",
            "deleted");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "order_cart_rules"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("order_cart_rule");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_order", idOrder);
        XmlHelper.writeInt(el, "id_cart_rule", idCartRule);
        XmlHelper.writeInt(el, "id_order_invoice", idOrderInvoice);
        XmlHelper.writeString(el, "name", name);
        XmlHelper.writeString(el, "value", value == null || value.isEmpty() ? null : value);
        XmlHelper.writeString(el, "value_tax_excl", valueTaxExcl == null || valueTaxExcl.isEmpty() ? null : valueTaxExcl);
        XmlHelper.writeString(el, "free_shipping", freeShipping == null || freeShipping.isEmpty() ? null : freeShipping);
        XmlHelper.writeBoolean(el, "deleted", deleted);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idOrder = XmlHelper.readInt(el, "id_order");
        this.idCartRule = XmlHelper.readInt(el, "id_cart_rule");
        this.idOrderInvoice = XmlHelper.readInt(el, "id_order_invoice");
        this.name = XmlHelper.readString(el, "name");
        this.value = XmlHelper.readString(el, "value");
        this.valueTaxExcl = XmlHelper.readString(el, "value_tax_excl");
        this.freeShipping = XmlHelper.readString(el, "free_shipping");
        this.deleted = XmlHelper.readBoolean(el, "deleted");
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
        if (idCartRule == null) throw new IllegalStateException("'id_cart_rule' is required");
        if (name == null) throw new IllegalStateException("'name' is required");
        if (value == null) throw new IllegalStateException("'value' is required");
        if (valueTaxExcl == null) throw new IllegalStateException("'value_tax_excl' is required");
    }

    public Integer getIdOrder() { return idOrder; }

    public void setIdOrder(Integer idOrder) { this.idOrder = idOrder; }

    public Integer getIdCartRule() { return idCartRule; }

    public void setIdCartRule(Integer idCartRule) { this.idCartRule = idCartRule; }

    public Integer getIdOrderInvoice() { return idOrderInvoice; }

    public void setIdOrderInvoice(Integer idOrderInvoice) { this.idOrderInvoice = idOrderInvoice; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getValue() { return value; }

    public void setValue(String value) { this.value = value; }

    public String getValueTaxExcl() { return valueTaxExcl; }

    public void setValueTaxExcl(String valueTaxExcl) { this.valueTaxExcl = valueTaxExcl; }

    public String getFreeShipping() { return freeShipping; }

    public void setFreeShipping(String freeShipping) { this.freeShipping = freeShipping; }

    public Boolean getDeleted() { return deleted; }

    public void setDeleted(Boolean deleted) { this.deleted = deleted; }

}
