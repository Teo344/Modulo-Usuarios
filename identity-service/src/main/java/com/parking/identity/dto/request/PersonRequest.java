package com.parking.identity.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PersonRequest(
        @NotBlank @Size(max = 30) String dni,
        @NotBlank @Size(max = 30) String firstName,
        @Size(max = 30) String middleName,
        @NotBlank @Size(max = 30) String lastName,
        @NotBlank @Email @Size(max = 50) String email,
        @Size(max = 15) String phone,
        String address,
        @Size(max = 30) String nationality
) {
}
