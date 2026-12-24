package com.splitsmart.splitsmart_api.modules.group_member.dto.response;

import com.splitsmart.splitsmart_api.modules.user.entity.User;

public record MemberResponse(String name, String mobileNo) {
	public static MemberResponse fromUser(User user) {
		if (user == null) return null;

		return new MemberResponse(
				user.getName(),
				user.getMobileNo()
		);
	}
}
