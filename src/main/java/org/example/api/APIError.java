package org.example.api;

public class APIError extends Exception {
    public APIError(String message) {
        super(message);
    }
}
