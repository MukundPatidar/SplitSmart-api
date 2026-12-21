package com.splitsmart.splitsmart_api.dto;

import com.splitsmart.splitsmart_api.entity.Expense;
import com.splitsmart.splitsmart_api.entity.Group;
import com.splitsmart.splitsmart_api.entity.GroupMember;
import com.splitsmart.splitsmart_api.entity.User;

import java.time.LocalDateTime;
import java.util.List;

public record GroupResponse(
        Long id,
        String name,
        String description,
        List<GroupMemberResponse> members,
        List<ExpenseResponse> expenses,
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
                GroupMemberResponse.fromGroupMembers(group.getMembers()),
                ExpenseResponse.fromExpenses(group.getExpenses()),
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
