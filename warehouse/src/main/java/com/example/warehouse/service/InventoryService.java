package com.example.warehouse.service;

import org.springframework.stereotype.Service;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class InventoryService {
    private final ConcurrentHashMap<String, Integer> stock = new ConcurrentHashMap<>();

    public InventoryService() {
        stock.put("p1", 10);
        stock.put("p2", 5);
    }

    public boolean reserve(String productId, int qty) {
        return stock.compute(productId, (k, v) -> {
            if (v == null || v < qty) return v;
            return v - qty;
        }) != null && stock.get(productId) >= 0;
    }
}
