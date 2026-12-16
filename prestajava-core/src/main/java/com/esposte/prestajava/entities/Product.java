package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.MultiLangField;
import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'products' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class Product implements PSEntity {

    private Integer id;
    private Integer idManufacturer;
    private Integer idSupplier;
    private Integer idCategoryDefault;
    private String psNew;
    private String cacheDefaultAttribute;
    private Integer idDefaultImage;
    private Integer idDefaultCombination;
    private Integer idTaxRulesGroup;
    private String positionInCategory;
    private String manufacturerName;
    private String quantity;
    private String type;
    private Integer idShopDefault;
    private String reference;
    private String supplierReference;
    private String location;
    private java.math.BigDecimal width;
    private java.math.BigDecimal height;
    private java.math.BigDecimal depth;
    private java.math.BigDecimal weight;
    private String quantityDiscount;
    private String ean13;
    private String isbn;
    private String upc;
    private String mpn;
    private String cacheIsPack;
    private String cacheHasAttachments;
    private Boolean isVirtual;
    private String state;
    private String additionalDeliveryTimes;
    private MultiLangField deliveryInStock;
    private MultiLangField deliveryOutStock;
    private String productType;
    private Boolean onSale;
    private Boolean onlineOnly;
    private String ecotax;
    private String minimalQuantity;
    private String lowStockThreshold;
    private Boolean lowStockAlert;
    private java.math.BigDecimal price;
    private java.math.BigDecimal wholesalePrice;
    private String unity;
    private String unitPrice;
    private java.math.BigDecimal unitPriceRatio;
    private java.math.BigDecimal additionalShippingCost;
    private Boolean customizable;
    private String textFields;
    private String uploadableFiles;
    private Boolean active;
    private String redirectType;
    private Integer idTypeRedirected;
    private Boolean availableForOrder;
    private java.time.LocalDate availableDate;
    private Boolean showCondition;
    private String condition;
    private Boolean showPrice;
    private Boolean indexed;
    private String visibility;
    private Boolean advancedStockManagement;
    private java.time.LocalDateTime dateAdd;
    private java.time.LocalDateTime dateUpd;
    private String packStockType;
    private MultiLangField metaDescription;
    private MultiLangField metaKeywords;
    private MultiLangField metaTitle;
    private MultiLangField linkRewrite;
    private MultiLangField name;
    private MultiLangField description;
    private MultiLangField descriptionShort;
    private MultiLangField availableNow;
    private MultiLangField availableLater;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_manufacturer",
            "id_supplier",
            "id_category_default",
            "new",
            "cache_default_attribute",
            "id_default_image",
            "id_default_combination",
            "id_tax_rules_group",
            "position_in_category",
            "manufacturer_name",
            "quantity",
            "type",
            "id_shop_default",
            "reference",
            "supplier_reference",
            "location",
            "width",
            "height",
            "depth",
            "weight",
            "quantity_discount",
            "ean13",
            "isbn",
            "upc",
            "mpn",
            "cache_is_pack",
            "cache_has_attachments",
            "is_virtual",
            "state",
            "additional_delivery_times",
            "delivery_in_stock",
            "delivery_out_stock",
            "product_type",
            "on_sale",
            "online_only",
            "ecotax",
            "minimal_quantity",
            "low_stock_threshold",
            "low_stock_alert",
            "price",
            "wholesale_price",
            "unity",
            "unit_price",
            "unit_price_ratio",
            "additional_shipping_cost",
            "customizable",
            "text_fields",
            "uploadable_files",
            "active",
            "redirect_type",
            "id_type_redirected",
            "available_for_order",
            "available_date",
            "show_condition",
            "condition",
            "show_price",
            "indexed",
            "visibility",
            "advanced_stock_management",
            "date_add",
            "date_upd",
            "pack_stock_type",
            "meta_description",
            "meta_keywords",
            "meta_title",
            "link_rewrite",
            "name",
            "description",
            "description_short",
            "available_now",
            "available_later");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "products"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("product");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_manufacturer", idManufacturer);
        XmlHelper.writeInt(el, "id_supplier", idSupplier);
        XmlHelper.writeInt(el, "id_category_default", idCategoryDefault);
        XmlHelper.writeString(el, "cache_default_attribute", cacheDefaultAttribute);
        XmlHelper.writeInt(el, "id_default_image", idDefaultImage);
        XmlHelper.writeInt(el, "id_default_combination", idDefaultCombination);
        XmlHelper.writeInt(el, "id_tax_rules_group", idTaxRulesGroup);
        XmlHelper.writeString(el, "type", type);
        XmlHelper.writeInt(el, "id_shop_default", idShopDefault);
        XmlHelper.writeString(el, "reference", reference);
        XmlHelper.writeString(el, "supplier_reference", supplierReference);
        XmlHelper.writeString(el, "location", location);
        XmlHelper.writeDecimal(el, "width", width);
        XmlHelper.writeDecimal(el, "height", height);
        XmlHelper.writeDecimal(el, "depth", depth);
        XmlHelper.writeDecimal(el, "weight", weight);
        XmlHelper.writeString(el, "quantity_discount", quantityDiscount == null || quantityDiscount.isEmpty() ? null : quantityDiscount);
        XmlHelper.writeString(el, "ean13", ean13);
        XmlHelper.writeString(el, "isbn", isbn);
        XmlHelper.writeString(el, "upc", upc);
        XmlHelper.writeString(el, "mpn", mpn);
        XmlHelper.writeString(el, "cache_is_pack", cacheIsPack == null || cacheIsPack.isEmpty() ? null : cacheIsPack);
        XmlHelper.writeString(el, "cache_has_attachments", cacheHasAttachments == null || cacheHasAttachments.isEmpty() ? null : cacheHasAttachments);
        XmlHelper.writeBoolean(el, "is_virtual", isVirtual);
        XmlHelper.writeString(el, "state", state == null || state.isEmpty() ? null : state);
        XmlHelper.writeString(el, "additional_delivery_times", additionalDeliveryTimes == null || additionalDeliveryTimes.isEmpty() ? null : additionalDeliveryTimes);
        XmlHelper.writeMultiLang(el, "delivery_in_stock", deliveryInStock);
        XmlHelper.writeMultiLang(el, "delivery_out_stock", deliveryOutStock);
        XmlHelper.writeString(el, "product_type", productType);
        XmlHelper.writeBoolean(el, "on_sale", onSale);
        XmlHelper.writeBoolean(el, "online_only", onlineOnly);
        XmlHelper.writeString(el, "ecotax", ecotax == null || ecotax.isEmpty() ? null : ecotax);
        XmlHelper.writeString(el, "minimal_quantity", minimalQuantity == null || minimalQuantity.isEmpty() ? null : minimalQuantity);
        XmlHelper.writeString(el, "low_stock_threshold", lowStockThreshold == null || lowStockThreshold.isEmpty() ? null : lowStockThreshold);
        XmlHelper.writeBoolean(el, "low_stock_alert", lowStockAlert);
        XmlHelper.writeDecimal(el, "price", price);
        XmlHelper.writeDecimal(el, "wholesale_price", wholesalePrice);
        XmlHelper.writeString(el, "unity", unity);
        XmlHelper.writeString(el, "unit_price", unitPrice == null || unitPrice.isEmpty() ? null : unitPrice);
        XmlHelper.writeDecimal(el, "unit_price_ratio", unitPriceRatio);
        XmlHelper.writeDecimal(el, "additional_shipping_cost", additionalShippingCost);
        XmlHelper.writeBoolean(el, "customizable", customizable);
        XmlHelper.writeString(el, "text_fields", textFields == null || textFields.isEmpty() ? null : textFields);
        XmlHelper.writeString(el, "uploadable_files", uploadableFiles == null || uploadableFiles.isEmpty() ? null : uploadableFiles);
        XmlHelper.writeBoolean(el, "active", active);
        XmlHelper.writeString(el, "redirect_type", redirectType);
        XmlHelper.writeInt(el, "id_type_redirected", idTypeRedirected);
        XmlHelper.writeBoolean(el, "available_for_order", availableForOrder);
        XmlHelper.writeString(el, "available_date", availableDate != null ? availableDate.toString() : null);
        XmlHelper.writeBoolean(el, "show_condition", showCondition);
        XmlHelper.writeString(el, "condition", condition);
        XmlHelper.writeBoolean(el, "show_price", showPrice);
        XmlHelper.writeBoolean(el, "indexed", indexed);
        XmlHelper.writeString(el, "visibility", visibility);
        XmlHelper.writeBoolean(el, "advanced_stock_management", advancedStockManagement);
        XmlHelper.writeString(el, "date_add", dateAdd != null ? dateAdd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        XmlHelper.writeString(el, "date_upd", dateUpd != null ? dateUpd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        XmlHelper.writeString(el, "pack_stock_type", packStockType == null || packStockType.isEmpty() ? null : packStockType);
        XmlHelper.writeMultiLang(el, "meta_description", metaDescription);
        XmlHelper.writeMultiLang(el, "meta_keywords", metaKeywords);
        XmlHelper.writeMultiLang(el, "meta_title", metaTitle);
        XmlHelper.writeMultiLang(el, "link_rewrite", linkRewrite);
        XmlHelper.writeMultiLang(el, "name", name);
        XmlHelper.writeMultiLang(el, "description", description);
        XmlHelper.writeMultiLang(el, "description_short", descriptionShort);
        XmlHelper.writeMultiLang(el, "available_now", availableNow);
        XmlHelper.writeMultiLang(el, "available_later", availableLater);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idManufacturer = XmlHelper.readInt(el, "id_manufacturer");
        this.idSupplier = XmlHelper.readInt(el, "id_supplier");
        this.idCategoryDefault = XmlHelper.readInt(el, "id_category_default");
        this.psNew = XmlHelper.readString(el, "new");
        this.cacheDefaultAttribute = XmlHelper.readString(el, "cache_default_attribute");
        this.idDefaultImage = XmlHelper.readInt(el, "id_default_image");
        this.idDefaultCombination = XmlHelper.readInt(el, "id_default_combination");
        this.idTaxRulesGroup = XmlHelper.readInt(el, "id_tax_rules_group");
        this.positionInCategory = XmlHelper.readString(el, "position_in_category");
        this.manufacturerName = XmlHelper.readString(el, "manufacturer_name");
        this.quantity = XmlHelper.readString(el, "quantity");
        this.type = XmlHelper.readString(el, "type");
        this.idShopDefault = XmlHelper.readInt(el, "id_shop_default");
        this.reference = XmlHelper.readString(el, "reference");
        this.supplierReference = XmlHelper.readString(el, "supplier_reference");
        this.location = XmlHelper.readString(el, "location");
        this.width = XmlHelper.readDecimal(el, "width");
        this.height = XmlHelper.readDecimal(el, "height");
        this.depth = XmlHelper.readDecimal(el, "depth");
        this.weight = XmlHelper.readDecimal(el, "weight");
        this.quantityDiscount = XmlHelper.readString(el, "quantity_discount");
        this.ean13 = XmlHelper.readString(el, "ean13");
        this.isbn = XmlHelper.readString(el, "isbn");
        this.upc = XmlHelper.readString(el, "upc");
        this.mpn = XmlHelper.readString(el, "mpn");
        this.cacheIsPack = XmlHelper.readString(el, "cache_is_pack");
        this.cacheHasAttachments = XmlHelper.readString(el, "cache_has_attachments");
        this.isVirtual = XmlHelper.readBoolean(el, "is_virtual");
        this.state = XmlHelper.readString(el, "state");
        this.additionalDeliveryTimes = XmlHelper.readString(el, "additional_delivery_times");
        this.deliveryInStock = XmlHelper.readMultiLang(el, "delivery_in_stock");
        this.deliveryOutStock = XmlHelper.readMultiLang(el, "delivery_out_stock");
        this.productType = XmlHelper.readString(el, "product_type");
        this.onSale = XmlHelper.readBoolean(el, "on_sale");
        this.onlineOnly = XmlHelper.readBoolean(el, "online_only");
        this.ecotax = XmlHelper.readString(el, "ecotax");
        this.minimalQuantity = XmlHelper.readString(el, "minimal_quantity");
        this.lowStockThreshold = XmlHelper.readString(el, "low_stock_threshold");
        this.lowStockAlert = XmlHelper.readBoolean(el, "low_stock_alert");
        this.price = XmlHelper.readDecimal(el, "price");
        this.wholesalePrice = XmlHelper.readDecimal(el, "wholesale_price");
        this.unity = XmlHelper.readString(el, "unity");
        this.unitPrice = XmlHelper.readString(el, "unit_price");
        this.unitPriceRatio = XmlHelper.readDecimal(el, "unit_price_ratio");
        this.additionalShippingCost = XmlHelper.readDecimal(el, "additional_shipping_cost");
        this.customizable = XmlHelper.readBoolean(el, "customizable");
        this.textFields = XmlHelper.readString(el, "text_fields");
        this.uploadableFiles = XmlHelper.readString(el, "uploadable_files");
        this.active = XmlHelper.readBoolean(el, "active");
        this.redirectType = XmlHelper.readString(el, "redirect_type");
        this.idTypeRedirected = XmlHelper.readInt(el, "id_type_redirected");
        this.availableForOrder = XmlHelper.readBoolean(el, "available_for_order");
        { String _v = XmlHelper.readString(el, "available_date"); this.availableDate = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDate.parse(_v) : null; }
        this.showCondition = XmlHelper.readBoolean(el, "show_condition");
        this.condition = XmlHelper.readString(el, "condition");
        this.showPrice = XmlHelper.readBoolean(el, "show_price");
        this.indexed = XmlHelper.readBoolean(el, "indexed");
        this.visibility = XmlHelper.readString(el, "visibility");
        this.advancedStockManagement = XmlHelper.readBoolean(el, "advanced_stock_management");
        { String _v = XmlHelper.readString(el, "date_add"); this.dateAdd = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDateTime.parse(_v.replace(" ", "T")) : null; }
        { String _v = XmlHelper.readString(el, "date_upd"); this.dateUpd = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDateTime.parse(_v.replace(" ", "T")) : null; }
        this.packStockType = XmlHelper.readString(el, "pack_stock_type");
        this.metaDescription = XmlHelper.readMultiLang(el, "meta_description");
        this.metaKeywords = XmlHelper.readMultiLang(el, "meta_keywords");
        this.metaTitle = XmlHelper.readMultiLang(el, "meta_title");
        this.linkRewrite = XmlHelper.readMultiLang(el, "link_rewrite");
        this.name = XmlHelper.readMultiLang(el, "name");
        this.description = XmlHelper.readMultiLang(el, "description");
        this.descriptionShort = XmlHelper.readMultiLang(el, "description_short");
        this.availableNow = XmlHelper.readMultiLang(el, "available_now");
        this.availableLater = XmlHelper.readMultiLang(el, "available_later");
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
        if (price == null) throw new IllegalStateException("'price' is required");
    }

    public Integer getIdManufacturer() { return idManufacturer; }

    public void setIdManufacturer(Integer idManufacturer) { this.idManufacturer = idManufacturer; }

    public Integer getIdSupplier() { return idSupplier; }

    public void setIdSupplier(Integer idSupplier) { this.idSupplier = idSupplier; }

    public Integer getIdCategoryDefault() { return idCategoryDefault; }

    public void setIdCategoryDefault(Integer idCategoryDefault) { this.idCategoryDefault = idCategoryDefault; }

    public String getPsNew() { return psNew; }

    public void setPsNew(String psNew) { this.psNew = psNew; }

    public String getCacheDefaultAttribute() { return cacheDefaultAttribute; }

    public void setCacheDefaultAttribute(String cacheDefaultAttribute) { this.cacheDefaultAttribute = cacheDefaultAttribute; }

    public Integer getIdDefaultImage() { return idDefaultImage; }

    public void setIdDefaultImage(Integer idDefaultImage) { this.idDefaultImage = idDefaultImage; }

    public Integer getIdDefaultCombination() { return idDefaultCombination; }

    public void setIdDefaultCombination(Integer idDefaultCombination) { this.idDefaultCombination = idDefaultCombination; }

    public Integer getIdTaxRulesGroup() { return idTaxRulesGroup; }

    public void setIdTaxRulesGroup(Integer idTaxRulesGroup) { this.idTaxRulesGroup = idTaxRulesGroup; }

    public String getPositionInCategory() { return positionInCategory; }

    public void setPositionInCategory(String positionInCategory) { this.positionInCategory = positionInCategory; }

    public String getManufacturerName() { return manufacturerName; }

    public void setManufacturerName(String manufacturerName) { this.manufacturerName = manufacturerName; }

    public String getQuantity() { return quantity; }

    public void setQuantity(String quantity) { this.quantity = quantity; }

    public String getType() { return type; }

    public void setType(String type) { this.type = type; }

    public Integer getIdShopDefault() { return idShopDefault; }

    public void setIdShopDefault(Integer idShopDefault) { this.idShopDefault = idShopDefault; }

    public String getReference() { return reference; }

    public void setReference(String reference) { this.reference = reference; }

    public String getSupplierReference() { return supplierReference; }

    public void setSupplierReference(String supplierReference) { this.supplierReference = supplierReference; }

    public String getLocation() { return location; }

    public void setLocation(String location) { this.location = location; }

    public java.math.BigDecimal getWidth() { return width; }

    public void setWidth(java.math.BigDecimal width) { this.width = width; }

    public java.math.BigDecimal getHeight() { return height; }

    public void setHeight(java.math.BigDecimal height) { this.height = height; }

    public java.math.BigDecimal getDepth() { return depth; }

    public void setDepth(java.math.BigDecimal depth) { this.depth = depth; }

    public java.math.BigDecimal getWeight() { return weight; }

    public void setWeight(java.math.BigDecimal weight) { this.weight = weight; }

    public String getQuantityDiscount() { return quantityDiscount; }

    public void setQuantityDiscount(String quantityDiscount) { this.quantityDiscount = quantityDiscount; }

    public String getEan13() { return ean13; }

    public void setEan13(String ean13) { this.ean13 = ean13; }

    public String getIsbn() { return isbn; }

    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getUpc() { return upc; }

    public void setUpc(String upc) { this.upc = upc; }

    public String getMpn() { return mpn; }

    public void setMpn(String mpn) { this.mpn = mpn; }

    public String getCacheIsPack() { return cacheIsPack; }

    public void setCacheIsPack(String cacheIsPack) { this.cacheIsPack = cacheIsPack; }

    public String getCacheHasAttachments() { return cacheHasAttachments; }

    public void setCacheHasAttachments(String cacheHasAttachments) { this.cacheHasAttachments = cacheHasAttachments; }

    public Boolean getIsVirtual() { return isVirtual; }

    public void setIsVirtual(Boolean isVirtual) { this.isVirtual = isVirtual; }

    public String getState() { return state; }

    public void setState(String state) { this.state = state; }

    public String getAdditionalDeliveryTimes() { return additionalDeliveryTimes; }

    public void setAdditionalDeliveryTimes(String additionalDeliveryTimes) { this.additionalDeliveryTimes = additionalDeliveryTimes; }

    public MultiLangField getDeliveryInStock() { return deliveryInStock; }

    public void setDeliveryInStock(MultiLangField deliveryInStock) { this.deliveryInStock = deliveryInStock; }

    public MultiLangField getDeliveryOutStock() { return deliveryOutStock; }

    public void setDeliveryOutStock(MultiLangField deliveryOutStock) { this.deliveryOutStock = deliveryOutStock; }

    public String getProductType() { return productType; }

    public void setProductType(String productType) { this.productType = productType; }

    public Boolean getOnSale() { return onSale; }

    public void setOnSale(Boolean onSale) { this.onSale = onSale; }

    public Boolean getOnlineOnly() { return onlineOnly; }

    public void setOnlineOnly(Boolean onlineOnly) { this.onlineOnly = onlineOnly; }

    public String getEcotax() { return ecotax; }

    public void setEcotax(String ecotax) { this.ecotax = ecotax; }

    public String getMinimalQuantity() { return minimalQuantity; }

    public void setMinimalQuantity(String minimalQuantity) { this.minimalQuantity = minimalQuantity; }

    public String getLowStockThreshold() { return lowStockThreshold; }

    public void setLowStockThreshold(String lowStockThreshold) { this.lowStockThreshold = lowStockThreshold; }

    public Boolean getLowStockAlert() { return lowStockAlert; }

    public void setLowStockAlert(Boolean lowStockAlert) { this.lowStockAlert = lowStockAlert; }

    public java.math.BigDecimal getPrice() { return price; }

    public void setPrice(java.math.BigDecimal price) { this.price = price; }

    public java.math.BigDecimal getWholesalePrice() { return wholesalePrice; }

    public void setWholesalePrice(java.math.BigDecimal wholesalePrice) { this.wholesalePrice = wholesalePrice; }

    public String getUnity() { return unity; }

    public void setUnity(String unity) { this.unity = unity; }

    public String getUnitPrice() { return unitPrice; }

    public void setUnitPrice(String unitPrice) { this.unitPrice = unitPrice; }

    public java.math.BigDecimal getUnitPriceRatio() { return unitPriceRatio; }

    public void setUnitPriceRatio(java.math.BigDecimal unitPriceRatio) { this.unitPriceRatio = unitPriceRatio; }

    public java.math.BigDecimal getAdditionalShippingCost() { return additionalShippingCost; }

    public void setAdditionalShippingCost(java.math.BigDecimal additionalShippingCost) { this.additionalShippingCost = additionalShippingCost; }

    public Boolean getCustomizable() { return customizable; }

    public void setCustomizable(Boolean customizable) { this.customizable = customizable; }

    public String getTextFields() { return textFields; }

    public void setTextFields(String textFields) { this.textFields = textFields; }

    public String getUploadableFiles() { return uploadableFiles; }

    public void setUploadableFiles(String uploadableFiles) { this.uploadableFiles = uploadableFiles; }

    public Boolean getActive() { return active; }

    public void setActive(Boolean active) { this.active = active; }

    public String getRedirectType() { return redirectType; }

    public void setRedirectType(String redirectType) { this.redirectType = redirectType; }

    public Integer getIdTypeRedirected() { return idTypeRedirected; }

    public void setIdTypeRedirected(Integer idTypeRedirected) { this.idTypeRedirected = idTypeRedirected; }

    public Boolean getAvailableForOrder() { return availableForOrder; }

    public void setAvailableForOrder(Boolean availableForOrder) { this.availableForOrder = availableForOrder; }

    public java.time.LocalDate getAvailableDate() { return availableDate; }

    public void setAvailableDate(java.time.LocalDate availableDate) { this.availableDate = availableDate; }

    public Boolean getShowCondition() { return showCondition; }

    public void setShowCondition(Boolean showCondition) { this.showCondition = showCondition; }

    public String getCondition() { return condition; }

    public void setCondition(String condition) { this.condition = condition; }

    public Boolean getShowPrice() { return showPrice; }

    public void setShowPrice(Boolean showPrice) { this.showPrice = showPrice; }

    public Boolean getIndexed() { return indexed; }

    public void setIndexed(Boolean indexed) { this.indexed = indexed; }

    public String getVisibility() { return visibility; }

    public void setVisibility(String visibility) { this.visibility = visibility; }

    public Boolean getAdvancedStockManagement() { return advancedStockManagement; }

    public void setAdvancedStockManagement(Boolean advancedStockManagement) { this.advancedStockManagement = advancedStockManagement; }

    public java.time.LocalDateTime getDateAdd() { return dateAdd; }

    public void setDateAdd(java.time.LocalDateTime dateAdd) { this.dateAdd = dateAdd; }

    public java.time.LocalDateTime getDateUpd() { return dateUpd; }

    public void setDateUpd(java.time.LocalDateTime dateUpd) { this.dateUpd = dateUpd; }

    public String getPackStockType() { return packStockType; }

    public void setPackStockType(String packStockType) { this.packStockType = packStockType; }

    public MultiLangField getMetaDescription() { return metaDescription; }

    public void setMetaDescription(MultiLangField metaDescription) { this.metaDescription = metaDescription; }

    public MultiLangField getMetaKeywords() { return metaKeywords; }

    public void setMetaKeywords(MultiLangField metaKeywords) { this.metaKeywords = metaKeywords; }

    public MultiLangField getMetaTitle() { return metaTitle; }

    public void setMetaTitle(MultiLangField metaTitle) { this.metaTitle = metaTitle; }

    public MultiLangField getLinkRewrite() { return linkRewrite; }

    public void setLinkRewrite(MultiLangField linkRewrite) { this.linkRewrite = linkRewrite; }

    public MultiLangField getName() { return name; }

    public void setName(MultiLangField name) { this.name = name; }

    public MultiLangField getDescription() { return description; }

    public void setDescription(MultiLangField description) { this.description = description; }

    public MultiLangField getDescriptionShort() { return descriptionShort; }

    public void setDescriptionShort(MultiLangField descriptionShort) { this.descriptionShort = descriptionShort; }

    public MultiLangField getAvailableNow() { return availableNow; }

    public void setAvailableNow(MultiLangField availableNow) { this.availableNow = availableNow; }

    public MultiLangField getAvailableLater() { return availableLater; }

    public void setAvailableLater(MultiLangField availableLater) { this.availableLater = availableLater; }

}
