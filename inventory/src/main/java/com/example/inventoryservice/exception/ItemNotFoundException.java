package com.example.inventoryservice.exception;

public class ItemNotFoundException extends RuntimeException {
    public ItemNotFoundException(String itemCode) {
        super("Item with code '" + itemCode + "' not found in inventory.");
    }
}