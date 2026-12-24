package com.splitsmart.splitsmart_api.security;

import com.splitsmart.splitsmart_api.modules.user.entity.User;
import com.splitsmart.splitsmart_api.modules.user.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class CurrentUser {
    public Long getUserId() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

	    assert authentication != null;
	    return (Long) authentication.getPrincipal();
    }
}