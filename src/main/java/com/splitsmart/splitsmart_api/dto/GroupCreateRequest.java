package com.splitsmart.splitsmart_api.dto;

import jakarta.validation.constraints.NotBlank;

public record GroupCreateRequest(
    @NotBlank String name
) {}
