package com.esposte.prestajava.core.exception;

/** Base runtime exception for all PrestaShop API errors. */
public class PSException extends RuntimeException {

    private final int statusCode;

    public PSException(String message) {
        super(message);
        this.statusCode = 0;
    }

    public PSException(int statusCode, String message) {
        super(message);
        this.statusCode = statusCode;
    }

    public PSException(int statusCode, String message, Throwable cause) {
        super(message, cause);
        this.statusCode = statusCode;
    }

    public int getStatusCode() {
        return statusCode;
    }
}
