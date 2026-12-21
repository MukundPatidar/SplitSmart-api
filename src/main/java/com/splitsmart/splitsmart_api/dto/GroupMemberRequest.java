package com.splitsmart.splitsmart_api.dto;

import com.splitsmart.splitsmart_api.utils.enums.GroupRole;
import jakarta.validation.constraints.NotBlank;

public record GroupMemberRequest(
		@NotBlank
		Long groupId,
		@NotBlank
		Long userId,
		@NotBlank
		GroupRole role,
		@NotBlank
		Long addedBy,
        @NotBlank
		boolean isActive
) {
}
