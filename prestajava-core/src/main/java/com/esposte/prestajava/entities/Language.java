package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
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
        XmlHelper.writeString(el, "is_rtl", isRtl);
        XmlHelper.writeString(el, "date_format_lite", dateFormatLite);
        XmlHelper.writeString(el, "date_format_full", dateFormatFull);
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
    }

    /**
     * Validates required fields and max-size constraints before sending to the API.
     * @throws IllegalStateException if validation fails
     */
    public void validate() {
        if (name == null) throw new IllegalStateException("'name' is required");
        if (name != null && name.length() > 32) throw new IllegalStateException("'name' exceeds max length of 32");
        if (isoCode == null) throw new IllegalStateException("'iso_code' is required");
        if (isoCode != null && isoCode.length() > 2) throw new IllegalStateException("'iso_code' exceeds max length of 2");
        if (locale != null && locale.length() > 5) throw new IllegalStateException("'locale' exceeds max length of 5");
        if (languageCode != null && languageCode.length() > 5) throw new IllegalStateException("'language_code' exceeds max length of 5");
        if (dateFormatLite == null) throw new IllegalStateException("'date_format_lite' is required");
        if (dateFormatLite != null && dateFormatLite.length() > 32) throw new IllegalStateException("'date_format_lite' exceeds max length of 32");
        if (dateFormatFull == null) throw new IllegalStateException("'date_format_full' is required");
        if (dateFormatFull != null && dateFormatFull.length() > 32) throw new IllegalStateException("'date_format_full' exceeds max length of 32");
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
