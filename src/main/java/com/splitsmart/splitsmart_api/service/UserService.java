package com.splitsmart.splitsmart_api.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.splitsmart.splitsmart_api.dto.SignupRequest;
import com.splitsmart.splitsmart_api.dto.UserResponse;
import com.splitsmart.splitsmart_api.entity.User;
import com.splitsmart.splitsmart_api.exception.DuplicateResourceException;
import com.splitsmart.splitsmart_api.exception.ResourceNotFoundException;
import com.splitsmart.splitsmart_api.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse createUser(SignupRequest request) {
        if (userRepository.findByMobileNo(request.mobileNo()).isPresent()) {
            throw new DuplicateResourceException("User with this mobile number already exists: " + request.mobileNo());
        }

        final User user = new User();
        user.setName(request.name());
        user.setMobileNo(request.mobileNo());
        user.setPasswordHash(passwordEncoder.encode(request.password()));

        return UserResponse.fromUser(userRepository.save(user));
    }

    public UserResponse getUserById(Long id) {
        final User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("There no user of this ID: " + id));

        return UserResponse.fromUser(user);
    }
}
