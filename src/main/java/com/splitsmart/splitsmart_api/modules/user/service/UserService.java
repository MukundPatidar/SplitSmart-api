package com.splitsmart.splitsmart_api.modules.user.service;

import com.splitsmart.splitsmart_api.exception.UserNotFoundException;
import com.splitsmart.splitsmart_api.security.CurrentUser;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.splitsmart.splitsmart_api.modules.auth.dto.request.SignupRequest;
import com.splitsmart.splitsmart_api.modules.user.dto.response.UserResponse;
import com.splitsmart.splitsmart_api.modules.user.entity.User;
import com.splitsmart.splitsmart_api.exception.DuplicateResourceException;
import com.splitsmart.splitsmart_api.exception.ResourceNotFoundException;
import com.splitsmart.splitsmart_api.modules.user.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
	private  final CurrentUser currentUser;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, CurrentUser currentUser) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
		this.currentUser = currentUser;
    }

    @Transactional
    public User createUser(SignupRequest request) {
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

        return userRepository.save(user);
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("There no user of this ID: " + id)
        );
    }

	public User getLoggedinUser() {
		return userRepository.findById(currentUser.getUserId()).orElseThrow(
				() -> new UserNotFoundException("Logged-in user not found")
		);
	}
}
