package com.parking.identity.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record UserRoleResponse(
        UUID userId,
        UUID roleId,
        String roleName,
        Boolean active,
        LocalDateTime assignedAt,
        LocalDateTime updatedAt
) {
}
