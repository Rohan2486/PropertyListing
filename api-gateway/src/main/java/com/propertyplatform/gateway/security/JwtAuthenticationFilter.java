package com.propertyplatform.gateway.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;

/**
 * ╔════════════════════════════════════════════════════════╗
 * ║     JWT AUTHENTICATION FILTER (API Gateway)            ║
 * ╠════════════════════════════════════════════════════════╣
 * ║  Validates JWT tokens for protected routes.            ║
 * ║                                                        ║
 * ║  Flow:                                                 ║
 * ║  1. Extract token from Authorization header           ║
 * ║  2. Parse and validate signature                      ║
 * ║  3. Check expiration                                  ║
 * ║  4. If valid: add user info to headers, proceed      ║
 * ║  5. If invalid: return 401 Unauthorized              ║
 * ║                                                        ║
 * ║  Usage in application.yml:                            ║
 * ║  - id: protected-route                                ║
 * ║    filters:                                           ║
 * ║      - JwtAuth                                        ║
 * ║                                                        ║
 * ║  Public endpoints (no filter):                        ║
 * ║  • POST /api/auth/register                           ║
 * ║  • POST /api/auth/login                              ║
 * ║                                                        ║
 * ║  Protected endpoints (require token):                 ║
 * ║  • GET /api/properties                               ║
 * ║  • GET /api/users/profile                            ║
 * ║  • POST /api/favorites                               ║
 * ║  • POST /api/reviews                                 ║
 * ╚════════════════════════════════════════════════════════╝
 */
@Component
public class JwtAuthenticationFilter extends AbstractGatewayFilterFactory<JwtAuthenticationFilter.Config> {

    private static final Logger log = LoggerFactory.getLogger(JwtAuthenticationFilter.class);

    @Value("${app.jwt.secret:property-platform-secret-key-must-be-at-least-256-bits-long}")
    private String jwtSecret;

    public JwtAuthenticationFilter() {
        super(Config.class);
    }

    /**
     * Configuration class for the filter
     */
    public static class Config {
        // Empty config - can be extended later
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            log.debug("Processing request through JWT Authentication Filter");

            // Get Authorization header
            String authHeader = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);

            // If no auth header, check if this is a public route
            if (authHeader == null || authHeader.isEmpty()) {
                log.warn("Missing Authorization header");
                // For now, allow all requests
                // In production: check if route is public before rejecting
                return chain.filter(exchange);
            }

            // Extract token from "Bearer <token>"
            if (!authHeader.startsWith("Bearer ")) {
                log.warn("Invalid Authorization header format");
                exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                return exchange.getResponse().setComplete();
            }

            String token = authHeader.substring(7);

            try {
                // Validate token
                if (!validateToken(token)) {
                    log.warn("Invalid JWT token");
                    exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                    return exchange.getResponse().setComplete();
                }

                // Extract user info and add to headers
                Claims claims = getClaims(token);
                if (claims != null) {
                    String email = claims.get("email", String.class);
                    if (email == null || email.isBlank()) {
                        email = claims.getSubject();
                    }

                    Long userId = claims.get("userId", Long.class);
                    String userIdHeader = userId != null ? userId.toString() : claims.getSubject();

                    // Add user info to request headers for downstream services
                    ServerWebExchange mutatedExchange = exchange.mutate().request(exchange.getRequest().mutate()
                            .header("X-User-Id", userIdHeader)
                            .header("X-User-Email", email)
                            .build()).build();

                    log.debug("JWT validated for user: {}", userId);
                    return chain.filter(mutatedExchange);
                }

            } catch (Exception ex) {
                log.error("JWT validation error: {}", ex.getMessage());
                exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                return exchange.getResponse().setComplete();
            }

            return chain.filter(exchange);
        };
    }

    /**
     * Validate JWT token signature and expiration
     */
    private boolean validateToken(String token) {
        try {
            Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parseSignedClaims(token);
            return true;
        } catch (Exception ex) {
            log.error("Token validation failed: {}", ex.getMessage());
            return false;
        }
    }

    /**
     * Extract claims from token
     */
    private Claims getClaims(String token) {
        try {
            return Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
        } catch (Exception ex) {
            log.error("Error extracting claims: {}", ex.getMessage());
            return null;
        }
    }

    /**
     * Get signing key from secret
     */
    private SecretKey getSigningKey() {
        byte[] keyBytes = jwtSecret.getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
