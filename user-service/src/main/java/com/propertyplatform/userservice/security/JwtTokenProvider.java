package com.propertyplatform.userservice.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * ╔════════════════════════════════════════════════════════╗
 * ║     JWT TOKEN PROVIDER                                 ║
 * ╠════════════════════════════════════════════════════════╣
 * ║  Handles JWT token generation and validation.          ║
 * ║                                                        ║
 * ║  JWT Structure: header.payload.signature              ║
 * ║                                                        ║
 * ║  Example Payload:                                      ║
 * ║  {                                                     ║
 * ║    "sub": "user123",           // subject (user ID)    ║
 * ║    "email": "user@email.com",  // email                ║
 * ║    "roles": ["USER"],          // roles               ║
 * ║    "iat": 1234567890,          // issued at           ║
 * ║    "exp": 1234654290           // expiration          ║
 * ║  }                                                     ║
 * ║                                                        ║
 * ║  Usage:                                                ║
 * ║  1. User logs in → generateToken(user)                ║
 * ║  2. Client stores token                               ║
 * ║  3. Each request includes: Authorization: Bearer xxx  ║
 * ║  4. Gateway validates: validateToken(token)           ║
 * ║  5. If valid, request proceeds; else 401 error       ║
 * ║                                                        ║
 * ║  @Slf4j provides automatic logger instance            ║
 * ╚════════════════════════════════════════════════════════╝
 */
@Component
public class JwtTokenProvider {

    private static final Logger log = LoggerFactory.getLogger(JwtTokenProvider.class);

    @Value("${app.jwt.secret:property-platform-secret-key-must-be-at-least-256-bits-long}")
    private String jwtSecret;

    @Value("${app.jwt.expiration:86400000}")  // 24 hours in milliseconds
    private long jwtExpirationMs;

    /**
     * Generate JWT token for authenticated user
     *
     * @param userId User ID to encode in token
     * @param email User email
     * @param roles User roles (e.g., ["USER", "ADMIN"])
     * @return JWT token string
     */
    public String generateToken(Long userId, String email, String... roles) {
        log.debug("Generating JWT token for user: {}", userId);

        Map<String, Object> claims = new HashMap<>();
        claims.put("email", email);
        claims.put("roles", roles);

        return createToken(claims, userId.toString());
    }

    /**
     * Generate token with additional claims
     */
    public String generateTokenWithClaims(Long userId, Map<String, Object> additionalClaims) {
        log.debug("Generating JWT token with claims for user: {}", userId);

        Map<String, Object> claims = new HashMap<>(additionalClaims);
        return createToken(claims, userId.toString());
    }

    /**
     * Create JWT token
     * Uses HS512 algorithm (HMAC SHA-512)
     */
    private String createToken(Map<String, Object> claims, String subject) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + jwtExpirationMs);

        return Jwts.builder()
                .claims(claims)
                .subject(subject)
                .issuedAt(now)
                .expiration(expiryDate)
                .signWith(getSigningKey())
                .compact();
    }

    /**
     * Validate JWT token
     * Checks signature and expiration
     */
    public boolean validateToken(String token) {
        try {
            log.debug("Validating JWT token");
            Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parseSignedClaims(token);
            return true;
        } catch (io.jsonwebtoken.security.SecurityException ex) {
            log.error("Invalid JWT signature: {}", ex.getMessage());
        } catch (io.jsonwebtoken.MalformedJwtException ex) {
            log.error("Invalid JWT token: {}", ex.getMessage());
        } catch (io.jsonwebtoken.ExpiredJwtException ex) {
            log.error("Expired JWT token: {}", ex.getMessage());
        } catch (io.jsonwebtoken.UnsupportedJwtException ex) {
            log.error("Unsupported JWT token: {}", ex.getMessage());
        } catch (IllegalArgumentException ex) {
            log.error("JWT claims string is empty: {}", ex.getMessage());
        }
        return false;
    }

    /**
     * Extract user ID from token
     */
    public Long getUserIdFromToken(String token) {
        Claims claims = getClaims(token);
        if (claims != null) {
            return Long.parseLong(claims.getSubject());
        }
        return null;
    }

    /**
     * Extract email from token
     */
    public String getEmailFromToken(String token) {
        Claims claims = getClaims(token);
        if (claims != null) {
            return claims.get("email", String.class);
        }
        return null;
    }

    /**
     * Extract all claims from token
     */
    public Claims getClaims(String token) {
        try {
            return Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
        } catch (Exception ex) {
            log.error("Error extracting claims from token: {}", ex.getMessage());
            return null;
        }
    }

    /**
     * Extract expiration date
     */
    public Date getExpirationDateFromToken(String token) {
        Claims claims = getClaims(token);
        if (claims != null) {
            return claims.getExpiration();
        }
        return null;
    }

    /**
     * Check if token is expired
     */
    public boolean isTokenExpired(String token) {
        Date expiration = getExpirationDateFromToken(token);
        if (expiration == null) {
            return true;
        }
        return expiration.before(new Date());
    }

    /**
     * Get signing key from secret
     * Converts base64-encoded secret to Key object
     */
    private SecretKey getSigningKey() {
        byte[] keyBytes = jwtSecret.getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    /**
     * Get token expiration time
     */
    public long getTokenExpiration() {
        return jwtExpirationMs;
    }
}
