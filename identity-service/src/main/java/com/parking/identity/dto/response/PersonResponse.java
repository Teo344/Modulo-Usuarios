package com.parking.identity.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record PersonResponse(
        UUID id,
        String dni,
        String firstName,
        String middleName,
        String lastName,
        String email,
        String phone,
        String address,
        String nationality,
        Boolean active,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
