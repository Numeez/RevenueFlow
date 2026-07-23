package com.numeez.revenueflow.controller;

import com.numeez.revenueflow.dto.request.LoginRequest;
import com.numeez.revenueflow.dto.request.RegisterRequest;
import com.numeez.revenueflow.dto.response.AuthResponse;
import com.numeez.revenueflow.dto.response.LoginResponse;
import com.numeez.revenueflow.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RequestMapping("/auth")
@RestController
public class AuthController {
    private final AuthService authService;
    @PostMapping("/register")
    public ResponseEntity<AuthResponse>register(@Valid @RequestBody RegisterRequest body){
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.register(body));
    }
    @PostMapping("/login")
    public ResponseEntity<LoginResponse>login(@RequestBody LoginRequest body){
        return ResponseEntity.status(HttpStatus.OK).body(authService.login(body));
    }
}
