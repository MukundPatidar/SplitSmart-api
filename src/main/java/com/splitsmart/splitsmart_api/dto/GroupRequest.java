package com.splitsmart.splitsmart_api.dto;

import com.splitsmart.splitsmart_api.utils.enums.GroupType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record GroupRequest(
        @NotBlank
        @Size(min = 3, max = 100, message = "name must be >= 3 and <= 100")
        String name,
        String description,
        @NotNull GroupType groupType
) {}
