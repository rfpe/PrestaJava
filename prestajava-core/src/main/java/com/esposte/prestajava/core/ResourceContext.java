package com.esposte.prestajava.core;

import com.esposte.prestajava.core.exception.PSApiException;
import com.esposte.prestajava.core.exception.PSClientException;
import com.esposte.prestajava.core.exception.PSNotFoundException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Typed entry point for CRUD and filter operations on a single PrestaShop resource.
 *
 * <pre>{@code
 * ResourceContext<Product> products = client.resource(Product.class);
 * Product p     = products.get(42);
 * List<Integer> ids = products.list();
 * Product saved = products.create(p);
 * Product upd   = products.update(p);
 * products.delete(42);
 * }</pre>
 */
public class ResourceContext<T extends PSEntity> {

    private final Class<T> entityClass;
    private final HttpExecutor http;
    private final String resourceName;

    public ResourceContext(Class<T> entityClass, HttpExecutor http) {
        this.entityClass = entityClass;
        this.http = http;
        this.resourceName = newInstance().resourceName();
    }

    // -------------------------------------------------------------------------
    // CRUD
    // -------------------------------------------------------------------------

    public T get(int id) {
        String xml = http.get(resourceName + "/" + id + "?output_format=XML");
        Document doc = XmlHelper.parse(xml);
        Element entityEl = XmlHelper.unwrapEnvelope(doc);
        if (entityEl == null) {
            throw new PSNotFoundException(resourceName, id);
        }
        T entity = newInstance();
        entity.fromXml(entityEl);
        return entity;
    }

    /**
     * Returns all IDs for this resource.
     * Calls {@code GET /api/{resource}} which returns only IDs by default.
     */
    public List<Integer> list() {
        String xml = http.get(resourceName);
        Document doc = XmlHelper.parse(xml);
        Element root = doc.getDocumentElement(); // <prestashop>
        // Second-level element is the list container, e.g. <products>
        Element listEl = XmlHelper.firstChild(root, resourceName);
        if (listEl == null) return Collections.emptyList();

        List<Integer> ids = new ArrayList<>();
        NodeList children = listEl.getChildNodes();
        for (int i = 0; i < children.getLength(); i++) {
            if (children.item(i).getNodeType() == org.w3c.dom.Node.ELEMENT_NODE) {
                Element child = (Element) children.item(i);
                String idAttr = child.getAttribute("id");
                if (idAttr != null && !idAttr.isEmpty()) {
                    try {
                        ids.add(Integer.parseInt(idAttr));
                    } catch (NumberFormatException e) {
                        throw new PSApiException(0, "Malformed id in list response: " + e.getMessage(), e);
                    }
                }
            }
        }
        return ids;
    }

    public T create(T entity) {
        Document entityDoc = XmlHelper.newDocument();
        Element entityEl = entity.toXml(entityDoc);
        entityDoc.appendChild(entityEl);
        Document envelope = XmlHelper.wrapEnvelope(entityEl);
        String requestXml = XmlHelper.toString(envelope);

        String responseXml = http.post(resourceName, requestXml);
        Document responseDoc = XmlHelper.parse(responseXml);
        Element responseEl = XmlHelper.unwrapEnvelope(responseDoc);
        if (responseEl == null) {
            throw new PSApiException(0, "Unexpected response structure from create");
        }

        T created = newInstance();
        created.fromXml(responseEl);
        return created;
    }

    /**
     * Updates an existing resource via {@code PUT /api/{resource}/{id}}.
     * <p>
     * Requires {@code entity.getId()} to return a positive value. If the entity has no ID
     * (null or &lt;= 0) a {@link PSClientException} is thrown; without this guard the
     * request would silently target {@code /api/resource/null} or {@code /api/resource/0}.
     * </p>
     *
     * @throws PSClientException if the entity's ID is null or not a positive integer
     */
    public T update(T entity) {
        Integer id = entity.getId();
        if (id == null || id <= 0) {
            throw new PSClientException(
                    "update() requires a valid (positive) entity ID, but got: " + id);
        }
        Document entityDoc = XmlHelper.newDocument();
        Element entityEl = entity.toXml(entityDoc);
        entityDoc.appendChild(entityEl);
        Document envelope = XmlHelper.wrapEnvelope(entityEl);
        String requestXml = XmlHelper.toString(envelope);

        String responseXml = http.put(resourceName + "/" + id, requestXml);
        Document responseDoc = XmlHelper.parse(responseXml);
        Element responseEl = XmlHelper.unwrapEnvelope(responseDoc);
        if (responseEl == null) {
            throw new PSApiException(0, "Unexpected response structure from update");
        }

        T updated = newInstance();
        updated.fromXml(responseEl);
        return updated;
    }

    public void delete(int id) {
        http.delete(resourceName + "/" + id);
    }

    // -------------------------------------------------------------------------
    // Filter
    // -------------------------------------------------------------------------

    /** Returns a fluent filter builder for this resource. */
    public FilterQuery<T> filter() {
        return new FilterQuery<>(this);
    }

    /** Called by {@link FilterQuery} to execute the built query. */
    List<T> executeFilter(String queryString) {
        String xml = http.get(resourceName + "?" + queryString);
        Document doc = XmlHelper.parse(xml);
        Element root = doc.getDocumentElement();
        Element listEl = XmlHelper.firstChild(root, resourceName);
        if (listEl == null) return Collections.emptyList();

        List<T> results = new ArrayList<>();
        NodeList children = listEl.getChildNodes();
        for (int i = 0; i < children.getLength(); i++) {
            if (children.item(i).getNodeType() == org.w3c.dom.Node.ELEMENT_NODE) {
                T entity = newInstance();
                entity.fromXml((Element) children.item(i));
                results.add(entity);
            }
        }
        return results;
    }

    // -------------------------------------------------------------------------
    // Internal
    // -------------------------------------------------------------------------

    private T newInstance() {
        try {
            return entityClass.getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            throw new RuntimeException("Cannot instantiate " + entityClass.getName()
                    + ". Ensure it has a public no-arg constructor.", e);
        }
    }
}
