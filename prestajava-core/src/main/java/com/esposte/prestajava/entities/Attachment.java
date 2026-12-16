package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.MultiLangField;
import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'attachments' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class Attachment implements PSEntity {

    private Integer id;
    private String file;
    private String fileName;
    private String fileSize;
    private String mime;
    private MultiLangField name;
    private MultiLangField description;

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "file",
            "file_name",
            "file_size",
            "mime",
            "name",
            "description");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

    @Override
    public String resourceName() { return "attachments"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("attachment");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeString(el, "file", file);
        XmlHelper.writeString(el, "file_name", fileName);
        XmlHelper.writeString(el, "file_size", fileSize == null || fileSize.isEmpty() ? null : fileSize);
        XmlHelper.writeString(el, "mime", mime);
        XmlHelper.writeMultiLang(el, "name", name);
        XmlHelper.writeMultiLang(el, "description", description);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.file = XmlHelper.readString(el, "file");
        this.fileName = XmlHelper.readString(el, "file_name");
        this.fileSize = XmlHelper.readString(el, "file_size");
        this.mime = XmlHelper.readString(el, "mime");
        this.name = XmlHelper.readMultiLang(el, "name");
        this.description = XmlHelper.readMultiLang(el, "description");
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
        if (file == null) throw new IllegalStateException("'file' is required");
        if (mime == null) throw new IllegalStateException("'mime' is required");
        if (name == null) throw new IllegalStateException("'name' is required");
    }

    public String getFile() { return file; }

    public void setFile(String file) { this.file = file; }

    public String getFileName() { return fileName; }

    public void setFileName(String fileName) { this.fileName = fileName; }

    public String getFileSize() { return fileSize; }

    public void setFileSize(String fileSize) { this.fileSize = fileSize; }

    public String getMime() { return mime; }

    public void setMime(String mime) { this.mime = mime; }

    public MultiLangField getName() { return name; }

    public void setName(MultiLangField name) { this.name = name; }

    public MultiLangField getDescription() { return description; }

    public void setDescription(MultiLangField description) { this.description = description; }

}
