package com.example.inventoryservice.service;

import com.example.inventoryservice.exception.InsufficientStockException;
import com.example.inventoryservice.exception.ItemNotFoundException;
import com.example.inventoryservice.model.InventoryItem;
import com.example.inventoryservice.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final InventoryRepository inventoryRepository;

    public InventoryItem getItemStock(String itemCode) {
        return inventoryRepository.findByItemCode(itemCode)
                .orElseThrow(() -> new ItemNotFoundException(itemCode));
    }

    @Transactional
    public void decreaseStock(String itemCode, int quantity) {
        InventoryItem item = inventoryRepository.findByItemCode(itemCode)
                .orElseThrow(() -> new ItemNotFoundException(itemCode));
        if (item.getStockLevel() < quantity) {
            throw new InsufficientStockException(itemCode, quantity, item.getStockLevel());
        }
        item.setStockLevel(item.getStockLevel() - quantity);
        inventoryRepository.save(item);
    }

}