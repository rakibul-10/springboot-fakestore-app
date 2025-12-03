package com.fakestoreapi.security;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.security.SignatureException;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

/**
 * JWT Token Provider - Handles generation, validation, and parsing of JWT tokens
 * Uses HS512 algorithm with a secret key for stateless authentication
 */
@Slf4j
@Component
public class JwtTokenProvider {

    @Value("${jwt.secret}")
    private String jwtSecret;

    @Value("${jwt.expiration}")
    private long jwtExpirationMs;

    /**
     * Generate JWT token for authenticated user
     *
     * @param username the username of the authenticated user
     * @param role the role of the user (ADMIN, USER, etc.)
     * @return JWT token string
     */
    public String generateToken(String username, String role) {
        try {
            SecretKey key = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
            Date now = new Date();
            Date expiryDate = new Date(now.getTime() + jwtExpirationMs);

            return Jwts.builder()
                    .subject(username)
                    .claim("role", role)
                    .issuedAt(now)
                    .expiration(expiryDate)
                    .signWith(key)
                    .compact();
        } catch (JwtException e) {
            log.error("Failed to generate JWT token: {}", e.getMessage());
            throw new RuntimeException("Failed to generate JWT token", e);
        }
    }

    /**
     * Extract username from JWT token
     *
     * @param token JWT token
     * @return username from token claims
     */
    public String getUsernameFromToken(String token) {
        try {
            SecretKey key = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
            return Jwts.parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload()
                    .getSubject();
        } catch (ExpiredJwtException e) {
            log.warn("JWT token has expired");
            throw new JwtException("JWT token has expired");
        } catch (UnsupportedJwtException e) {
            log.warn("JWT token format unsupported");
            throw new JwtException("JWT token format unsupported");
        } catch (MalformedJwtException e) {
            log.warn("Invalid JWT token");
            throw new JwtException("Invalid JWT token");
        } catch (SignatureException e) {
            log.warn("Invalid JWT signature");
            throw new JwtException("Invalid JWT signature");
        } catch (IllegalArgumentException e) {
            log.warn("JWT claims string is empty");
            throw new JwtException("JWT claims string is empty");
        }
    }

    /**
     * Extract role from JWT token
     *
     * @param token JWT token
     * @return role from token claims
     */
    public String getRoleFromToken(String token) {
        try {
            SecretKey key = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
            return (String) Jwts.parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload()
                    .get("role");
        } catch (JwtException e) {
            log.error("Failed to extract role from token: {}", e.getMessage());
            return null;
        }
    }

    /**
     * Validate JWT token
     *
     * @param token JWT token to validate
     * @return true if token is valid, false otherwise
     */
    public boolean validateToken(String token) {
        try {
            SecretKey key = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
            Jwts.parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(token);
            return true;
        } catch (ExpiredJwtException e) {
            log.warn("JWT token has expired");
        } catch (UnsupportedJwtException e) {
            log.warn("JWT token format unsupported");
        } catch (MalformedJwtException e) {
            log.warn("Invalid JWT token");
        } catch (SignatureException e) {
            log.warn("Invalid JWT signature");
        } catch (IllegalArgumentException e) {
            log.warn("JWT claims string is empty");
        }
        return false;
    }
}
