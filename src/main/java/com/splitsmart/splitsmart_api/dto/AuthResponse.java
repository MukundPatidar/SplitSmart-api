package com.splitsmart.splitsmart_api.dto;

public record AuthResponse(
    String accessToken,
    String tokenType,
    UserResponse user
) {
}
