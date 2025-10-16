package com.example.inventoryservice.controller;

import com.example.inventoryservice.dto.InventoryItemDto;
import com.example.inventoryservice.dto.StockUpdateResponse;
import com.example.inventoryservice.model.InventoryItem;
import com.example.inventoryservice.service.InventoryService;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
@Validated
public class InventoryController {

    private final InventoryService inventoryService;

    @GetMapping("/items/{itemCode}")
    public ResponseEntity<InventoryItemDto> getItemStock(@PathVariable String itemCode) {
        InventoryItem item = inventoryService.getItemStock(itemCode);
        InventoryItemDto dto = new InventoryItemDto(item.getItemCode(), item.getStockLevel());
        return ResponseEntity.ok(dto);
    }

    @PostMapping("/items/{itemCode}/decrease/{quantity}")
    public ResponseEntity<StockUpdateResponse> decreaseStock(@PathVariable String itemCode, @PathVariable @Min(value = 1, message = "Quantity must be greater than 0")  int quantity) {
        inventoryService.decreaseStock(itemCode, quantity);
        return ResponseEntity.ok(new StockUpdateResponse(itemCode, quantity, "Stock has been decreased."));
    }

}