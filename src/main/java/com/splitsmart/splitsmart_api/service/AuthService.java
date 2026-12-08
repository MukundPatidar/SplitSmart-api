package com.splitsmart.splitsmart_api.service;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.splitsmart.splitsmart_api.dto.AuthResponse;
import com.splitsmart.splitsmart_api.dto.LoginRequest;
import com.splitsmart.splitsmart_api.dto.SignupRequest;
import com.splitsmart.splitsmart_api.dto.UserResponse;
import com.splitsmart.splitsmart_api.entity.User;
import com.splitsmart.splitsmart_api.repository.UserRepository;
import com.splitsmart.splitsmart_api.security.JwtService;

@Service
public class AuthService {

    private final UserService userService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserService userService, UserRepository userRepository, PasswordEncoder passwordEncoder,
            JwtService jwtService) {
        this.userService = userService;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public AuthResponse signup(SignupRequest request) {
        final UserResponse userResponse = userService.createUser(request);

        final String token = jwtService.generateToken(userResponse.id());

        return new AuthResponse(
                token,
                "Bearer",
                userResponse);
    }

    public UserResponse authenticate(LoginRequest request) {

        final User user = userRepository.findByMobileNo(request.mobileNo())
                .orElseThrow(() -> new BadCredentialsException("Invalid mobile number or password"));

        if (!user.isRegistered() || user.getPasswordHash() == null
                || !passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new BadCredentialsException("Invalid mobile number or password");
        }

        return UserResponse.fromUser(user);
    }

    public AuthResponse login(LoginRequest request) {
        final UserResponse userResponse = authenticate(request);

        final String token = jwtService.generateToken(userResponse.id());

        return new AuthResponse(
                token,
                "Bearer",
                userResponse);
    }
}
