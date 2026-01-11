package org.example.exceptions;

public class taskNotCompleted extends RuntimeException {
    public taskNotCompleted(String message) {
        super(message);
    }
}
