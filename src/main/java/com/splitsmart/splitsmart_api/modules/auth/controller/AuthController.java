package com.splitsmart.splitsmart_api.modules.auth.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.splitsmart.splitsmart_api.modules.auth.dto.response.AuthResponse;
import com.splitsmart.splitsmart_api.modules.auth.dto.request.LoginRequest;
import com.splitsmart.splitsmart_api.modules.auth.dto.request.SignupRequest;
import com.splitsmart.splitsmart_api.modules.auth.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signup(@Valid @RequestBody SignupRequest request) {
        final AuthResponse userResponse = authService.signup(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(userResponse);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        
        final AuthResponse authResponse = authService.login(request);

        return ResponseEntity.status(HttpStatus.OK).body(authResponse);
    }
}
