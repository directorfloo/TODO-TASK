package org.example.exceptions;

public class NoEmailFound extends RuntimeException {
    public NoEmailFound(String message) {
        super(message);
    }
}
