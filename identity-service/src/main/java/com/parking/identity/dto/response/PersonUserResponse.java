package com.parking.identity.dto.response;

public record PersonUserResponse(
        PersonResponse person,
        UserResponse user
) {
}
