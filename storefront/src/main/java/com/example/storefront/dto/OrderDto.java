package com.example.storefront.dto;

import java.math.BigDecimal;

public record OrderDto(String orderId, String productId, int quantity, BigDecimal total) {}
