package com.splitsmart.splitsmart_api.modules.user.controller;

import com.splitsmart.splitsmart_api.modules.user.dto.response.UserResponse;
import com.splitsmart.splitsmart_api.modules.user.service.UserService;
import com.splitsmart.splitsmart_api.security.CurrentUser;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

	private final UserService userService;
	private final CurrentUser currentUser;

	public UserController(UserService userService, CurrentUser currentUser) {
		this.userService = userService;
		this.currentUser = currentUser;
	}

	@GetMapping("/me")
	public ResponseEntity<UserResponse> getUserById() {
		final Long userId = currentUser.getUserId();
		return ResponseEntity.ok(
				UserResponse.fromUser(userService.getUserRefById(userId))
		);
	}
}
