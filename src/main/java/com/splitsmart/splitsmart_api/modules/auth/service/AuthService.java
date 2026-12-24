package com.splitsmart.splitsmart_api.modules.auth.service;

import com.splitsmart.splitsmart_api.modules.auth.dto.request.LoginRequest;
import com.splitsmart.splitsmart_api.modules.auth.dto.request.SignupRequest;
import com.splitsmart.splitsmart_api.modules.auth.dto.response.AuthResponse;
import com.splitsmart.splitsmart_api.modules.user.dto.response.UserResponse;
import com.splitsmart.splitsmart_api.modules.user.entity.User;
import com.splitsmart.splitsmart_api.modules.user.repository.UserRepository;
import com.splitsmart.splitsmart_api.modules.user.service.UserService;
import com.splitsmart.splitsmart_api.security.JwtService;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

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
		final UserResponse userResponse = UserResponse.fromUser(userService.createUser(request));

		final String token = jwtService.generateToken(userResponse.id());

		return new AuthResponse(
				token,
				"Bearer",
				userResponse);
	}

	public AuthResponse login(LoginRequest request) {
		final UserResponse userResponse = authenticate(request);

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
}
