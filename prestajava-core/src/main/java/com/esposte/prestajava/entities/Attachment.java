package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.MultiLangField;
import com.esposte.prestajava.core.PSEntity;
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
        XmlHelper.writeString(el, "file_size", fileSize);
        XmlHelper.writeString(el, "mime", mime);
        XmlHelper.writeMultiLang(el, "name", name);
        XmlHelper.writeMultiLang(el, "description", description);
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
    }

    /**
     * Validates required fields and max-size constraints before sending to the API.
     * @throws IllegalStateException if validation fails
     */
    public void validate() {
        if (file == null) throw new IllegalStateException("'file' is required");
        if (file != null && file.length() > 40) throw new IllegalStateException("'file' exceeds max length of 40");
        if (fileName != null && fileName.length() > 128) throw new IllegalStateException("'file_name' exceeds max length of 128");
        if (mime == null) throw new IllegalStateException("'mime' is required");
        if (mime != null && mime.length() > 128) throw new IllegalStateException("'mime' exceeds max length of 128");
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
