package com.splitsmart.splitsmart_api.dto;

import java.time.LocalDateTime;

public record GroupResponse(Long id, String name, UserSummary createdBy, LocalDateTime createdAt) {
}
