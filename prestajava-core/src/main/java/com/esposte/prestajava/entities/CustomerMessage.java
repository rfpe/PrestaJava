package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'customer_messages' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class CustomerMessage implements PSEntity {

    private Integer id;
    private Integer idEmployee;
    private Integer idCustomerThread;
    private String ipAddress;
    private String message;
    private String fileName;
    private String userAgent;
    private String psPrivate;
    private java.time.LocalDateTime dateAdd;
    private java.time.LocalDateTime dateUpd;
    private String read;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_employee",
            "id_customer_thread",
            "ip_address",
            "message",
            "file_name",
            "user_agent",
            "private",
            "date_add",
            "date_upd",
            "read");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "customer_messages"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("customer_message");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_employee", idEmployee);
        XmlHelper.writeInt(el, "id_customer_thread", idCustomerThread);
        XmlHelper.writeString(el, "ip_address", ipAddress);
        XmlHelper.writeString(el, "message", message);
        XmlHelper.writeString(el, "file_name", fileName);
        XmlHelper.writeString(el, "user_agent", userAgent);
        XmlHelper.writeString(el, "private", psPrivate == null || psPrivate.isEmpty() ? null : psPrivate);
        XmlHelper.writeString(el, "date_add", dateAdd != null ? dateAdd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        XmlHelper.writeString(el, "date_upd", dateUpd != null ? dateUpd.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : null);
        XmlHelper.writeString(el, "read", read == null || read.isEmpty() ? null : read);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idEmployee = XmlHelper.readInt(el, "id_employee");
        this.idCustomerThread = XmlHelper.readInt(el, "id_customer_thread");
        this.ipAddress = XmlHelper.readString(el, "ip_address");
        this.message = XmlHelper.readString(el, "message");
        this.fileName = XmlHelper.readString(el, "file_name");
        this.userAgent = XmlHelper.readString(el, "user_agent");
        this.psPrivate = XmlHelper.readString(el, "private");
        { String _v = XmlHelper.readString(el, "date_add"); this.dateAdd = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDateTime.parse(_v.replace(" ", "T")) : null; }
        { String _v = XmlHelper.readString(el, "date_upd"); this.dateUpd = (_v != null && !_v.isEmpty() && !_v.startsWith("0000")) ? java.time.LocalDateTime.parse(_v.replace(" ", "T")) : null; }
        this.read = XmlHelper.readString(el, "read");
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
        if (message == null) throw new IllegalStateException("'message' is required");
    }

    public Integer getIdEmployee() { return idEmployee; }

    public void setIdEmployee(Integer idEmployee) { this.idEmployee = idEmployee; }

    public Integer getIdCustomerThread() { return idCustomerThread; }

    public void setIdCustomerThread(Integer idCustomerThread) { this.idCustomerThread = idCustomerThread; }

    public String getIpAddress() { return ipAddress; }

    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }

    public String getMessage() { return message; }

    public void setMessage(String message) { this.message = message; }

    public String getFileName() { return fileName; }

    public void setFileName(String fileName) { this.fileName = fileName; }

    public String getUserAgent() { return userAgent; }

    public void setUserAgent(String userAgent) { this.userAgent = userAgent; }

    public String getPsPrivate() { return psPrivate; }

    public void setPsPrivate(String psPrivate) { this.psPrivate = psPrivate; }

    public java.time.LocalDateTime getDateAdd() { return dateAdd; }

    public void setDateAdd(java.time.LocalDateTime dateAdd) { this.dateAdd = dateAdd; }

    public java.time.LocalDateTime getDateUpd() { return dateUpd; }

    public void setDateUpd(java.time.LocalDateTime dateUpd) { this.dateUpd = dateUpd; }

    public String getRead() { return read; }

    public void setRead(String read) { this.read = read; }

}
