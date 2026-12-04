package com.bankcore.account.messaging;

import java.math.BigDecimal;
import java.util.UUID;

public record TransferCompletedEvent(
        UUID eventId,
        UUID fromId,
        UUID toId,
        BigDecimal amount) {
}