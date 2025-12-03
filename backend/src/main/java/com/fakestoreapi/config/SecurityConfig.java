package com.fakestoreapi.config;

import com.fakestoreapi.security.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * Spring Security Configuration
 * 
 * Development Mode: All APIs are open (no authentication required)
 * JWT Token validation is applied if provided but not enforced
 * 
 * For Production Mode: Modify authorizeHttpRequests() to enforce authentication on specific endpoints
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * Password encoder bean for hashing user passwords
     * Uses BCrypt with default strength of 10
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * JWT Authentication Filter bean
     * Validates JWT tokens from Authorization header and sets Spring Security context
     */
    @Bean
    public JwtAuthenticationFilter jwtAuthenticationFilter() {
        return new JwtAuthenticationFilter();
    }

    /**
     * Security filter chain configuration
     * 
     * DEVELOPMENT MODE SETTINGS:
     * - CSRF disabled (safe for stateless REST API)
     * - Session management set to STATELESS (JWT-based)
     * - All requests are permitted (no authentication required)
     * - JWT filter is added but doesn't enforce authentication
     * 
     * This allows:
     * ✅ Unauthenticated access to all endpoints
     * ✅ Optional JWT token validation (if provided)
     * ✅ Easy frontend development and testing
     * 
     * PRODUCTION MODE: Change permitAll() to requireAuthentication for specific endpoints
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // Disable CSRF protection (safe for stateless REST API with proper CORS)
                .csrf(csrf -> csrf.disable())
                
                // Set session creation policy to STATELESS (JWT-based authentication)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                
                // Authorization configuration
                .authorizeHttpRequests(authz -> authz
                        // DEVELOPMENT MODE: All endpoints are accessible without authentication
                        .anyRequest().permitAll()
                        
                        // PRODUCTION MODE: Uncomment below and modify as needed
                        // Public endpoints (no auth required)
                        // .requestMatchers("/api/auth/**").permitAll()
                        // .requestMatchers(HttpMethod.GET, "/api/products").permitAll()
                        // .requestMatchers(HttpMethod.GET, "/api/products/**").permitAll()
                        // .requestMatchers(HttpMethod.GET, "/api/products/category/**").permitAll()
                        // 
                        // Protected endpoints (auth required)
                        // .requestMatchers(HttpMethod.POST, "/api/products").authenticated()
                        // .requestMatchers(HttpMethod.PUT, "/api/products/**").authenticated()
                        // .requestMatchers(HttpMethod.DELETE, "/api/products/**").authenticated()
                        // 
                        // Admin-only endpoints
                        // .requestMatchers("/api/admin/**").hasRole("ADMIN")
                        // 
                        // All other requests require authentication
                        // .anyRequest().authenticated()
                )
                
                // Add JWT filter before UsernamePasswordAuthenticationFilter
                // This will extract and validate JWT tokens (but not enforce them in development mode)
                .addFilterBefore(jwtAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
