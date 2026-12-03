package org.pokubuy.gateway.infrastructure.services.dto.chat;

import java.time.Instant;
import java.util.UUID;

public record ChatTicket(UUID id, UUID ownerId, String subject, ChatTicketStatus status, Instant updatedAt) {}
