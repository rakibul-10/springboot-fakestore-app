package com.fakestoreapi.service;

import com.fakestoreapi.dto.AuthResponse;
import com.fakestoreapi.security.JwtTokenProvider;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
@Slf4j
public class AuthService {

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // In-memory user store (in production, use database)
    private static final Map<String, String> users = new HashMap<>();
    private static final Map<String, String> userRoles = new HashMap<>();

    static {
        // Pre-populated demo users
        users.put("admin", "$2a$10$j0v7R3h7e2y0m5b3v1l0k2d5m9s7l1q3z8k0j2h4g6f9e1r3t2y5"); // password: admin123
        userRoles.put("admin", "ADMIN");

        users.put("user", "$2a$10$n0q9v2f5r3k8m1p6b9x2l7d3e8j4g0h5s1w4y6z9a1e3r5t7q9p"); // password: user123
        userRoles.put("user", "USER");
    }

    public AuthResponse login(String username, String password) {
        if (!users.containsKey(username)) {
            throw new RuntimeException("User not found");
        }

        String storedPassword = users.get(username);
        if (!passwordEncoder.matches(password, storedPassword)) {
            throw new RuntimeException("Invalid password");
        }

        String role = userRoles.getOrDefault(username, "USER");
        String token = jwtTokenProvider.generateToken(username, role);

        return new AuthResponse(token, username, role);
    }

    public AuthResponse register(String username, String password, String role) {
        if (users.containsKey(username)) {
            throw new RuntimeException("Username already exists");
        }

        String encodedPassword = passwordEncoder.encode(password);
        users.put(username, encodedPassword);
        userRoles.put(username, role != null ? role : "USER");

        String token = jwtTokenProvider.generateToken(username, userRoles.get(username));
        return new AuthResponse(token, username, userRoles.get(username));
    }
}
