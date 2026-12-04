package com.bankcore.account.messaging;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;
import org.springframework.transaction.event.TransactionPhase;
import tools.jackson.databind.ObjectMapper;

@Component
public class TransferEventProducer {

    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;

    public TransferEventProducer(RabbitTemplate rabbitTemplate,
            ObjectMapper objectMapper) {
        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = objectMapper;
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void publish(TransferCompletedEvent event) {
        rabbitTemplate.convertAndSend(
                "bankcore.exchange",
                "transfer.completed",
                objectMapper.writeValueAsString(event));
    }
}