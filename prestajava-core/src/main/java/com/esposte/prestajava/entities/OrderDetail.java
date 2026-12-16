package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'order_details' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class OrderDetail implements PSEntity {

    private Integer id;
    private Integer idOrder;
    private String productId;
    private String productAttributeId;
    private String productQuantityReinjected;
    private String groupReduction;
    private String discountQuantityApplied;
    private String downloadHash;
    private String downloadDeadline;
    private Integer idOrderInvoice;
    private Integer idWarehouse;
    private Integer idShop;
    private Integer idCustomization;
    private String productName;
    private String productQuantity;
    private String productQuantityInStock;
    private String productQuantityReturn;
    private String productQuantityRefunded;
    private String productPrice;
    private String reductionPercent;
    private String reductionAmount;
    private String reductionAmountTaxIncl;
    private String reductionAmountTaxExcl;
    private String productQuantityDiscount;
    private String productEan13;
    private String productIsbn;
    private String productUpc;
    private String productMpn;
    private String productReference;
    private String productSupplierReference;
    private String productWeight;
    private String taxComputationMethod;
    private Integer idTaxRulesGroup;
    private String ecotax;
    private String ecotaxTaxRate;
    private String downloadNb;
    private String unitPriceTaxIncl;
    private String unitPriceTaxExcl;
    private String totalPriceTaxIncl;
    private String totalPriceTaxExcl;
    private String totalShippingPriceTaxExcl;
    private String totalShippingPriceTaxIncl;
    private String purchaseSupplierPrice;
    private String originalProductPrice;
    private String originalWholesalePrice;
    private String totalRefundedTaxExcl;
    private String totalRefundedTaxIncl;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_order",
            "product_id",
            "product_attribute_id",
            "product_quantity_reinjected",
            "group_reduction",
            "discount_quantity_applied",
            "download_hash",
            "download_deadline",
            "id_order_invoice",
            "id_warehouse",
            "id_shop",
            "id_customization",
            "product_name",
            "product_quantity",
            "product_quantity_in_stock",
            "product_quantity_return",
            "product_quantity_refunded",
            "product_price",
            "reduction_percent",
            "reduction_amount",
            "reduction_amount_tax_incl",
            "reduction_amount_tax_excl",
            "product_quantity_discount",
            "product_ean13",
            "product_isbn",
            "product_upc",
            "product_mpn",
            "product_reference",
            "product_supplier_reference",
            "product_weight",
            "tax_computation_method",
            "id_tax_rules_group",
            "ecotax",
            "ecotax_tax_rate",
            "download_nb",
            "unit_price_tax_incl",
            "unit_price_tax_excl",
            "total_price_tax_incl",
            "total_price_tax_excl",
            "total_shipping_price_tax_excl",
            "total_shipping_price_tax_incl",
            "purchase_supplier_price",
            "original_product_price",
            "original_wholesale_price",
            "total_refunded_tax_excl",
            "total_refunded_tax_incl");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "order_details"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("order_detail");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_order", idOrder);
        XmlHelper.writeString(el, "product_id", productId == null || productId.isEmpty() ? null : productId);
        XmlHelper.writeString(el, "product_attribute_id", productAttributeId == null || productAttributeId.isEmpty() ? null : productAttributeId);
        XmlHelper.writeString(el, "product_quantity_reinjected", productQuantityReinjected == null || productQuantityReinjected.isEmpty() ? null : productQuantityReinjected);
        XmlHelper.writeString(el, "group_reduction", groupReduction == null || groupReduction.isEmpty() ? null : groupReduction);
        XmlHelper.writeString(el, "discount_quantity_applied", discountQuantityApplied == null || discountQuantityApplied.isEmpty() ? null : discountQuantityApplied);
        XmlHelper.writeString(el, "download_hash", downloadHash);
        XmlHelper.writeString(el, "download_deadline", downloadDeadline);
        XmlHelper.writeInt(el, "id_order_invoice", idOrderInvoice);
        XmlHelper.writeInt(el, "id_warehouse", idWarehouse);
        XmlHelper.writeInt(el, "id_shop", idShop);
        XmlHelper.writeInt(el, "id_customization", idCustomization);
        XmlHelper.writeString(el, "product_name", productName);
        XmlHelper.writeString(el, "product_quantity", productQuantity == null || productQuantity.isEmpty() ? null : productQuantity);
        XmlHelper.writeString(el, "product_quantity_in_stock", productQuantityInStock == null || productQuantityInStock.isEmpty() ? null : productQuantityInStock);
        XmlHelper.writeString(el, "product_quantity_return", productQuantityReturn == null || productQuantityReturn.isEmpty() ? null : productQuantityReturn);
        XmlHelper.writeString(el, "product_quantity_refunded", productQuantityRefunded == null || productQuantityRefunded.isEmpty() ? null : productQuantityRefunded);
        XmlHelper.writeString(el, "product_price", productPrice == null || productPrice.isEmpty() ? null : productPrice);
        XmlHelper.writeString(el, "reduction_percent", reductionPercent == null || reductionPercent.isEmpty() ? null : reductionPercent);
        XmlHelper.writeString(el, "reduction_amount", reductionAmount == null || reductionAmount.isEmpty() ? null : reductionAmount);
        XmlHelper.writeString(el, "reduction_amount_tax_incl", reductionAmountTaxIncl == null || reductionAmountTaxIncl.isEmpty() ? null : reductionAmountTaxIncl);
        XmlHelper.writeString(el, "reduction_amount_tax_excl", reductionAmountTaxExcl == null || reductionAmountTaxExcl.isEmpty() ? null : reductionAmountTaxExcl);
        XmlHelper.writeString(el, "product_quantity_discount", productQuantityDiscount == null || productQuantityDiscount.isEmpty() ? null : productQuantityDiscount);
        XmlHelper.writeString(el, "product_ean13", productEan13);
        XmlHelper.writeString(el, "product_isbn", productIsbn);
        XmlHelper.writeString(el, "product_upc", productUpc);
        XmlHelper.writeString(el, "product_mpn", productMpn);
        XmlHelper.writeString(el, "product_reference", productReference);
        XmlHelper.writeString(el, "product_supplier_reference", productSupplierReference);
        XmlHelper.writeString(el, "product_weight", productWeight == null || productWeight.isEmpty() ? null : productWeight);
        XmlHelper.writeString(el, "tax_computation_method", taxComputationMethod == null || taxComputationMethod.isEmpty() ? null : taxComputationMethod);
        XmlHelper.writeInt(el, "id_tax_rules_group", idTaxRulesGroup);
        XmlHelper.writeString(el, "ecotax", ecotax == null || ecotax.isEmpty() ? null : ecotax);
        XmlHelper.writeString(el, "ecotax_tax_rate", ecotaxTaxRate == null || ecotaxTaxRate.isEmpty() ? null : ecotaxTaxRate);
        XmlHelper.writeString(el, "download_nb", downloadNb == null || downloadNb.isEmpty() ? null : downloadNb);
        XmlHelper.writeString(el, "unit_price_tax_incl", unitPriceTaxIncl == null || unitPriceTaxIncl.isEmpty() ? null : unitPriceTaxIncl);
        XmlHelper.writeString(el, "unit_price_tax_excl", unitPriceTaxExcl == null || unitPriceTaxExcl.isEmpty() ? null : unitPriceTaxExcl);
        XmlHelper.writeString(el, "total_price_tax_incl", totalPriceTaxIncl == null || totalPriceTaxIncl.isEmpty() ? null : totalPriceTaxIncl);
        XmlHelper.writeString(el, "total_price_tax_excl", totalPriceTaxExcl == null || totalPriceTaxExcl.isEmpty() ? null : totalPriceTaxExcl);
        XmlHelper.writeString(el, "total_shipping_price_tax_excl", totalShippingPriceTaxExcl == null || totalShippingPriceTaxExcl.isEmpty() ? null : totalShippingPriceTaxExcl);
        XmlHelper.writeString(el, "total_shipping_price_tax_incl", totalShippingPriceTaxIncl == null || totalShippingPriceTaxIncl.isEmpty() ? null : totalShippingPriceTaxIncl);
        XmlHelper.writeString(el, "purchase_supplier_price", purchaseSupplierPrice == null || purchaseSupplierPrice.isEmpty() ? null : purchaseSupplierPrice);
        XmlHelper.writeString(el, "original_product_price", originalProductPrice == null || originalProductPrice.isEmpty() ? null : originalProductPrice);
        XmlHelper.writeString(el, "original_wholesale_price", originalWholesalePrice == null || originalWholesalePrice.isEmpty() ? null : originalWholesalePrice);
        XmlHelper.writeString(el, "total_refunded_tax_excl", totalRefundedTaxExcl == null || totalRefundedTaxExcl.isEmpty() ? null : totalRefundedTaxExcl);
        XmlHelper.writeString(el, "total_refunded_tax_incl", totalRefundedTaxIncl == null || totalRefundedTaxIncl.isEmpty() ? null : totalRefundedTaxIncl);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idOrder = XmlHelper.readInt(el, "id_order");
        this.productId = XmlHelper.readString(el, "product_id");
        this.productAttributeId = XmlHelper.readString(el, "product_attribute_id");
        this.productQuantityReinjected = XmlHelper.readString(el, "product_quantity_reinjected");
        this.groupReduction = XmlHelper.readString(el, "group_reduction");
        this.discountQuantityApplied = XmlHelper.readString(el, "discount_quantity_applied");
        this.downloadHash = XmlHelper.readString(el, "download_hash");
        this.downloadDeadline = XmlHelper.readString(el, "download_deadline");
        this.idOrderInvoice = XmlHelper.readInt(el, "id_order_invoice");
        this.idWarehouse = XmlHelper.readInt(el, "id_warehouse");
        this.idShop = XmlHelper.readInt(el, "id_shop");
        this.idCustomization = XmlHelper.readInt(el, "id_customization");
        this.productName = XmlHelper.readString(el, "product_name");
        this.productQuantity = XmlHelper.readString(el, "product_quantity");
        this.productQuantityInStock = XmlHelper.readString(el, "product_quantity_in_stock");
        this.productQuantityReturn = XmlHelper.readString(el, "product_quantity_return");
        this.productQuantityRefunded = XmlHelper.readString(el, "product_quantity_refunded");
        this.productPrice = XmlHelper.readString(el, "product_price");
        this.reductionPercent = XmlHelper.readString(el, "reduction_percent");
        this.reductionAmount = XmlHelper.readString(el, "reduction_amount");
        this.reductionAmountTaxIncl = XmlHelper.readString(el, "reduction_amount_tax_incl");
        this.reductionAmountTaxExcl = XmlHelper.readString(el, "reduction_amount_tax_excl");
        this.productQuantityDiscount = XmlHelper.readString(el, "product_quantity_discount");
        this.productEan13 = XmlHelper.readString(el, "product_ean13");
        this.productIsbn = XmlHelper.readString(el, "product_isbn");
        this.productUpc = XmlHelper.readString(el, "product_upc");
        this.productMpn = XmlHelper.readString(el, "product_mpn");
        this.productReference = XmlHelper.readString(el, "product_reference");
        this.productSupplierReference = XmlHelper.readString(el, "product_supplier_reference");
        this.productWeight = XmlHelper.readString(el, "product_weight");
        this.taxComputationMethod = XmlHelper.readString(el, "tax_computation_method");
        this.idTaxRulesGroup = XmlHelper.readInt(el, "id_tax_rules_group");
        this.ecotax = XmlHelper.readString(el, "ecotax");
        this.ecotaxTaxRate = XmlHelper.readString(el, "ecotax_tax_rate");
        this.downloadNb = XmlHelper.readString(el, "download_nb");
        this.unitPriceTaxIncl = XmlHelper.readString(el, "unit_price_tax_incl");
        this.unitPriceTaxExcl = XmlHelper.readString(el, "unit_price_tax_excl");
        this.totalPriceTaxIncl = XmlHelper.readString(el, "total_price_tax_incl");
        this.totalPriceTaxExcl = XmlHelper.readString(el, "total_price_tax_excl");
        this.totalShippingPriceTaxExcl = XmlHelper.readString(el, "total_shipping_price_tax_excl");
        this.totalShippingPriceTaxIncl = XmlHelper.readString(el, "total_shipping_price_tax_incl");
        this.purchaseSupplierPrice = XmlHelper.readString(el, "purchase_supplier_price");
        this.originalProductPrice = XmlHelper.readString(el, "original_product_price");
        this.originalWholesalePrice = XmlHelper.readString(el, "original_wholesale_price");
        this.totalRefundedTaxExcl = XmlHelper.readString(el, "total_refunded_tax_excl");
        this.totalRefundedTaxIncl = XmlHelper.readString(el, "total_refunded_tax_incl");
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
        if (idWarehouse == null) throw new IllegalStateException("'id_warehouse' is required");
        if (idShop == null) throw new IllegalStateException("'id_shop' is required");
        if (productName == null) throw new IllegalStateException("'product_name' is required");
        if (productQuantity == null) throw new IllegalStateException("'product_quantity' is required");
        if (productPrice == null) throw new IllegalStateException("'product_price' is required");
    }

    public Integer getIdOrder() { return idOrder; }

    public void setIdOrder(Integer idOrder) { this.idOrder = idOrder; }

    public String getProductId() { return productId; }

    public void setProductId(String productId) { this.productId = productId; }

    public String getProductAttributeId() { return productAttributeId; }

    public void setProductAttributeId(String productAttributeId) { this.productAttributeId = productAttributeId; }

    public String getProductQuantityReinjected() { return productQuantityReinjected; }

    public void setProductQuantityReinjected(String productQuantityReinjected) { this.productQuantityReinjected = productQuantityReinjected; }

    public String getGroupReduction() { return groupReduction; }

    public void setGroupReduction(String groupReduction) { this.groupReduction = groupReduction; }

    public String getDiscountQuantityApplied() { return discountQuantityApplied; }

    public void setDiscountQuantityApplied(String discountQuantityApplied) { this.discountQuantityApplied = discountQuantityApplied; }

    public String getDownloadHash() { return downloadHash; }

    public void setDownloadHash(String downloadHash) { this.downloadHash = downloadHash; }

    public String getDownloadDeadline() { return downloadDeadline; }

    public void setDownloadDeadline(String downloadDeadline) { this.downloadDeadline = downloadDeadline; }

    public Integer getIdOrderInvoice() { return idOrderInvoice; }

    public void setIdOrderInvoice(Integer idOrderInvoice) { this.idOrderInvoice = idOrderInvoice; }

    public Integer getIdWarehouse() { return idWarehouse; }

    public void setIdWarehouse(Integer idWarehouse) { this.idWarehouse = idWarehouse; }

    public Integer getIdShop() { return idShop; }

    public void setIdShop(Integer idShop) { this.idShop = idShop; }

    public Integer getIdCustomization() { return idCustomization; }

    public void setIdCustomization(Integer idCustomization) { this.idCustomization = idCustomization; }

    public String getProductName() { return productName; }

    public void setProductName(String productName) { this.productName = productName; }

    public String getProductQuantity() { return productQuantity; }

    public void setProductQuantity(String productQuantity) { this.productQuantity = productQuantity; }

    public String getProductQuantityInStock() { return productQuantityInStock; }

    public void setProductQuantityInStock(String productQuantityInStock) { this.productQuantityInStock = productQuantityInStock; }

    public String getProductQuantityReturn() { return productQuantityReturn; }

    public void setProductQuantityReturn(String productQuantityReturn) { this.productQuantityReturn = productQuantityReturn; }

    public String getProductQuantityRefunded() { return productQuantityRefunded; }

    public void setProductQuantityRefunded(String productQuantityRefunded) { this.productQuantityRefunded = productQuantityRefunded; }

    public String getProductPrice() { return productPrice; }

    public void setProductPrice(String productPrice) { this.productPrice = productPrice; }

    public String getReductionPercent() { return reductionPercent; }

    public void setReductionPercent(String reductionPercent) { this.reductionPercent = reductionPercent; }

    public String getReductionAmount() { return reductionAmount; }

    public void setReductionAmount(String reductionAmount) { this.reductionAmount = reductionAmount; }

    public String getReductionAmountTaxIncl() { return reductionAmountTaxIncl; }

    public void setReductionAmountTaxIncl(String reductionAmountTaxIncl) { this.reductionAmountTaxIncl = reductionAmountTaxIncl; }

    public String getReductionAmountTaxExcl() { return reductionAmountTaxExcl; }

    public void setReductionAmountTaxExcl(String reductionAmountTaxExcl) { this.reductionAmountTaxExcl = reductionAmountTaxExcl; }

    public String getProductQuantityDiscount() { return productQuantityDiscount; }

    public void setProductQuantityDiscount(String productQuantityDiscount) { this.productQuantityDiscount = productQuantityDiscount; }

    public String getProductEan13() { return productEan13; }

    public void setProductEan13(String productEan13) { this.productEan13 = productEan13; }

    public String getProductIsbn() { return productIsbn; }

    public void setProductIsbn(String productIsbn) { this.productIsbn = productIsbn; }

    public String getProductUpc() { return productUpc; }

    public void setProductUpc(String productUpc) { this.productUpc = productUpc; }

    public String getProductMpn() { return productMpn; }

    public void setProductMpn(String productMpn) { this.productMpn = productMpn; }

    public String getProductReference() { return productReference; }

    public void setProductReference(String productReference) { this.productReference = productReference; }

    public String getProductSupplierReference() { return productSupplierReference; }

    public void setProductSupplierReference(String productSupplierReference) { this.productSupplierReference = productSupplierReference; }

    public String getProductWeight() { return productWeight; }

    public void setProductWeight(String productWeight) { this.productWeight = productWeight; }

    public String getTaxComputationMethod() { return taxComputationMethod; }

    public void setTaxComputationMethod(String taxComputationMethod) { this.taxComputationMethod = taxComputationMethod; }

    public Integer getIdTaxRulesGroup() { return idTaxRulesGroup; }

    public void setIdTaxRulesGroup(Integer idTaxRulesGroup) { this.idTaxRulesGroup = idTaxRulesGroup; }

    public String getEcotax() { return ecotax; }

    public void setEcotax(String ecotax) { this.ecotax = ecotax; }

    public String getEcotaxTaxRate() { return ecotaxTaxRate; }

    public void setEcotaxTaxRate(String ecotaxTaxRate) { this.ecotaxTaxRate = ecotaxTaxRate; }

    public String getDownloadNb() { return downloadNb; }

    public void setDownloadNb(String downloadNb) { this.downloadNb = downloadNb; }

    public String getUnitPriceTaxIncl() { return unitPriceTaxIncl; }

    public void setUnitPriceTaxIncl(String unitPriceTaxIncl) { this.unitPriceTaxIncl = unitPriceTaxIncl; }

    public String getUnitPriceTaxExcl() { return unitPriceTaxExcl; }

    public void setUnitPriceTaxExcl(String unitPriceTaxExcl) { this.unitPriceTaxExcl = unitPriceTaxExcl; }

    public String getTotalPriceTaxIncl() { return totalPriceTaxIncl; }

    public void setTotalPriceTaxIncl(String totalPriceTaxIncl) { this.totalPriceTaxIncl = totalPriceTaxIncl; }

    public String getTotalPriceTaxExcl() { return totalPriceTaxExcl; }

    public void setTotalPriceTaxExcl(String totalPriceTaxExcl) { this.totalPriceTaxExcl = totalPriceTaxExcl; }

    public String getTotalShippingPriceTaxExcl() { return totalShippingPriceTaxExcl; }

    public void setTotalShippingPriceTaxExcl(String totalShippingPriceTaxExcl) { this.totalShippingPriceTaxExcl = totalShippingPriceTaxExcl; }

    public String getTotalShippingPriceTaxIncl() { return totalShippingPriceTaxIncl; }

    public void setTotalShippingPriceTaxIncl(String totalShippingPriceTaxIncl) { this.totalShippingPriceTaxIncl = totalShippingPriceTaxIncl; }

    public String getPurchaseSupplierPrice() { return purchaseSupplierPrice; }

    public void setPurchaseSupplierPrice(String purchaseSupplierPrice) { this.purchaseSupplierPrice = purchaseSupplierPrice; }

    public String getOriginalProductPrice() { return originalProductPrice; }

    public void setOriginalProductPrice(String originalProductPrice) { this.originalProductPrice = originalProductPrice; }

    public String getOriginalWholesalePrice() { return originalWholesalePrice; }

    public void setOriginalWholesalePrice(String originalWholesalePrice) { this.originalWholesalePrice = originalWholesalePrice; }

    public String getTotalRefundedTaxExcl() { return totalRefundedTaxExcl; }

    public void setTotalRefundedTaxExcl(String totalRefundedTaxExcl) { this.totalRefundedTaxExcl = totalRefundedTaxExcl; }

    public String getTotalRefundedTaxIncl() { return totalRefundedTaxIncl; }

    public void setTotalRefundedTaxIncl(String totalRefundedTaxIncl) { this.totalRefundedTaxIncl = totalRefundedTaxIncl; }

}
