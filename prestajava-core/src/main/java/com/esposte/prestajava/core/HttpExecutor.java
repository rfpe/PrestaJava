package com.esposte.prestajava.core;

import com.esposte.prestajava.core.exception.*;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.time.Duration;
import java.util.Base64;
import java.util.UUID;

/**
 * Thin wrapper around {@link java.net.http.HttpClient}.
 * Handles authentication, XML content negotiation, error mapping, and multipart uploads.
 * Returns raw response body strings; callers handle XML parsing.
 */
public class HttpExecutor {

    private final String baseUrl;
    private final String basicAuthHeader;
    private final HttpClient httpClient;

    public HttpExecutor(String baseUrl, String apiKey) {
        this.baseUrl = baseUrl.endsWith("/") ? baseUrl : baseUrl + "/";
        // PrestaShop uses the API key as the username with an empty password
        String credentials = apiKey + ":";
        this.basicAuthHeader = "Basic " + Base64.getEncoder()
                .encodeToString(credentials.getBytes(StandardCharsets.UTF_8));
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();
    }

    // -------------------------------------------------------------------------
    // CRUD methods
    // -------------------------------------------------------------------------

    public String get(String path) {
        HttpRequest request = xmlRequest(path).GET().build();
        return execute(request);
    }

    public String post(String path, String xmlBody) {
        HttpRequest request = xmlRequest(path)
                .POST(HttpRequest.BodyPublishers.ofString(xmlBody, StandardCharsets.UTF_8))
                .build();
        return execute(request);
    }

    public String put(String path, String xmlBody) {
        HttpRequest request = xmlRequest(path)
                .PUT(HttpRequest.BodyPublishers.ofString(xmlBody, StandardCharsets.UTF_8))
                .build();
        return execute(request);
    }

    public void delete(String path) {
        HttpRequest request = xmlRequest(path)
                .DELETE()
                .build();
        execute(request);
    }

    /**
     * Uploads a file as multipart/form-data to an image endpoint.
     * Returns the raw XML response.
     */
    public String uploadImage(String path, File imageFile) {
        byte[] fileBytes;
        try {
            fileBytes = Files.readAllBytes(imageFile.toPath());
        } catch (IOException e) {
            throw new PSApiException(0, "Image upload failed: cannot read " + imageFile + ": " + e.getMessage(), e);
        }
        // Only the file read is wrapped: HTTP errors keep their specific type
        // (PSAuthException, PSValidationException, ...) from execute().
        String boundary = UUID.randomUUID().toString();
        // Strip characters that could break out of the quoted filename or inject
        // extra multipart headers (quotes, backslashes, CR/LF and other control chars).
        String fileName = imageFile.getName().replaceAll("[\"\\\\\\p{Cntrl}]", "_");

        String header = "--" + boundary + "\r\n"
                + "Content-Disposition: form-data; name=\"image\"; filename=\"" + fileName + "\"\r\n"
                + "Content-Type: " + detectMimeType(fileName) + "\r\n\r\n";
        String footer = "\r\n--" + boundary + "--\r\n";

        byte[] headerBytes = header.getBytes(StandardCharsets.UTF_8);
        byte[] footerBytes = footer.getBytes(StandardCharsets.UTF_8);
        byte[] body = new byte[headerBytes.length + fileBytes.length + footerBytes.length];
        System.arraycopy(headerBytes, 0, body, 0, headerBytes.length);
        System.arraycopy(fileBytes, 0, body, headerBytes.length, fileBytes.length);
        System.arraycopy(footerBytes, 0, body, headerBytes.length + fileBytes.length, footerBytes.length);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "api/" + path))
                .timeout(Duration.ofSeconds(30))
                .header("Authorization", basicAuthHeader)
                .header("Content-Type", "multipart/form-data; boundary=" + boundary)
                .POST(HttpRequest.BodyPublishers.ofByteArray(body))
                .build();
        return execute(request);
    }

    // -------------------------------------------------------------------------
    // Internal helpers
    // -------------------------------------------------------------------------

    private HttpRequest.Builder xmlRequest(String path) {
        return HttpRequest.newBuilder()
                .uri(buildUri(path))
                .timeout(Duration.ofSeconds(30))
                .header("Authorization", basicAuthHeader)
                .header("Accept", "application/xml")
                .header("Content-Type", "application/xml; charset=UTF-8");
    }

    private URI buildUri(String path) {
        // PrestaShop filter URLs contain [ ] and % wildcards that are technically invalid
        // in a URI query string. URI.create() is lenient about [ ] but rejects bare % that
        // is not a valid percent-encoded sequence (e.g. %a%). We pre-encode bare % as %25
        // so the URL parses cleanly; PHP/PrestaShop URL-decodes %25 back to % on receipt.
        int q = path.indexOf('?');
        String rawUrl;
        if (q < 0) {
            rawUrl = baseUrl + "api/" + path;
        } else {
            String query = path.substring(q + 1)
                    // Replace bare % not already followed by two hex digits
                    .replaceAll("%(?![0-9A-Fa-f]{2})", "%25");
            rawUrl = baseUrl + "api/" + path.substring(0, q) + "?" + query;
        }
        return URI.create(rawUrl);
    }

    private String execute(HttpRequest request) {
        try {
            HttpResponse<String> response = httpClient.send(request,
                    HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
            return handleResponse(response);
        } catch (InterruptedException e) {
            // Restore the flag so callers (executors, cancellation) still see the interrupt
            Thread.currentThread().interrupt();
            throw new PSApiException(0, "HTTP request interrupted", e);
        } catch (IOException e) {
            throw new PSApiException(0, "HTTP request failed: " + e.getMessage(), e);
        }
    }

    private String handleResponse(HttpResponse<String> response) {
        int status = response.statusCode();
        if (status >= 200 && status < 300) {
            return response.body();
        }
        String body = response.body() != null ? response.body() : "";
        switch (status) {
            case 401:
            case 403:
                throw new PSAuthException(status, "Authentication failed. Check your API key and permissions.");
            case 404:
                throw new PSNotFoundException("Resource not found (404). URL: "
                        + response.request().uri());
            case 400:
            case 422:
                throw new PSValidationException(status, "Validation error from PrestaShop", parseErrors(body));
            default:
                throw new PSApiException(status, body);
        }
    }

    /** Extracts error messages from a PrestaShop XML error response body. */
    private java.util.List<String> parseErrors(String body) {
        if (body == null || body.isEmpty()) return java.util.Collections.emptyList();
        try {
            org.w3c.dom.Document doc = XmlHelper.parse(body);
            java.util.List<String> errors = new java.util.ArrayList<>();
            org.w3c.dom.NodeList messages = doc.getElementsByTagName("message");
            for (int i = 0; i < messages.getLength(); i++) {
                errors.add(messages.item(i).getTextContent());
            }
            return errors;
        } catch (Exception e) {
            return java.util.Collections.singletonList(body);
        }
    }

    private String detectMimeType(String fileName) {
        String lower = fileName.toLowerCase();
        if (lower.endsWith(".jpg") || lower.endsWith(".jpeg")) return "image/jpeg";
        if (lower.endsWith(".png")) return "image/png";
        if (lower.endsWith(".gif")) return "image/gif";
        if (lower.endsWith(".webp")) return "image/webp";
        return "application/octet-stream";
    }
}
