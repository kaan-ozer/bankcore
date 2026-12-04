package com.bankcore.notification.messaging;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class TransferEventConsumer {

    @RabbitListener(queues = "notification.queue")
    public void consume(String message) {
        System.out.println("MESSAGE RECEIVED: " + message);
    }
}