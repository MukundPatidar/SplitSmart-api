package com.splitsmart.splitsmart_api.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.splitsmart.splitsmart_api.dto.AuthResponse;
import com.splitsmart.splitsmart_api.dto.LoginRequest;
import com.splitsmart.splitsmart_api.dto.UserCreateRequest;
import com.splitsmart.splitsmart_api.dto.UserResponse;
import com.splitsmart.splitsmart_api.entity.User;
import com.splitsmart.splitsmart_api.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signup(@Valid @RequestBody UserCreateRequest request) {
        final UserResponse userResponse = authService.signup(request);

        final AuthResponse authResponse = 
        new AuthResponse(
            "access_token",
            "Bearer",
            userResponse
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(authResponse);
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponse> login(@Valid @RequestBody LoginRequest request) {
        final User user = authService.authenticate(request);

        final UserResponse userResponse =
         new UserResponse(
            user.getId(),
            user.getName(),
            user.getMobileNo(),
            user.getCreatedAt()
        );

        return ResponseEntity.status(HttpStatus.OK).body(userResponse);
    }
}
