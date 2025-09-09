package com.example.warehouse.messaging;

import com.example.storefront.dto.OrderDto;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class OrderEventListener {

    @RabbitListener(queues = "order.events")
    public void handleOrderCreated(OrderDto order) {
        System.out.println("📦 Warehouse recebeu evento: " + order);
    }
}
