package com.example.tms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.tms.dto.RegisterRequest;
import com.example.tms.dto.AuthResponse;
import com.example.tms.dto.LoginRequest;
import com.example.tms.service.UserAuthenticateService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserAuthenticateService authservice;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest dto) {
        authservice.register(dto);
        return ResponseEntity.ok("User registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest dto) {
        return ResponseEntity.ok(authservice.login(dto));
    }
}
