package com.propertyplatform.userservice.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

/**
 * ╔══════════════════════════════════════════════════╗
 * ║            JWT UTILITY (Token Manager)           ║
 * ╠══════════════════════════════════════════════════╣
 * ║  JWT = JSON Web Token                            ║
 * ║                                                  ║
 * ║  HOW JWT AUTHENTICATION WORKS:                   ║
 * ║  ─────────────────────────────────────────────── ║
 * ║  1. User sends email + password to /auth/login   ║
 * ║  2. Server validates credentials                 ║
 * ║  3. Server creates a JWT token containing:       ║
 * ║     • User ID (subject)                          ║
 * ║     • User role (AGENT/USER)                     ║
 * ║     • Expiration time (24 hours)                 ║
 * ║     • Digital signature (so it can't be faked)   ║
 * ║  4. Client stores the token (localStorage)       ║
 * ║  5. Client sends token in every request header:  ║
 * ║     Authorization: Bearer eyJhbGciOi...          ║
 * ║  6. Server validates the token on each request   ║
 * ║                                                  ║
 * ║  JWT STRUCTURE (3 parts separated by dots):      ║
 * ║  ┌──────────┐.┌──────────┐.┌──────────┐         ║
 * ║  │ HEADER   │.│ PAYLOAD  │.│SIGNATURE │         ║
 * ║  │ (algo)   │.│ (data)   │.│ (verify) │         ║
 * ║  └──────────┘.└──────────┘.└──────────┘         ║
 * ╚══════════════════════════════════════════════════╝
 */
@Component
public class JwtUtil {

    // Secret key used to sign and verify tokens.
    // In production: store in environment variable, not in code!
    // Keys.hmacShaKeyFor() generates a 256-bit key from the secret string.
    private final SecretKey secretKey = Keys.hmacShaKeyFor(
            "property-platform-secret-key-must-be-at-least-256-bits-long".getBytes()
    );

    // Token expires after 24 hours (in milliseconds)
    private final long EXPIRATION_TIME = 24 * 60 * 60 * 1000; // 86,400,000 ms

    /**
     * GENERATE TOKEN — called after successful login.
     *
     * @param userId User's database ID
     * @param email  User's email (stored in token subject)
     * @param role   "USER" or "AGENT"
     * @return JWT token string like "eyJhbGciOiJIUzI1NiJ9.eyJz..."
     */
    public String generateToken(Long userId, String email, String role) {
        return Jwts.builder()
                .subject(email)                              // Who this token is for
                .claim("userId", userId)                     // Custom data: user ID
                .claim("role", role)                         // Custom data: user role
                .issuedAt(new Date())                        // When token was created
                .expiration(new Date(                        // When token expires
                        System.currentTimeMillis() + EXPIRATION_TIME
                ))
                .signWith(secretKey)                         // Sign with our secret key
                .compact();                                  // Build the token string
    }

    /**
     * VALIDATE TOKEN — checks if token is valid and not expired.
     *
     * @param token JWT token string
     * @return true if valid, false if expired/tampered
     */
    public boolean validateToken(String token) {
        try {
            Jwts.parser()
                    .verifyWith(secretKey)  // Verify signature matches our key
                    .build()
                    .parseSignedClaims(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            // Token is invalid, expired, or tampered with
            System.out.println("❌ Invalid JWT token: " + e.getMessage());
            return false;
        }
    }

    /**
     * EXTRACT EMAIL — get the user's email from the token.
     */
    public String getEmailFromToken(String token) {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    /**
     * EXTRACT ROLE — get the user's role from the token.
     */
    public String getRoleFromToken(String token) {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .get("role", String.class);
    }

    /**
     * EXTRACT USER ID — get the user's ID from the token.
     */
    public Long getUserIdFromToken(String token) {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .get("userId", Long.class);
    }
}
