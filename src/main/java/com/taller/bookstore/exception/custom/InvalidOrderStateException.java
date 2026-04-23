package com.taller.bookstore.exception.custom;

public class InvalidOrderStateException extends RuntimeException {
    public InvalidOrderStateException(String action, String currentStatus) {
        super("No se puede realizar '" + action + "' sobre un pedido en estado " + currentStatus);
    }
}
