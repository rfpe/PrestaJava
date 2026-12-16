package com.esposte.prestajava.core;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Fields of a PrestaShop response that an entity class does not map, kept so that
 * {@code update()} sends them back unchanged.
 * <p>
 * PrestaShop's {@code PUT} replaces the whole resource: a field missing from the request is
 * reset. Without this, updating an entity on a PrestaShop version that has fields the class
 * does not know (e.g. {@code available_now} on 8.2.9 combinations) would silently erase them.
 * </p>
 * <ul>
 *   <li>{@code associations} is never captured: PrestaShop keeps associations that a
 *       {@code PUT} omits, which is the library's existing behaviour.</li>
 *   <li>{@code xlink:href} attributes are dropped: PrestaShop rejects them in requests
 *       unless the namespace is declared, and ignores them anyway.</li>
 *   <li>A captured field that is read-only on the server makes {@code update()} fail with
 *       an explicit PrestaShop error naming it, rather than losing data silently.</li>
 * </ul>
 */
public final class UnmappedFields {

    private static final UnmappedFields EMPTY = new UnmappedFields(Collections.emptyMap());
    private static final String ASSOCIATIONS = "associations";

    /** Detached copies, owned by a private document, keyed by element name in response order. */
    private final Map<String, Element> fields;

    private UnmappedFields(Map<String, Element> fields) {
        this.fields = fields;
    }

    public static UnmappedFields empty() {
        return EMPTY;
    }

    /**
     * Copies the direct children of {@code entity} whose names are not in {@code mappedNames}.
     *
     * @param entity      the entity element of a response, e.g. {@code <product>}
     * @param mappedNames XML names the entity class reads itself
     */
    public static UnmappedFields capture(Element entity, Set<String> mappedNames) {
        if (entity == null) return EMPTY;
        Document owner = null;
        Map<String, Element> captured = new LinkedHashMap<>();
        NodeList children = entity.getChildNodes();
        for (int i = 0; i < children.getLength(); i++) {
            Node node = children.item(i);
            if (node.getNodeType() != Node.ELEMENT_NODE) continue;
            String name = node.getNodeName();
            if (mappedNames.contains(name) || ASSOCIATIONS.equals(name) || captured.containsKey(name)) continue;
            if (owner == null) owner = XmlHelper.newDocument();
            Element copy = (Element) owner.importNode(node, true);
            removeXlinkAttributes(copy);
            captured.put(name, copy);
        }
        return captured.isEmpty() ? EMPTY : new UnmappedFields(Collections.unmodifiableMap(captured));
    }

    /**
     * Appends copies of the captured fields to {@code target}, skipping any name that
     * {@code target} already has (a mapped value always wins).
     */
    public void appendTo(Element target) {
        if (fields.isEmpty()) return;
        Document doc = target.getOwnerDocument();
        for (Map.Entry<String, Element> field : fields.entrySet()) {
            if (XmlHelper.firstChild(target, field.getKey()) == null) {
                target.appendChild(doc.importNode(field.getValue(), true));
            }
        }
    }

    /** Names of the captured fields, in response order. */
    public Set<String> names() {
        return Collections.unmodifiableSet(new LinkedHashSet<>(fields.keySet()));
    }

    /** Text content of a captured field (trimmed), or null if it was not captured. */
    public String text(String name) {
        Element field = fields.get(name);
        return field == null ? null : field.getTextContent().trim();
    }

    public boolean isEmpty() {
        return fields.isEmpty();
    }

    @Override
    public String toString() {
        return "UnmappedFields" + fields.keySet();
    }

    private static void removeXlinkAttributes(Element element) {
        NamedNodeMap attributes = element.getAttributes();
        List<String> xlink = new ArrayList<>();
        for (int i = 0; i < attributes.getLength(); i++) {
            String name = attributes.item(i).getNodeName();
            if (name.startsWith("xlink:")) xlink.add(name);
        }
        xlink.forEach(element::removeAttribute);
        NodeList children = element.getChildNodes();
        for (int i = 0; i < children.getLength(); i++) {
            if (children.item(i).getNodeType() == Node.ELEMENT_NODE) {
                removeXlinkAttributes((Element) children.item(i));
            }
        }
    }
}
