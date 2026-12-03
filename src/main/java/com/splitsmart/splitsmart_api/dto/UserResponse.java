package com.splitsmart.splitsmart_api.dto;

import java.time.LocalDateTime;

public record UserResponse(Long id, String name, String mobileNo, LocalDateTime createdAt) {
}
