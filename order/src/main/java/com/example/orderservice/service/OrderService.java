package com.example.orderservice.service;

import com.example.orderservice.client.InventoryClient;
import com.example.orderservice.dto.OrderDto;
import com.example.orderservice.model.Order;
import com.example.orderservice.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final InventoryClient inventoryClient;

    public Order createOrder(OrderDto orderDto) {
        Order order = Order.builder().itemCode(orderDto.getItemCode()).quantity(orderDto.getQuantity()).build();
        boolean isAvailable = inventoryClient.checkItemAvailability(orderDto.getItemCode());
        if (isAvailable) {
            boolean stockDecreased = inventoryClient.decreaseStock(orderDto.getItemCode(), orderDto.getQuantity());
            if (stockDecreased) {
                order.setStatus("CONFIRMED");
            } else {
                order.setStatus("OUT_OF_STOCK");
            }
        } else {
            order.setStatus("UNDEFINED");
        }
        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

}