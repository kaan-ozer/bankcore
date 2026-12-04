package com.bankcore.account.messaging;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class OutboxEventWriter {

    private final JdbcTemplate jdbcTemplate;
    private final ObjectMapper objectMapper;

    public OutboxEventWriter(JdbcTemplate jdbcTemplate,
            ObjectMapper objectMapper) {
        this.jdbcTemplate = jdbcTemplate;
        this.objectMapper = objectMapper;
    }

    public void save(TransferCompletedEvent event) {
        jdbcTemplate.update("""
                INSERT INTO outbox
                (id, aggregate_type, aggregate_id, event_type, payload)
                VALUES (?, ?, ?, ?, CAST(? AS jsonb))
                """,
                event.eventId(),
                "Account",
                event.fromId(),
                "transfer.completed",
                objectMapper.writeValueAsString(event));
    }
}
