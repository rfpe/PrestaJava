package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.MultiLangField;
import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'stores' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class Store implements PSEntity {

    private Integer id;
    private Integer idCountry;
    private Integer idState;
    private MultiLangField hours;
    private String postcode;
    private String city;
    private String latitude;
    private String longitude;
    private String phone;
    private String fax;
    private String email;
    private Boolean active;
    private java.time.LocalDateTime dateAdd;
    private java.time.LocalDateTime dateUpd;
    private MultiLangField name;
    private MultiLangField address1;
    private MultiLangField address2;
    private MultiLangField note;

    @Override
    public String resourceName() { return "stores"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("store");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_country", idCountry);
        XmlHelper.writeInt(el, "id_state", idState);
        XmlHelper.writeMultiLang(el, "hours", hours);
        XmlHelper.writeString(el, "postcode", postcode);
        XmlHelper.writeString(el, "city", city);
        XmlHelper.writeString(el, "latitude", latitude);
        XmlHelper.writeString(el, "longitude", longitude);
        XmlHelper.writeString(el, "phone", phone);
        XmlHelper.writeString(el, "fax", fax);
        XmlHelper.writeString(el, "email", email);
        XmlHelper.writeBoolean(el, "active", active);
        XmlHelper.writeString(el, "date_add", dateAdd != null ? dateAdd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        XmlHelper.writeString(el, "date_upd", dateUpd != null ? dateUpd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        XmlHelper.writeMultiLang(el, "name", name);
        XmlHelper.writeMultiLang(el, "address1", address1);
        XmlHelper.writeMultiLang(el, "address2", address2);
        XmlHelper.writeMultiLang(el, "note", note);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idCountry = XmlHelper.readInt(el, "id_country");
        this.idState = XmlHelper.readInt(el, "id_state");
        this.hours = XmlHelper.readMultiLang(el, "hours");
        this.postcode = XmlHelper.readString(el, "postcode");
        this.city = XmlHelper.readString(el, "city");
        this.latitude = XmlHelper.readString(el, "latitude");
        this.longitude = XmlHelper.readString(el, "longitude");
        this.phone = XmlHelper.readString(el, "phone");
        this.fax = XmlHelper.readString(el, "fax");
        this.email = XmlHelper.readString(el, "email");
        this.active = XmlHelper.readBoolean(el, "active");
        { String _v = XmlHelper.readString(el, "date_add"); this.dateAdd = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDateTime.parse(_v.replace(" ", "T")) : null; }
        { String _v = XmlHelper.readString(el, "date_upd"); this.dateUpd = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDateTime.parse(_v.replace(" ", "T")) : null; }
        this.name = XmlHelper.readMultiLang(el, "name");
        this.address1 = XmlHelper.readMultiLang(el, "address1");
        this.address2 = XmlHelper.readMultiLang(el, "address2");
        this.note = XmlHelper.readMultiLang(el, "note");
    }

    /**
     * Validates required fields and max-size constraints before sending to the API.
     * @throws IllegalStateException if validation fails
     */
    public void validate() {
        if (idCountry == null) throw new IllegalStateException("'id_country' is required");
        if (postcode != null && postcode.length() > 12) throw new IllegalStateException("'postcode' exceeds max length of 12");
        if (city == null) throw new IllegalStateException("'city' is required");
        if (city != null && city.length() > 64) throw new IllegalStateException("'city' exceeds max length of 64");
        if (latitude != null && latitude.length() > 13) throw new IllegalStateException("'latitude' exceeds max length of 13");
        if (longitude != null && longitude.length() > 13) throw new IllegalStateException("'longitude' exceeds max length of 13");
        if (phone != null && phone.length() > 16) throw new IllegalStateException("'phone' exceeds max length of 16");
        if (fax != null && fax.length() > 16) throw new IllegalStateException("'fax' exceeds max length of 16");
        if (email != null && email.length() > 255) throw new IllegalStateException("'email' exceeds max length of 255");
        if (active == null) throw new IllegalStateException("'active' is required");
        if (name == null) throw new IllegalStateException("'name' is required");
        if (address1 == null) throw new IllegalStateException("'address1' is required");
    }

    public Integer getIdCountry() { return idCountry; }

    public void setIdCountry(Integer idCountry) { this.idCountry = idCountry; }

    public Integer getIdState() { return idState; }

    public void setIdState(Integer idState) { this.idState = idState; }

    public MultiLangField getHours() { return hours; }

    public void setHours(MultiLangField hours) { this.hours = hours; }

    public String getPostcode() { return postcode; }

    public void setPostcode(String postcode) { this.postcode = postcode; }

    public String getCity() { return city; }

    public void setCity(String city) { this.city = city; }

    public String getLatitude() { return latitude; }

    public void setLatitude(String latitude) { this.latitude = latitude; }

    public String getLongitude() { return longitude; }

    public void setLongitude(String longitude) { this.longitude = longitude; }

    public String getPhone() { return phone; }

    public void setPhone(String phone) { this.phone = phone; }

    public String getFax() { return fax; }

    public void setFax(String fax) { this.fax = fax; }

    public String getEmail() { return email; }

    public void setEmail(String email) { this.email = email; }

    public Boolean getActive() { return active; }

    public void setActive(Boolean active) { this.active = active; }

    public java.time.LocalDateTime getDateAdd() { return dateAdd; }

    public void setDateAdd(java.time.LocalDateTime dateAdd) { this.dateAdd = dateAdd; }

    public java.time.LocalDateTime getDateUpd() { return dateUpd; }

    public void setDateUpd(java.time.LocalDateTime dateUpd) { this.dateUpd = dateUpd; }

    public MultiLangField getName() { return name; }

    public void setName(MultiLangField name) { this.name = name; }

    public MultiLangField getAddress1() { return address1; }

    public void setAddress1(MultiLangField address1) { this.address1 = address1; }

    public MultiLangField getAddress2() { return address2; }

    public void setAddress2(MultiLangField address2) { this.address2 = address2; }

    public MultiLangField getNote() { return note; }

    public void setNote(MultiLangField note) { this.note = note; }

}
