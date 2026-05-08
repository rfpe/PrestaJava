package com.esposte.prestajava.core.exception;

import java.util.Collections;
import java.util.List;

/** Thrown when PrestaShop rejects a request due to validation errors (HTTP 400/422). */
public class PSValidationException extends PSException {

    private final List<String> errors;

    public PSValidationException(int statusCode, String message, List<String> errors) {
        super(statusCode, buildMessage(message, errors));
        this.errors = errors != null ? Collections.unmodifiableList(errors) : Collections.emptyList();
    }

    private static String buildMessage(String message, List<String> errors) {
        if (errors == null || errors.isEmpty()) {
            return message;
        }
        return message + ": " + errors;
    }

    public PSValidationException(int statusCode, String message) {
        this(statusCode, message, Collections.emptyList());
    }

    /** Structured error messages extracted from the PrestaShop error response body. */
    public List<String> getErrors() {
        return errors;
    }
}
