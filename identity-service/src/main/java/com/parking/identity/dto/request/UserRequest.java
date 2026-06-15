package com.parking.identity.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserRequest(
        @NotBlank @Size(max = 15) String username,
        @NotBlank @Size(min = 8, max = 100) String password
) {
}
