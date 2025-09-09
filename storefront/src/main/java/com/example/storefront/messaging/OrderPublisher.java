package com.example.storefront.messaging;

import com.example.storefront.dto.OrderDto;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderPublisher {
    private final RabbitTemplate rabbitTemplate;

    public void publishOrderCreated(OrderDto order) {
        rabbitTemplate.convertAndSend("app.topic", "order.created", order);
    }
}
