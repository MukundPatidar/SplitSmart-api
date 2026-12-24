package com.splitsmart.splitsmart_api.modules.user.dto.response;

import com.splitsmart.splitsmart_api.modules.user.entity.User;

public record UserResponse(Long id, String name, String mobileNo) {
    public static UserResponse fromUser(User user) {
        if (user == null) return null;

        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getMobileNo());
    }
}
