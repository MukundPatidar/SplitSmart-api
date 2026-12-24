package com.splitsmart.splitsmart_api.modules.group_member.dto.response;

import com.splitsmart.splitsmart_api.modules.group_member.entity.GroupMember;
import com.splitsmart.splitsmart_api.utils.enums.GroupRole;

import java.util.List;

public record GroupMemberResponse(
		Long id,
		MemberResponse user,
		GroupRole role,
		MemberResponse addedBy,
		boolean isActive
) {
	public static GroupMemberResponse fromGroupMember(GroupMember member) {
		if (member == null) return null;

		return new GroupMemberResponse(
				member.getId(),
				MemberResponse.fromUser(member.getUser()),
				member.getRole(),
				MemberResponse.fromUser(member.getAddedBy()),
				member.isActive()
		);
	}

	public static List<GroupMemberResponse> fromGroupMembers(List<GroupMember> members) {
		if (members == null) return null;

		return members.stream().map(GroupMemberResponse::fromGroupMember).toList();
	}
}
