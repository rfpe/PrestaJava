package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'languages' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class Language implements PSEntity {

    private Integer id;
    private String name;
    private String isoCode;
    private String locale;
    private String languageCode;
    private Boolean active;
    private String isRtl;
    private String dateFormatLite;
    private String dateFormatFull;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "name",
            "iso_code",
            "locale",
            "language_code",
            "active",
            "is_rtl",
            "date_format_lite",
            "date_format_full");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "languages"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("language");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeString(el, "name", name);
        XmlHelper.writeString(el, "iso_code", isoCode);
        XmlHelper.writeString(el, "locale", locale);
        XmlHelper.writeString(el, "language_code", languageCode);
        XmlHelper.writeBoolean(el, "active", active);
        XmlHelper.writeString(el, "is_rtl", isRtl == null || isRtl.isEmpty() ? null : isRtl);
        XmlHelper.writeString(el, "date_format_lite", dateFormatLite);
        XmlHelper.writeString(el, "date_format_full", dateFormatFull);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.name = XmlHelper.readString(el, "name");
        this.isoCode = XmlHelper.readString(el, "iso_code");
        this.locale = XmlHelper.readString(el, "locale");
        this.languageCode = XmlHelper.readString(el, "language_code");
        this.active = XmlHelper.readBoolean(el, "active");
        this.isRtl = XmlHelper.readString(el, "is_rtl");
        this.dateFormatLite = XmlHelper.readString(el, "date_format_lite");
        this.dateFormatFull = XmlHelper.readString(el, "date_format_full");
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
        if (name == null) throw new IllegalStateException("'name' is required");
        if (isoCode == null) throw new IllegalStateException("'iso_code' is required");
        if (dateFormatLite == null) throw new IllegalStateException("'date_format_lite' is required");
        if (dateFormatFull == null) throw new IllegalStateException("'date_format_full' is required");
    }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getIsoCode() { return isoCode; }

    public void setIsoCode(String isoCode) { this.isoCode = isoCode; }

    public String getLocale() { return locale; }

    public void setLocale(String locale) { this.locale = locale; }

    public String getLanguageCode() { return languageCode; }

    public void setLanguageCode(String languageCode) { this.languageCode = languageCode; }

    public Boolean getActive() { return active; }

    public void setActive(Boolean active) { this.active = active; }

    public String getIsRtl() { return isRtl; }

    public void setIsRtl(String isRtl) { this.isRtl = isRtl; }

    public String getDateFormatLite() { return dateFormatLite; }

    public void setDateFormatLite(String dateFormatLite) { this.dateFormatLite = dateFormatLite; }

    public String getDateFormatFull() { return dateFormatFull; }

    public void setDateFormatFull(String dateFormatFull) { this.dateFormatFull = dateFormatFull; }

}
