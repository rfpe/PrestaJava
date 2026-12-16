package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.UnmappedFields;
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

    private static final java.util.Set<String> MAPPED_FIELDS = java.util.Set.of(
            "id",
            "id_carrier",
            "delimiter1",
            "delimiter2");

    private UnmappedFields unmappedFields = UnmappedFields.empty();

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
        XmlHelper.writeString(el, "delimiter1", delimiter1 == null || delimiter1.isEmpty() ? null : delimiter1);
        XmlHelper.writeString(el, "delimiter2", delimiter2 == null || delimiter2.isEmpty() ? null : delimiter2);
        unmappedFields.appendTo(el);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idCarrier = XmlHelper.readInt(el, "id_carrier");
        this.delimiter1 = XmlHelper.readString(el, "delimiter1");
        this.delimiter2 = XmlHelper.readString(el, "delimiter2");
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
