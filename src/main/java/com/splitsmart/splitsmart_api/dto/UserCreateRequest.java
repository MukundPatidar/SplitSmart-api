package com.splitsmart.splitsmart_api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UserCreateRequest(
    @NotBlank String name,
    @NotBlank @Pattern(regexp = "^[0-9]{10}$", message = "mobileNo must be 10 digits") String mobileNo,
    @NotBlank @Size(min = 6, message = "password must be at least 6 characters") String password
) {}

