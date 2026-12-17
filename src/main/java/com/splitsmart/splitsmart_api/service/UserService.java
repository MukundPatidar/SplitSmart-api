package com.splitsmart.splitsmart_api.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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

    @Transactional
    public UserResponse createUser(SignupRequest request) {
        final User user = userRepository.findByMobileNo(request.mobileNo())
                .map(existing -> {
                    if (existing.isRegistered()) {
                        throw new DuplicateResourceException(
                                "User with this mobile number already exists: " + request.mobileNo());
                    }
                    return existing;
                })
                .orElseGet(() -> {
                    final User newUser = new User();
                    newUser.setMobileNo(request.mobileNo());
                    return newUser;
                });

        user.setName(request.name());
        user.setPasswordHash(passwordEncoder.encode(request.password()));
        user.setRegistered(true);

        return UserResponse.fromUser(userRepository.save(user));
    }

    public UserResponse getUserById(Long id) {
        final User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("There no user of this ID: " + id));

        return UserResponse.fromUser(user);
    }
}
