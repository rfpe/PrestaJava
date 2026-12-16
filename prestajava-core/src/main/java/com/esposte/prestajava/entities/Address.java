package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'addresses' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class Address implements PSEntity {

    private Integer id;
    private Integer idCustomer;
    private Integer idManufacturer;
    private Integer idSupplier;
    private Integer idWarehouse;
    private Integer idCountry;
    private Integer idState;
    private String alias;
    private String company;
    private String lastname;
    private String firstname;
    private String vatNumber;
    private String address1;
    private String address2;
    private String postcode;
    private String city;
    private String other;
    private String phone;
    private String phoneMobile;
    private String dni;
    private Boolean deleted;
    private java.time.LocalDateTime dateAdd;
    private java.time.LocalDateTime dateUpd;

    @Override
    public String resourceName() { return "addresses"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("address");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_customer", idCustomer);
        XmlHelper.writeInt(el, "id_manufacturer", idManufacturer);
        XmlHelper.writeInt(el, "id_supplier", idSupplier);
        XmlHelper.writeInt(el, "id_warehouse", idWarehouse);
        XmlHelper.writeInt(el, "id_country", idCountry);
        XmlHelper.writeInt(el, "id_state", idState);
        XmlHelper.writeString(el, "alias", alias);
        XmlHelper.writeString(el, "company", company);
        XmlHelper.writeString(el, "lastname", lastname);
        XmlHelper.writeString(el, "firstname", firstname);
        XmlHelper.writeString(el, "vat_number", vatNumber);
        XmlHelper.writeString(el, "address1", address1);
        XmlHelper.writeString(el, "address2", address2);
        XmlHelper.writeString(el, "postcode", postcode);
        XmlHelper.writeString(el, "city", city);
        XmlHelper.writeString(el, "other", other);
        XmlHelper.writeString(el, "phone", phone);
        XmlHelper.writeString(el, "phone_mobile", phoneMobile);
        XmlHelper.writeString(el, "dni", dni);
        XmlHelper.writeBoolean(el, "deleted", deleted);
        XmlHelper.writeString(el, "date_add", dateAdd != null ? dateAdd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        XmlHelper.writeString(el, "date_upd", dateUpd != null ? dateUpd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idCustomer = XmlHelper.readInt(el, "id_customer");
        this.idManufacturer = XmlHelper.readInt(el, "id_manufacturer");
        this.idSupplier = XmlHelper.readInt(el, "id_supplier");
        this.idWarehouse = XmlHelper.readInt(el, "id_warehouse");
        this.idCountry = XmlHelper.readInt(el, "id_country");
        this.idState = XmlHelper.readInt(el, "id_state");
        this.alias = XmlHelper.readString(el, "alias");
        this.company = XmlHelper.readString(el, "company");
        this.lastname = XmlHelper.readString(el, "lastname");
        this.firstname = XmlHelper.readString(el, "firstname");
        this.vatNumber = XmlHelper.readString(el, "vat_number");
        this.address1 = XmlHelper.readString(el, "address1");
        this.address2 = XmlHelper.readString(el, "address2");
        this.postcode = XmlHelper.readString(el, "postcode");
        this.city = XmlHelper.readString(el, "city");
        this.other = XmlHelper.readString(el, "other");
        this.phone = XmlHelper.readString(el, "phone");
        this.phoneMobile = XmlHelper.readString(el, "phone_mobile");
        this.dni = XmlHelper.readString(el, "dni");
        this.deleted = XmlHelper.readBoolean(el, "deleted");
        { String _v = XmlHelper.readString(el, "date_add"); this.dateAdd = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDateTime.parse(_v.replace(" ", "T")) : null; }
        { String _v = XmlHelper.readString(el, "date_upd"); this.dateUpd = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDateTime.parse(_v.replace(" ", "T")) : null; }
    }

    /**
     * Validates required fields and max-size constraints before sending to the API.
     * @throws IllegalStateException if validation fails
     */
    public void validate() {
        if (idCountry == null) throw new IllegalStateException("'id_country' is required");
        if (alias == null) throw new IllegalStateException("'alias' is required");
        if (alias != null && alias.length() > 32) throw new IllegalStateException("'alias' exceeds max length of 32");
        if (company != null && company.length() > 255) throw new IllegalStateException("'company' exceeds max length of 255");
        if (lastname == null) throw new IllegalStateException("'lastname' is required");
        if (lastname != null && lastname.length() > 255) throw new IllegalStateException("'lastname' exceeds max length of 255");
        if (firstname == null) throw new IllegalStateException("'firstname' is required");
        if (firstname != null && firstname.length() > 255) throw new IllegalStateException("'firstname' exceeds max length of 255");
        if (address1 == null) throw new IllegalStateException("'address1' is required");
        if (address1 != null && address1.length() > 128) throw new IllegalStateException("'address1' exceeds max length of 128");
        if (address2 != null && address2.length() > 128) throw new IllegalStateException("'address2' exceeds max length of 128");
        if (postcode != null && postcode.length() > 12) throw new IllegalStateException("'postcode' exceeds max length of 12");
        if (city == null) throw new IllegalStateException("'city' is required");
        if (city != null && city.length() > 64) throw new IllegalStateException("'city' exceeds max length of 64");
        if (other != null && other.length() > 300) throw new IllegalStateException("'other' exceeds max length of 300");
        if (phone != null && phone.length() > 32) throw new IllegalStateException("'phone' exceeds max length of 32");
        if (phoneMobile != null && phoneMobile.length() > 32) throw new IllegalStateException("'phone_mobile' exceeds max length of 32");
        if (dni != null && dni.length() > 16) throw new IllegalStateException("'dni' exceeds max length of 16");
    }

    public Integer getIdCustomer() { return idCustomer; }

    public void setIdCustomer(Integer idCustomer) { this.idCustomer = idCustomer; }

    public Integer getIdManufacturer() { return idManufacturer; }

    public void setIdManufacturer(Integer idManufacturer) { this.idManufacturer = idManufacturer; }

    public Integer getIdSupplier() { return idSupplier; }

    public void setIdSupplier(Integer idSupplier) { this.idSupplier = idSupplier; }

    public Integer getIdWarehouse() { return idWarehouse; }

    public void setIdWarehouse(Integer idWarehouse) { this.idWarehouse = idWarehouse; }

    public Integer getIdCountry() { return idCountry; }

    public void setIdCountry(Integer idCountry) { this.idCountry = idCountry; }

    public Integer getIdState() { return idState; }

    public void setIdState(Integer idState) { this.idState = idState; }

    public String getAlias() { return alias; }

    public void setAlias(String alias) { this.alias = alias; }

    public String getCompany() { return company; }

    public void setCompany(String company) { this.company = company; }

    public String getLastname() { return lastname; }

    public void setLastname(String lastname) { this.lastname = lastname; }

    public String getFirstname() { return firstname; }

    public void setFirstname(String firstname) { this.firstname = firstname; }

    public String getVatNumber() { return vatNumber; }

    public void setVatNumber(String vatNumber) { this.vatNumber = vatNumber; }

    public String getAddress1() { return address1; }

    public void setAddress1(String address1) { this.address1 = address1; }

    public String getAddress2() { return address2; }

    public void setAddress2(String address2) { this.address2 = address2; }

    public String getPostcode() { return postcode; }

    public void setPostcode(String postcode) { this.postcode = postcode; }

    public String getCity() { return city; }

    public void setCity(String city) { this.city = city; }

    public String getOther() { return other; }

    public void setOther(String other) { this.other = other; }

    public String getPhone() { return phone; }

    public void setPhone(String phone) { this.phone = phone; }

    public String getPhoneMobile() { return phoneMobile; }

    public void setPhoneMobile(String phoneMobile) { this.phoneMobile = phoneMobile; }

    public String getDni() { return dni; }

    public void setDni(String dni) { this.dni = dni; }

    public Boolean getDeleted() { return deleted; }

    public void setDeleted(Boolean deleted) { this.deleted = deleted; }

    public java.time.LocalDateTime getDateAdd() { return dateAdd; }

    public void setDateAdd(java.time.LocalDateTime dateAdd) { this.dateAdd = dateAdd; }

    public java.time.LocalDateTime getDateUpd() { return dateUpd; }

    public void setDateUpd(java.time.LocalDateTime dateUpd) { this.dateUpd = dateUpd; }

}
