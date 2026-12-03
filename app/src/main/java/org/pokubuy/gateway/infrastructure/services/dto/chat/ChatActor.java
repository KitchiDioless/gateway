package org.pokubuy.gateway.infrastructure.services.dto.chat;

import java.util.UUID;

public record ChatActor(UUID id, boolean support) {

    public static final String HEADER = "X-Actor-Id";
    public static final String SYSTEM_ID = "00000000-0000-0000-0000-000000000000";
}
