package com.smartgift.service.impl;

import com.smartgift.dto.AuthResponse;
import com.smartgift.dto.LoginRequest;
import com.smartgift.dto.RegisterRequest;
import com.smartgift.dto.UserResponse;
import com.smartgift.service.UserService;
import org.springframework.stereotype.Service;
import com.smartgift.entity.Role;
import com.smartgift.entity.User;
import com.smartgift.exception.InvalidCredentialsException;
import com.smartgift.exception.UserAlreadyExistsException;
import com.smartgift.repository.UserRepository;
import com.smartgift.security.JwtService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
private JwtService jwtService;

    @Override
public UserResponse registerUser(RegisterRequest request) {

    // Check duplicate email
    if (userRepository.existsByEmail(request.getEmail())) {
        throw new UserAlreadyExistsException("Email is already registered.");
    }

    // Check duplicate phone number
    if (userRepository.existsByPhoneNumber(request.getPhoneNumber())) {
        throw new UserAlreadyExistsException("Phone number is already registered.");
    }

    User user = User.builder()
            .fullName(request.getFullName())
            .email(request.getEmail())
            .password(passwordEncoder.encode(request.getPassword()))
            .phoneNumber(request.getPhoneNumber())
            .role(Role.USER)
            .enabled(true)
            .createdAt(LocalDateTime.now())
            .updatedAt(LocalDateTime.now())
            .build();

    User savedUser = userRepository.save(user);

    return UserResponse.builder()
            .id(savedUser.getId())
            .fullName(savedUser.getFullName())
            .email(savedUser.getEmail())
            .phoneNumber(savedUser.getPhoneNumber())
            .role(savedUser.getRole())
            .build();
}

    @Override
    public AuthResponse loginUser(LoginRequest request) {

    User user = userRepository.findByEmail(request.getEmail())
            .orElseThrow(() ->
                    new InvalidCredentialsException("Invalid email or password"));

    if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
        throw new InvalidCredentialsException("Invalid email or password");
    }

    String token = jwtService.generateToken(user);

    return AuthResponse.builder()
            .id(user.getId())
            .fullName(user.getFullName())
            .email(user.getEmail())
            .phoneNumber(user.getPhoneNumber())
            .role(user.getRole().name())
            .token(token)
            .build();
}
}