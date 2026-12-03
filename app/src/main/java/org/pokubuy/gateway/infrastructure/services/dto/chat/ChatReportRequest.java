package org.pokubuy.gateway.infrastructure.services.dto.chat;

import jakarta.annotation.Nullable;

public record ChatReportRequest(
    @Nullable Long messageId,
    String reason
) {}
