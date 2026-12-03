package org.pokubuy.gateway.infrastructure.services.dto.chat;

import java.time.Instant;
import java.util.UUID;

public record ChatMessage(long id, UUID senderId, String body, Instant createdAt) {}
