package com.splitsmart.splitsmart_api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.splitsmart.splitsmart_api.dto.UserResponse;
import com.splitsmart.splitsmart_api.security.CurrentUser;
import com.splitsmart.splitsmart_api.service.UserService;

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
        return ResponseEntity.ok(userService.getUserById(userId));
    }
}
