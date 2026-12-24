package com.splitsmart.splitsmart_api.modules.group.dto.response;

import com.splitsmart.splitsmart_api.modules.user.dto.response.UserResponse;
import com.splitsmart.splitsmart_api.modules.group.entity.Group;

import java.time.LocalDateTime;
import java.util.List;

public record GroupResponse(
        Long id,
        String name,
        String description,
        UserResponse createdBy,
        boolean isArchived,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static GroupResponse fromGroup(Group group) {
        if (group == null) return null;

        return new GroupResponse(
                group.getId(),
                group.getName(),
                group.getDescription(),
                UserResponse.fromUser(group.getCreatedBy()),
                group.isArchived(),
                group.getCreatedAt(),
                group.getUpdatedAt()
        );
    }

    public static List<GroupResponse> fromGroups(List<Group> groups) {
        if (groups == null) return null;

        return groups.stream().map(GroupResponse::fromGroup).toList();
    }
}
