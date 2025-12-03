package com.fakestoreapi.controller;

import com.fakestoreapi.dto.AuthRequest;
import com.fakestoreapi.dto.AuthResponse;
import com.fakestoreapi.dto.RegisterRequest;
import com.fakestoreapi.dto.ApiResponse;
import com.fakestoreapi.service.AuthService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5500", "http://127.0.0.1:5500", "*"})
@Slf4j
public class AuthController {

    @Autowired
    private AuthService authService;

    private String getCurrentTimestamp() {
        return LocalDateTime.now().format(DateTimeFormatter.ISO_DATE_TIME);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest authRequest) {
        log.info("Login attempt for user: {}", authRequest.getUsername());

        AuthResponse authResponse = authService.login(authRequest.getUsername(), authRequest.getPassword());

        ApiResponse<?> apiResponse = ApiResponse.builder()
                .success(true)
                .message("Login successful")
                .data(authResponse)
                .timestamp(getCurrentTimestamp())
                .build();

        return ResponseEntity.ok(apiResponse);
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest registerRequest) {
        log.info("Registration attempt for user: {}", registerRequest.getUsername());

        AuthResponse authResponse = authService.register(
                registerRequest.getUsername(),
                registerRequest.getPassword(),
                registerRequest.getRole()
        );

        ApiResponse<?> apiResponse = ApiResponse.builder()
                .success(true)
                .message("Registration successful")
                .data(authResponse)
                .timestamp(getCurrentTimestamp())
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResponse);
    }
}
