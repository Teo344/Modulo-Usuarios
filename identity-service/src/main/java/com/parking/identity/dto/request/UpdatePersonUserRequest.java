package com.parking.identity.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UpdatePersonUserRequest(
        @NotNull @Valid PersonRequest person,
        @NotBlank @Size(max = 15) String username,
        @Size(min = 8, max = 100) String password
) {
}
