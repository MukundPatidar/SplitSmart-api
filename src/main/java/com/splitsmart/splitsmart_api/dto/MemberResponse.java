package com.splitsmart.splitsmart_api.dto;

import com.splitsmart.splitsmart_api.entity.GroupMember;
import com.splitsmart.splitsmart_api.entity.User;

public record MemberResponse(String name, String mobileNo) {
	public static MemberResponse fromUser(User user) {
		if (user == null) return null;

		return new MemberResponse(
				user.getName(),
				user.getMobileNo()
		);
	}
}
