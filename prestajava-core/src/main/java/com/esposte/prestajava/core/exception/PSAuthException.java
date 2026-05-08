package com.esposte.prestajava.core.exception;

/** Thrown when the API key is missing, invalid, or lacks permission (HTTP 401/403). */
public class PSAuthException extends PSException {

    public PSAuthException(int statusCode, String message) {
        super(statusCode, message);
    }
}
