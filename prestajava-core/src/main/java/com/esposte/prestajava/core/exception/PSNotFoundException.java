package com.esposte.prestajava.core.exception;

/** Thrown when a requested resource does not exist (HTTP 404). */
public class PSNotFoundException extends PSException {

    public PSNotFoundException(String resourceName, int id) {
        super(404, resourceName + " with id=" + id + " not found");
    }

    public PSNotFoundException(String message) {
        super(404, message);
    }
}
