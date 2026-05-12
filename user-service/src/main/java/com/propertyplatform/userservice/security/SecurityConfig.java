package com.propertyplatform.userservice.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * ╔══════════════════════════════════════════════════╗
 * ║         SECURITY CONFIGURATION                   ║
 * ╠══════════════════════════════════════════════════╣
 * ║  Configures Spring Security for this service:    ║
 * ║                                                  ║
 * ║  • Disables CSRF (we use JWT, not cookies)       ║
 * ║  • Stateless sessions (no server-side sessions)  ║
 * ║  • Permits all endpoints (Gateway handles auth)  ║
 * ║  • Provides BCrypt password encoder              ║
 * ╚══════════════════════════════════════════════════╝
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * Security Filter Chain — defines what's allowed and what's not.
     *
     * In a microservices architecture, the API Gateway handles
     * authentication. Individual services trust the gateway.
     * So we permit all requests here.
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // Disable CSRF — not needed for REST APIs with JWT
            // CSRF protection is for cookie-based auth (forms)
            .csrf(csrf -> csrf.disable())

            // Stateless sessions — no HttpSession on the server
            // Each request carries its own JWT token
            .sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )

            // Permit all requests to this service
            // The API Gateway validates JWT before forwarding
            .authorizeHttpRequests(auth ->
                auth.anyRequest().permitAll()
            );

        return http.build();
    }

    /**
     * BCrypt Password Encoder — used to hash passwords.
     *
     * BCrypt is a one-way hash function:
     *   "password123" → "$2a$10$K7rY8xN2kF9m..." (irreversible)
     *
     * Why BCrypt?
     * - Adds random salt (same input → different hash each time)
     * - Intentionally slow (prevents brute force attacks)
     * - Industry standard for password storage
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
