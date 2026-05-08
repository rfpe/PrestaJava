package com.esposte.prestajava.core;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Contract implemented by all generated (and manual) PrestaShop entity classes.
 * Tested against PrestaShop 8.x WebService API; not yet validated on PrestaShop 9.
 * XML serialization is generated directly into each entity to avoid any XML framework dependency.
 */
public interface PSEntity {

    Integer getId();

    void setId(Integer id);

    /** The PrestaShop REST resource name, e.g. "products", "categories". */
    String resourceName();

    /** Serializes this entity into an XML element owned by the given document. */
    Element toXml(Document doc);

    /** Populates this entity's fields from the given XML element. */
    void fromXml(Element element);
}
