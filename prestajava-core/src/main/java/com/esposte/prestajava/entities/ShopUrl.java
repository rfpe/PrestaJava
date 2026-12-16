package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'shop_urls' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class ShopUrl implements PSEntity {

    private Integer id;
    private Integer idShop;
    private Boolean active;
    private String main;
    private String domain;
    private String domainSsl;
    private String physicalUri;
    private String virtualUri;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_shop",
            "active",
            "main",
            "domain",
            "domain_ssl",
            "physical_uri",
            "virtual_uri");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "shop_urls"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("shop_url");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_shop", idShop);
        XmlHelper.writeBoolean(el, "active", active);
        XmlHelper.writeString(el, "main", main == null || main.isEmpty() ? null : main);
        XmlHelper.writeString(el, "domain", domain);
        XmlHelper.writeString(el, "domain_ssl", domainSsl);
        XmlHelper.writeString(el, "physical_uri", physicalUri);
        XmlHelper.writeString(el, "virtual_uri", virtualUri);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idShop = XmlHelper.readInt(el, "id_shop");
        this.active = XmlHelper.readBoolean(el, "active");
        this.main = XmlHelper.readString(el, "main");
        this.domain = XmlHelper.readString(el, "domain");
        this.domainSsl = XmlHelper.readString(el, "domain_ssl");
        this.physicalUri = XmlHelper.readString(el, "physical_uri");
        this.virtualUri = XmlHelper.readString(el, "virtual_uri");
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
        if (idShop == null) throw new IllegalStateException("'id_shop' is required");
        if (domain == null) throw new IllegalStateException("'domain' is required");
    }

    public Integer getIdShop() { return idShop; }

    public void setIdShop(Integer idShop) { this.idShop = idShop; }

    public Boolean getActive() { return active; }

    public void setActive(Boolean active) { this.active = active; }

    public String getMain() { return main; }

    public void setMain(String main) { this.main = main; }

    public String getDomain() { return domain; }

    public void setDomain(String domain) { this.domain = domain; }

    public String getDomainSsl() { return domainSsl; }

    public void setDomainSsl(String domainSsl) { this.domainSsl = domainSsl; }

    public String getPhysicalUri() { return physicalUri; }

    public void setPhysicalUri(String physicalUri) { this.physicalUri = physicalUri; }

    public String getVirtualUri() { return virtualUri; }

    public void setVirtualUri(String virtualUri) { this.virtualUri = virtualUri; }

}
