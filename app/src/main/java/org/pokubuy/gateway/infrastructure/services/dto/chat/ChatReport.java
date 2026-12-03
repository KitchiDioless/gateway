package org.pokubuy.gateway.infrastructure.services.dto.chat;

import java.util.UUID;

public record ChatReport(
    UUID id,
    UUID reporterId,
    UUID subjectId,
    UUID orderId,
    Long messageId,
    UUID ticketId,
    String reason
) {}
