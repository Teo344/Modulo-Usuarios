package com.parking.identity.dto.response;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record UserResponse(
        UUID idPerson,
        String username,
        Boolean active,
        LocalDateTime lastLogin,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        List<RoleResponse> roles
) {
}
