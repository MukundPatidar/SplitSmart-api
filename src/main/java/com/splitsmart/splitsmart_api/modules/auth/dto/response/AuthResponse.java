package com.splitsmart.splitsmart_api.modules.auth.dto.response;

import com.splitsmart.splitsmart_api.modules.user.dto.response.UserResponse;

public record AuthResponse(
    String accessToken,
    String tokenType,
    UserResponse user
) {
}
