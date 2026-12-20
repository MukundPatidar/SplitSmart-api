package com.splitsmart.splitsmart_api.dto;

import com.splitsmart.splitsmart_api.entity.Group;
import com.splitsmart.splitsmart_api.entity.User;

import java.time.LocalDateTime;

public record GroupResponse(
        Long id,
        String name,
        String description,
        User createdBy,
        boolean isArchived,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static GroupResponse fromGroup(Group group) {
        return new GroupResponse(
                group.getId(),
                group.getName(),
                group.getDescription(),
                group.getCreatedBy(),
                group.isArchived(),
                group.getCreatedAt(),
                group.getUpdatedAt()
        );
    }
}
