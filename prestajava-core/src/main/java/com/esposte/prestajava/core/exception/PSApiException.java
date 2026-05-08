package com.esposte.prestajava.core.exception;

/** Thrown for unexpected HTTP errors not covered by more specific exception types. */
public class PSApiException extends PSException {

    private final String responseBody;

    public PSApiException(int statusCode, String responseBody) {
        super(statusCode, buildMessage(statusCode, responseBody));
        this.responseBody = responseBody;
    }

    private static String buildMessage(int statusCode, String responseBody) {
        String base = "PrestaShop API error " + statusCode;
        if (responseBody == null || responseBody.isBlank()) {
            return base;
        }
        String truncated = responseBody.length() > 200 ? responseBody.substring(0, 200) : responseBody;
        return base + ": " + truncated;
    }

    public PSApiException(int statusCode, String message, Throwable cause) {
        super(statusCode, message, cause);
        this.responseBody = null;
    }

    public String getResponseBody() {
        return responseBody;
    }
}
