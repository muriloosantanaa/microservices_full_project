package com.example.storefront.controller;

import com.example.storefront.client.WarehouseClient;
import com.example.storefront.dto.OrderDto;
import com.example.storefront.messaging.OrderPublisher;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final WarehouseClient warehouseClient;
    private final OrderPublisher publisher;

    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody OrderDto order) {
        if (!warehouseClient.reserve(order.productId(), order.quantity())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Estoque insuficiente");
        }
        publisher.publishOrderCreated(order);
        return ResponseEntity.status(HttpStatus.CREATED).body(order);
    }
}
