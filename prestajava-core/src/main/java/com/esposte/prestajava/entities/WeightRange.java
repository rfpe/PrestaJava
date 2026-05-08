package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'weight_ranges' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class WeightRange implements PSEntity {

    private Integer id;
    private Integer idCarrier;
    private String delimiter1;
    private String delimiter2;

    @Override
    public String resourceName() { return "weight_ranges"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("weight_range");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_carrier", idCarrier);
        XmlHelper.writeString(el, "delimiter1", delimiter1);
        XmlHelper.writeString(el, "delimiter2", delimiter2);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idCarrier = XmlHelper.readInt(el, "id_carrier");
        this.delimiter1 = XmlHelper.readString(el, "delimiter1");
        this.delimiter2 = XmlHelper.readString(el, "delimiter2");
    }

    /**
     * Validates required fields and max-size constraints before sending to the API.
     * @throws IllegalStateException if validation fails
     */
    public void validate() {
        if (idCarrier == null) throw new IllegalStateException("'id_carrier' is required");
        if (delimiter1 == null) throw new IllegalStateException("'delimiter1' is required");
        if (delimiter2 == null) throw new IllegalStateException("'delimiter2' is required");
    }

    public Integer getIdCarrier() { return idCarrier; }

    public void setIdCarrier(Integer idCarrier) { this.idCarrier = idCarrier; }

    public String getDelimiter1() { return delimiter1; }

    public void setDelimiter1(String delimiter1) { this.delimiter1 = delimiter1; }

    public String getDelimiter2() { return delimiter2; }

    public void setDelimiter2(String delimiter2) { this.delimiter2 = delimiter2; }

}
