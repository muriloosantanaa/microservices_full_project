package com.example.storefront.client;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import java.util.Map;

@Component
public class WarehouseClient {
    private final WebClient webClient = WebClient.create("http://localhost:8081");

    public boolean reserve(String productId, int quantity) {
        Map<String, Object> req = Map.of("productId", productId, "quantity", quantity);
        Boolean success = webClient.post()
                .uri("/api/inventory/reserve")
                .bodyValue(req)
                .retrieve()
                .bodyToMono(Map.class)
                .map(resp -> (Boolean) resp.get("success"))
                .block();
        return success != null && success;
    }
}
