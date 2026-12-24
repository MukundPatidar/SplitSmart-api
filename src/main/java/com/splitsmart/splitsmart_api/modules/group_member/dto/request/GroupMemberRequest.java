package com.splitsmart.splitsmart_api.modules.group_member.dto.request;

import com.splitsmart.splitsmart_api.utils.enums.GroupRole;
import jakarta.validation.constraints.NotNull;

public record GroupMemberRequest(
		@NotNull
		Long groupId,
		@NotNull
		Long userId,
		@NotNull
		GroupRole role
) {
}
