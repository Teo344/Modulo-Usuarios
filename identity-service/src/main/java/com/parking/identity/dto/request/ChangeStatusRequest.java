package com.parking.identity.dto.request;

import jakarta.validation.constraints.NotNull;

public record ChangeStatusRequest(
        @NotNull Boolean active
) {
}
