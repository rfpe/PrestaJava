package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'employees' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class Employee implements PSEntity {

    private Integer id;
    private Integer idLang;
    private String lastPasswdGen;
    private String statsDateFrom;
    private String statsDateTo;
    private String statsCompareFrom;
    private String statsCompareTo;
    private String passwd;
    private String lastname;
    private String firstname;
    private String email;
    private Boolean active;
    private Integer idProfile;
    private String boColor;
    private String defaultTab;
    private String boTheme;
    private String boCss;
    private String boWidth;
    private String boMenu;
    private String statsCompareOption;
    private String preselectDateRange;
    private Integer idLastOrder;
    private Integer idLastCustomerMessage;
    private Integer idLastCustomer;
    private String resetPasswordToken;
    private String resetPasswordValidity;
    private String hasEnabledGravatar;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_lang",
            "last_passwd_gen",
            "stats_date_from",
            "stats_date_to",
            "stats_compare_from",
            "stats_compare_to",
            "passwd",
            "lastname",
            "firstname",
            "email",
            "active",
            "id_profile",
            "bo_color",
            "default_tab",
            "bo_theme",
            "bo_css",
            "bo_width",
            "bo_menu",
            "stats_compare_option",
            "preselect_date_range",
            "id_last_order",
            "id_last_customer_message",
            "id_last_customer",
            "reset_password_token",
            "reset_password_validity",
            "has_enabled_gravatar");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "employees"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("employee");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_lang", idLang);
        XmlHelper.writeString(el, "passwd", passwd);
        XmlHelper.writeString(el, "lastname", lastname);
        XmlHelper.writeString(el, "firstname", firstname);
        XmlHelper.writeString(el, "email", email);
        XmlHelper.writeBoolean(el, "active", active);
        XmlHelper.writeInt(el, "id_profile", idProfile);
        XmlHelper.writeString(el, "bo_color", boColor);
        XmlHelper.writeString(el, "default_tab", defaultTab == null || defaultTab.isEmpty() ? null : defaultTab);
        XmlHelper.writeString(el, "bo_theme", boTheme);
        XmlHelper.writeString(el, "bo_css", boCss);
        XmlHelper.writeString(el, "bo_width", boWidth == null || boWidth.isEmpty() ? null : boWidth);
        XmlHelper.writeString(el, "bo_menu", boMenu == null || boMenu.isEmpty() ? null : boMenu);
        XmlHelper.writeString(el, "stats_compare_option", statsCompareOption == null || statsCompareOption.isEmpty() ? null : statsCompareOption);
        XmlHelper.writeString(el, "preselect_date_range", preselectDateRange);
        XmlHelper.writeInt(el, "id_last_order", idLastOrder);
        XmlHelper.writeInt(el, "id_last_customer_message", idLastCustomerMessage);
        XmlHelper.writeInt(el, "id_last_customer", idLastCustomer);
        XmlHelper.writeString(el, "reset_password_token", resetPasswordToken);
        XmlHelper.writeString(el, "reset_password_validity", resetPasswordValidity);
        XmlHelper.writeString(el, "has_enabled_gravatar", hasEnabledGravatar == null || hasEnabledGravatar.isEmpty() ? null : hasEnabledGravatar);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idLang = XmlHelper.readInt(el, "id_lang");
        this.lastPasswdGen = XmlHelper.readString(el, "last_passwd_gen");
        this.statsDateFrom = XmlHelper.readString(el, "stats_date_from");
        this.statsDateTo = XmlHelper.readString(el, "stats_date_to");
        this.statsCompareFrom = XmlHelper.readString(el, "stats_compare_from");
        this.statsCompareTo = XmlHelper.readString(el, "stats_compare_to");
        this.passwd = XmlHelper.readString(el, "passwd");
        this.lastname = XmlHelper.readString(el, "lastname");
        this.firstname = XmlHelper.readString(el, "firstname");
        this.email = XmlHelper.readString(el, "email");
        this.active = XmlHelper.readBoolean(el, "active");
        this.idProfile = XmlHelper.readInt(el, "id_profile");
        this.boColor = XmlHelper.readString(el, "bo_color");
        this.defaultTab = XmlHelper.readString(el, "default_tab");
        this.boTheme = XmlHelper.readString(el, "bo_theme");
        this.boCss = XmlHelper.readString(el, "bo_css");
        this.boWidth = XmlHelper.readString(el, "bo_width");
        this.boMenu = XmlHelper.readString(el, "bo_menu");
        this.statsCompareOption = XmlHelper.readString(el, "stats_compare_option");
        this.preselectDateRange = XmlHelper.readString(el, "preselect_date_range");
        this.idLastOrder = XmlHelper.readInt(el, "id_last_order");
        this.idLastCustomerMessage = XmlHelper.readInt(el, "id_last_customer_message");
        this.idLastCustomer = XmlHelper.readInt(el, "id_last_customer");
        this.resetPasswordToken = XmlHelper.readString(el, "reset_password_token");
        this.resetPasswordValidity = XmlHelper.readString(el, "reset_password_validity");
        this.hasEnabledGravatar = XmlHelper.readString(el, "has_enabled_gravatar");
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
        if (idLang == null) throw new IllegalStateException("'id_lang' is required");
        if (passwd == null) throw new IllegalStateException("'passwd' is required");
        if (lastname == null) throw new IllegalStateException("'lastname' is required");
        if (firstname == null) throw new IllegalStateException("'firstname' is required");
        if (email == null) throw new IllegalStateException("'email' is required");
        if (idProfile == null) throw new IllegalStateException("'id_profile' is required");
    }

    public Integer getIdLang() { return idLang; }

    public void setIdLang(Integer idLang) { this.idLang = idLang; }

    public String getLastPasswdGen() { return lastPasswdGen; }

    public void setLastPasswdGen(String lastPasswdGen) { this.lastPasswdGen = lastPasswdGen; }

    public String getStatsDateFrom() { return statsDateFrom; }

    public void setStatsDateFrom(String statsDateFrom) { this.statsDateFrom = statsDateFrom; }

    public String getStatsDateTo() { return statsDateTo; }

    public void setStatsDateTo(String statsDateTo) { this.statsDateTo = statsDateTo; }

    public String getStatsCompareFrom() { return statsCompareFrom; }

    public void setStatsCompareFrom(String statsCompareFrom) { this.statsCompareFrom = statsCompareFrom; }

    public String getStatsCompareTo() { return statsCompareTo; }

    public void setStatsCompareTo(String statsCompareTo) { this.statsCompareTo = statsCompareTo; }

    public String getPasswd() { return passwd; }

    public void setPasswd(String passwd) { this.passwd = passwd; }

    public String getLastname() { return lastname; }

    public void setLastname(String lastname) { this.lastname = lastname; }

    public String getFirstname() { return firstname; }

    public void setFirstname(String firstname) { this.firstname = firstname; }

    public String getEmail() { return email; }

    public void setEmail(String email) { this.email = email; }

    public Boolean getActive() { return active; }

    public void setActive(Boolean active) { this.active = active; }

    public Integer getIdProfile() { return idProfile; }

    public void setIdProfile(Integer idProfile) { this.idProfile = idProfile; }

    public String getBoColor() { return boColor; }

    public void setBoColor(String boColor) { this.boColor = boColor; }

    public String getDefaultTab() { return defaultTab; }

    public void setDefaultTab(String defaultTab) { this.defaultTab = defaultTab; }

    public String getBoTheme() { return boTheme; }

    public void setBoTheme(String boTheme) { this.boTheme = boTheme; }

    public String getBoCss() { return boCss; }

    public void setBoCss(String boCss) { this.boCss = boCss; }

    public String getBoWidth() { return boWidth; }

    public void setBoWidth(String boWidth) { this.boWidth = boWidth; }

    public String getBoMenu() { return boMenu; }

    public void setBoMenu(String boMenu) { this.boMenu = boMenu; }

    public String getStatsCompareOption() { return statsCompareOption; }

    public void setStatsCompareOption(String statsCompareOption) { this.statsCompareOption = statsCompareOption; }

    public String getPreselectDateRange() { return preselectDateRange; }

    public void setPreselectDateRange(String preselectDateRange) { this.preselectDateRange = preselectDateRange; }

    public Integer getIdLastOrder() { return idLastOrder; }

    public void setIdLastOrder(Integer idLastOrder) { this.idLastOrder = idLastOrder; }

    public Integer getIdLastCustomerMessage() { return idLastCustomerMessage; }

    public void setIdLastCustomerMessage(Integer idLastCustomerMessage) { this.idLastCustomerMessage = idLastCustomerMessage; }

    public Integer getIdLastCustomer() { return idLastCustomer; }

    public void setIdLastCustomer(Integer idLastCustomer) { this.idLastCustomer = idLastCustomer; }

    public String getResetPasswordToken() { return resetPasswordToken; }

    public void setResetPasswordToken(String resetPasswordToken) { this.resetPasswordToken = resetPasswordToken; }

    public String getResetPasswordValidity() { return resetPasswordValidity; }

    public void setResetPasswordValidity(String resetPasswordValidity) { this.resetPasswordValidity = resetPasswordValidity; }

    public String getHasEnabledGravatar() { return hasEnabledGravatar; }

    public void setHasEnabledGravatar(String hasEnabledGravatar) { this.hasEnabledGravatar = hasEnabledGravatar; }

}
