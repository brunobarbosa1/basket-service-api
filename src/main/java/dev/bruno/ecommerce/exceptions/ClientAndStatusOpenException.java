package dev.bruno.ecommerce.exceptions;

public class ClientAndStatusOpenException extends RuntimeException {
    public ClientAndStatusOpenException(String message) {
        super(message);
    }
}
