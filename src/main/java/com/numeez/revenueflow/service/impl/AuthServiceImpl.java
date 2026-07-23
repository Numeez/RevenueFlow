package com.numeez.revenueflow.service.impl;

import com.numeez.revenueflow.dto.request.LoginRequest;
import com.numeez.revenueflow.dto.request.RegisterRequest;
import com.numeez.revenueflow.dto.response.AuthResponse;
import com.numeez.revenueflow.dto.response.LoginResponse;
import com.numeez.revenueflow.exception.UserAlreadyExistsException;
import com.numeez.revenueflow.mapper.UserMapper;
import com.numeez.revenueflow.repository.UserRepository;
import com.numeez.revenueflow.service.AuthService;
import com.numeez.revenueflow.service.JWTService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private  final UserMapper userMapper;
    private  final AuthenticationManager authenticationManager;
    private  final PasswordEncoder passwordEncoder;
    private final JWTService jwtService;
    @Override
    public AuthResponse register(RegisterRequest request) {
        var result = userRepository
                .findByUsername(request.getUsername());
        if (result.isPresent()){
            throw  new UserAlreadyExistsException(request.getUsername());
        }

         var user = userMapper.toUser(request);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        userRepository.save(user);
        return AuthResponse.builder()
                .message("User registered successfully")
                .build();

    }

    @Override
    public LoginResponse login(LoginRequest request) {
        var authenticationToken = new UsernamePasswordAuthenticationToken(
                request.getUsername(),
                request.getPassword()
        );
        Authentication authentication = authenticationManager.authenticate(authenticationToken);
        var token = jwtService.generateToken((UserDetails) authentication.getPrincipal());
        return LoginResponse.builder()
                .token(token)
                .build();

    }
}
