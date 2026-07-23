package com.numeez.revenueflow.service;

import com.numeez.revenueflow.dto.request.LoginRequest;
import com.numeez.revenueflow.dto.request.RegisterRequest;
import com.numeez.revenueflow.dto.response.AuthResponse;
import com.numeez.revenueflow.dto.response.LoginResponse;


public interface AuthService {

        AuthResponse register(RegisterRequest request);
        LoginResponse login(LoginRequest request);
}
