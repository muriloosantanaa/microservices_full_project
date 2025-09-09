package com.example.warehouse.controller;

import com.example.warehouse.dto.ReserveRequest;
import com.example.warehouse.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {
    private final InventoryService service;

    @PostMapping("/reserve")
    public ResponseEntity<?> reserve(@RequestBody ReserveRequest req) {
        boolean ok = service.reserve(req.productId(), req.quantity());
        return ResponseEntity.ok(Map.of("success", ok));
    }
}
