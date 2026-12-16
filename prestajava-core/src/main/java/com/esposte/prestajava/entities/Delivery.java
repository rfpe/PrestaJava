package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'deliveries' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class Delivery implements PSEntity {

    private Integer id;
    private Integer idCarrier;
    private Integer idRangePrice;
    private Integer idRangeWeight;
    private Integer idZone;
    private Integer idShop;
    private Integer idShopGroup;
    private java.math.BigDecimal price;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_carrier",
            "id_range_price",
            "id_range_weight",
            "id_zone",
            "id_shop",
            "id_shop_group",
            "price");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "deliveries"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("delivery");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_carrier", idCarrier);
        XmlHelper.writeInt(el, "id_range_price", idRangePrice);
        XmlHelper.writeInt(el, "id_range_weight", idRangeWeight);
        XmlHelper.writeInt(el, "id_zone", idZone);
        XmlHelper.writeInt(el, "id_shop", idShop);
        XmlHelper.writeInt(el, "id_shop_group", idShopGroup);
        XmlHelper.writeDecimal(el, "price", price);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idCarrier = XmlHelper.readInt(el, "id_carrier");
        this.idRangePrice = XmlHelper.readInt(el, "id_range_price");
        this.idRangeWeight = XmlHelper.readInt(el, "id_range_weight");
        this.idZone = XmlHelper.readInt(el, "id_zone");
        this.idShop = XmlHelper.readInt(el, "id_shop");
        this.idShopGroup = XmlHelper.readInt(el, "id_shop_group");
        this.price = XmlHelper.readDecimal(el, "price");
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
        if (idCarrier == null) throw new IllegalStateException("'id_carrier' is required");
        if (idRangePrice == null) throw new IllegalStateException("'id_range_price' is required");
        if (idRangeWeight == null) throw new IllegalStateException("'id_range_weight' is required");
        if (idZone == null) throw new IllegalStateException("'id_zone' is required");
        if (price == null) throw new IllegalStateException("'price' is required");
    }

    public Integer getIdCarrier() { return idCarrier; }

    public void setIdCarrier(Integer idCarrier) { this.idCarrier = idCarrier; }

    public Integer getIdRangePrice() { return idRangePrice; }

    public void setIdRangePrice(Integer idRangePrice) { this.idRangePrice = idRangePrice; }

    public Integer getIdRangeWeight() { return idRangeWeight; }

    public void setIdRangeWeight(Integer idRangeWeight) { this.idRangeWeight = idRangeWeight; }

    public Integer getIdZone() { return idZone; }

    public void setIdZone(Integer idZone) { this.idZone = idZone; }

    public Integer getIdShop() { return idShop; }

    public void setIdShop(Integer idShop) { this.idShop = idShop; }

    public Integer getIdShopGroup() { return idShopGroup; }

    public void setIdShopGroup(Integer idShopGroup) { this.idShopGroup = idShopGroup; }

    public java.math.BigDecimal getPrice() { return price; }

    public void setPrice(java.math.BigDecimal price) { this.price = price; }

}
