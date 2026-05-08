package com.esposte.prestajava.core.exception;

/** Thrown when the client sends a request that violates API preconditions (e.g. missing ID). */
public class PSClientException extends PSException {

    public PSClientException(String message) {
        super(message);
    }
}
