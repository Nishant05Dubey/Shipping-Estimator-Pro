package com.jumbotail.shipping.exception;

public class NoWarehouseFoundException extends RuntimeException {
    public NoWarehouseFoundException(String message) {
        super(message);
    }
}
