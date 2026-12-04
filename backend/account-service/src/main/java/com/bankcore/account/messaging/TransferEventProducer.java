package com.bankcore.account.messaging;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class TransferEventProducer {

    private final RabbitTemplate rabbitTemplate;

    public TransferEventProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publish(String message) {
        rabbitTemplate.convertAndSend(
                "bankcore.exchange",
                "transfer.completed",
                message);
    }
}