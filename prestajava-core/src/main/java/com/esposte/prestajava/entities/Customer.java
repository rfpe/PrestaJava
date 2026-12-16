package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'customers' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class Customer implements PSEntity {

    private Integer id;
    private Integer idDefaultGroup;
    private Integer idLang;
    private String newsletterDateAdd;
    private String ipRegistrationNewsletter;
    private String lastPasswdGen;
    private String secureKey;
    private Boolean deleted;
    private String passwd;
    private String lastname;
    private String firstname;
    private String email;
    private Integer idGender;
    private String birthday;
    private Boolean newsletter;
    private Boolean optin;
    private String website;
    private String company;
    private String siret;
    private String ape;
    private java.math.BigDecimal outstandingAllowAmount;
    private String showPublicPrices;
    private Integer idRisk;
    private String maxPaymentDays;
    private Boolean active;
    private String note;
    private String isGuest;
    private Integer idShop;
    private Integer idShopGroup;
    private java.time.LocalDateTime dateAdd;
    private java.time.LocalDateTime dateUpd;
    private String resetPasswordToken;
    private String resetPasswordValidity;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_default_group",
            "id_lang",
            "newsletter_date_add",
            "ip_registration_newsletter",
            "last_passwd_gen",
            "secure_key",
            "deleted",
            "passwd",
            "lastname",
            "firstname",
            "email",
            "id_gender",
            "birthday",
            "newsletter",
            "optin",
            "website",
            "company",
            "siret",
            "ape",
            "outstanding_allow_amount",
            "show_public_prices",
            "id_risk",
            "max_payment_days",
            "active",
            "note",
            "is_guest",
            "id_shop",
            "id_shop_group",
            "date_add",
            "date_upd",
            "reset_password_token",
            "reset_password_validity");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "customers"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("customer");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_default_group", idDefaultGroup);
        XmlHelper.writeInt(el, "id_lang", idLang);
        XmlHelper.writeString(el, "newsletter_date_add", newsletterDateAdd);
        XmlHelper.writeString(el, "ip_registration_newsletter", ipRegistrationNewsletter);
        XmlHelper.writeBoolean(el, "deleted", deleted);
        XmlHelper.writeString(el, "passwd", passwd);
        XmlHelper.writeString(el, "lastname", lastname);
        XmlHelper.writeString(el, "firstname", firstname);
        XmlHelper.writeString(el, "email", email);
        XmlHelper.writeInt(el, "id_gender", idGender);
        XmlHelper.writeString(el, "birthday", birthday);
        XmlHelper.writeBoolean(el, "newsletter", newsletter);
        XmlHelper.writeBoolean(el, "optin", optin);
        XmlHelper.writeString(el, "website", website);
        XmlHelper.writeString(el, "company", company);
        XmlHelper.writeString(el, "siret", siret);
        XmlHelper.writeString(el, "ape", ape);
        XmlHelper.writeDecimal(el, "outstanding_allow_amount", outstandingAllowAmount);
        XmlHelper.writeString(el, "show_public_prices", showPublicPrices == null || showPublicPrices.isEmpty() ? null : showPublicPrices);
        XmlHelper.writeInt(el, "id_risk", idRisk);
        XmlHelper.writeString(el, "max_payment_days", maxPaymentDays == null || maxPaymentDays.isEmpty() ? null : maxPaymentDays);
        XmlHelper.writeBoolean(el, "active", active);
        XmlHelper.writeString(el, "note", note);
        XmlHelper.writeString(el, "is_guest", isGuest == null || isGuest.isEmpty() ? null : isGuest);
        XmlHelper.writeInt(el, "id_shop", idShop);
        XmlHelper.writeInt(el, "id_shop_group", idShopGroup);
        XmlHelper.writeString(el, "date_add", dateAdd != null ? dateAdd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        XmlHelper.writeString(el, "date_upd", dateUpd != null ? dateUpd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        XmlHelper.writeString(el, "reset_password_token", resetPasswordToken);
        XmlHelper.writeString(el, "reset_password_validity", resetPasswordValidity);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idDefaultGroup = XmlHelper.readInt(el, "id_default_group");
        this.idLang = XmlHelper.readInt(el, "id_lang");
        this.newsletterDateAdd = XmlHelper.readString(el, "newsletter_date_add");
        this.ipRegistrationNewsletter = XmlHelper.readString(el, "ip_registration_newsletter");
        this.lastPasswdGen = XmlHelper.readString(el, "last_passwd_gen");
        this.secureKey = XmlHelper.readString(el, "secure_key");
        this.deleted = XmlHelper.readBoolean(el, "deleted");
        this.passwd = XmlHelper.readString(el, "passwd");
        this.lastname = XmlHelper.readString(el, "lastname");
        this.firstname = XmlHelper.readString(el, "firstname");
        this.email = XmlHelper.readString(el, "email");
        this.idGender = XmlHelper.readInt(el, "id_gender");
        this.birthday = XmlHelper.readString(el, "birthday");
        this.newsletter = XmlHelper.readBoolean(el, "newsletter");
        this.optin = XmlHelper.readBoolean(el, "optin");
        this.website = XmlHelper.readString(el, "website");
        this.company = XmlHelper.readString(el, "company");
        this.siret = XmlHelper.readString(el, "siret");
        this.ape = XmlHelper.readString(el, "ape");
        this.outstandingAllowAmount = XmlHelper.readDecimal(el, "outstanding_allow_amount");
        this.showPublicPrices = XmlHelper.readString(el, "show_public_prices");
        this.idRisk = XmlHelper.readInt(el, "id_risk");
        this.maxPaymentDays = XmlHelper.readString(el, "max_payment_days");
        this.active = XmlHelper.readBoolean(el, "active");
        this.note = XmlHelper.readString(el, "note");
        this.isGuest = XmlHelper.readString(el, "is_guest");
        this.idShop = XmlHelper.readInt(el, "id_shop");
        this.idShopGroup = XmlHelper.readInt(el, "id_shop_group");
        { String _v = XmlHelper.readString(el, "date_add"); this.dateAdd = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDateTime.parse(_v.replace(" ", "T")) : null; }
        { String _v = XmlHelper.readString(el, "date_upd"); this.dateUpd = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDateTime.parse(_v.replace(" ", "T")) : null; }
        this.resetPasswordToken = XmlHelper.readString(el, "reset_password_token");
        this.resetPasswordValidity = XmlHelper.readString(el, "reset_password_validity");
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
        if (passwd == null) throw new IllegalStateException("'passwd' is required");
        if (lastname == null) throw new IllegalStateException("'lastname' is required");
        if (firstname == null) throw new IllegalStateException("'firstname' is required");
        if (email == null) throw new IllegalStateException("'email' is required");
    }

    public Integer getIdDefaultGroup() { return idDefaultGroup; }

    public void setIdDefaultGroup(Integer idDefaultGroup) { this.idDefaultGroup = idDefaultGroup; }

    public Integer getIdLang() { return idLang; }

    public void setIdLang(Integer idLang) { this.idLang = idLang; }

    public String getNewsletterDateAdd() { return newsletterDateAdd; }

    public void setNewsletterDateAdd(String newsletterDateAdd) { this.newsletterDateAdd = newsletterDateAdd; }

    public String getIpRegistrationNewsletter() { return ipRegistrationNewsletter; }

    public void setIpRegistrationNewsletter(String ipRegistrationNewsletter) { this.ipRegistrationNewsletter = ipRegistrationNewsletter; }

    public String getLastPasswdGen() { return lastPasswdGen; }

    public void setLastPasswdGen(String lastPasswdGen) { this.lastPasswdGen = lastPasswdGen; }

    public String getSecureKey() { return secureKey; }

    public void setSecureKey(String secureKey) { this.secureKey = secureKey; }

    public Boolean getDeleted() { return deleted; }

    public void setDeleted(Boolean deleted) { this.deleted = deleted; }

    public String getPasswd() { return passwd; }

    public void setPasswd(String passwd) { this.passwd = passwd; }

    public String getLastname() { return lastname; }

    public void setLastname(String lastname) { this.lastname = lastname; }

    public String getFirstname() { return firstname; }

    public void setFirstname(String firstname) { this.firstname = firstname; }

    public String getEmail() { return email; }

    public void setEmail(String email) { this.email = email; }

    public Integer getIdGender() { return idGender; }

    public void setIdGender(Integer idGender) { this.idGender = idGender; }

    public String getBirthday() { return birthday; }

    public void setBirthday(String birthday) { this.birthday = birthday; }

    public Boolean getNewsletter() { return newsletter; }

    public void setNewsletter(Boolean newsletter) { this.newsletter = newsletter; }

    public Boolean getOptin() { return optin; }

    public void setOptin(Boolean optin) { this.optin = optin; }

    public String getWebsite() { return website; }

    public void setWebsite(String website) { this.website = website; }

    public String getCompany() { return company; }

    public void setCompany(String company) { this.company = company; }

    public String getSiret() { return siret; }

    public void setSiret(String siret) { this.siret = siret; }

    public String getApe() { return ape; }

    public void setApe(String ape) { this.ape = ape; }

    public java.math.BigDecimal getOutstandingAllowAmount() { return outstandingAllowAmount; }

    public void setOutstandingAllowAmount(java.math.BigDecimal outstandingAllowAmount) { this.outstandingAllowAmount = outstandingAllowAmount; }

    public String getShowPublicPrices() { return showPublicPrices; }

    public void setShowPublicPrices(String showPublicPrices) { this.showPublicPrices = showPublicPrices; }

    public Integer getIdRisk() { return idRisk; }

    public void setIdRisk(Integer idRisk) { this.idRisk = idRisk; }

    public String getMaxPaymentDays() { return maxPaymentDays; }

    public void setMaxPaymentDays(String maxPaymentDays) { this.maxPaymentDays = maxPaymentDays; }

    public Boolean getActive() { return active; }

    public void setActive(Boolean active) { this.active = active; }

    public String getNote() { return note; }

    public void setNote(String note) { this.note = note; }

    public String getIsGuest() { return isGuest; }

    public void setIsGuest(String isGuest) { this.isGuest = isGuest; }

    public Integer getIdShop() { return idShop; }

    public void setIdShop(Integer idShop) { this.idShop = idShop; }

    public Integer getIdShopGroup() { return idShopGroup; }

    public void setIdShopGroup(Integer idShopGroup) { this.idShopGroup = idShopGroup; }

    public java.time.LocalDateTime getDateAdd() { return dateAdd; }

    public void setDateAdd(java.time.LocalDateTime dateAdd) { this.dateAdd = dateAdd; }

    public java.time.LocalDateTime getDateUpd() { return dateUpd; }

    public void setDateUpd(java.time.LocalDateTime dateUpd) { this.dateUpd = dateUpd; }

    public String getResetPasswordToken() { return resetPasswordToken; }

    public void setResetPasswordToken(String resetPasswordToken) { this.resetPasswordToken = resetPasswordToken; }

    public String getResetPasswordValidity() { return resetPasswordValidity; }

    public void setResetPasswordValidity(String resetPasswordValidity) { this.resetPasswordValidity = resetPasswordValidity; }

}
