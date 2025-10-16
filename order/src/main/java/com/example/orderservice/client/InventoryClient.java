package com.example.orderservice.client;

import com.example.orderservice.dto.InventoryItemDto;
import com.example.orderservice.dto.StockUpdateResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Component
public class InventoryClient {

    private final RestTemplate restTemplate;

    public InventoryClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public boolean checkItemAvailability(String itemCode) {
        String url = "http://localhost:8081/inventory/items/" + itemCode;
        try {
            InventoryItemDto response = restTemplate.getForObject(url, InventoryItemDto.class);
            return true;
        } catch (RestClientException e) {
            return false;
        }
    }

    public boolean decreaseStock(String itemCode, int quantity) {
        String url = "http://localhost:8081/inventory/items/" + itemCode + "/decrease/" + quantity;
        try {
            StockUpdateResponse response = restTemplate.postForObject(url, null, StockUpdateResponse.class);
            return true;
        } catch (RestClientException e) {
            return false;
        }
    }

}