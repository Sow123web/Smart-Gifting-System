package com.smartgift.service;

import com.smartgift.dto.LoginRequest;
import com.smartgift.dto.RegisterRequest;
import com.smartgift.dto.AuthResponse;
import com.smartgift.dto.UserResponse;

public interface UserService {

    UserResponse registerUser(RegisterRequest request);

    AuthResponse loginUser(LoginRequest request);

}