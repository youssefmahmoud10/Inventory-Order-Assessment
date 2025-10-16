package com.example.inventoryservice.exception;

public class InsufficientStockException extends RuntimeException {
    public InsufficientStockException(String itemCode, int requested, int available) {
        super("Insufficient stock for item '" + itemCode + "'. Requested: " + requested + ", Available: " + available);
    }
}