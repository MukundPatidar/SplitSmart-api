package com.splitsmart.splitsmart_api.service;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.splitsmart.splitsmart_api.dto.LoginRequest;
import com.splitsmart.splitsmart_api.dto.UserCreateRequest;
import com.splitsmart.splitsmart_api.dto.UserResponse;
import com.splitsmart.splitsmart_api.entity.User;
import com.splitsmart.splitsmart_api.repository.UserRepository;

@Service
public class AuthService {

    private final UserService userService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserService userService, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse signup(UserCreateRequest request) {
        return userService.createUser(request);
    }

    public User authenticate(LoginRequest request) {

        final User user = userRepository.findByMobileNo(request.mobileNo())
                .orElseThrow(() -> new BadCredentialsException("Invalid mobile number or password"));

        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new BadCredentialsException("Invalid mobile number or password");
        }

        return user;
    }
}
