package com.parking.identity.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record CreatePersonUserRequest(
        @NotNull @Valid PersonRequest person,
        @NotNull @Valid UserRequest user
) {
}
