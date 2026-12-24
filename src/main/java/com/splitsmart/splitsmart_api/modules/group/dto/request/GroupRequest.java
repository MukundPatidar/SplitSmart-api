package com.splitsmart.splitsmart_api.modules.group.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record GroupRequest(
        @NotBlank
        @Size(min = 3, max = 100, message = "name must be >= 3 and <= 100")
        String name,
        String description,
        boolean isArchived
) {}
