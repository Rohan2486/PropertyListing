package com.propertyplatform.userservice.exception;

/**
 * ╔════════════════════════════════════════════════════════╗
 * ║     AUTHENTICATION EXCEPTION                           ║
 * ╠════════════════════════════════════════════════════════╣
 * ║  Thrown when authentication fails.                     ║
 * ║                                                        ║
 * ║  HTTP Status: 401 Unauthorized                        ║
 * ║                                                        ║
 * ║  Causes:                                               ║
 * ║  • Invalid email/username                             ║
 * ║  • Incorrect password                                 ║
 * ║  • Invalid or expired JWT token                       ║
 * ║  • Missing authentication credentials                 ║
 * ║                                                        ║
 * ║  Usage:                                               ║
 * ║    if (!passwordEncoder.matches(rawPassword, hash)) { ║
 * ║        throw AuthenticationException.invalidCreds()   ║
 * ║    }                                                   ║
 * ╚════════════════════════════════════════════════════════╝
 */
public class AuthenticationException extends RuntimeException {

    public AuthenticationException(String message) {
        super(message);
    }

    /**
     * Factory method: Invalid credentials
     */
    public static AuthenticationException invalidCredentials() {
        return new AuthenticationException(
                "Invalid email/username or password. Please try again."
        );
    }

    /**
     * Factory method: Invalid JWT token
     */
    public static AuthenticationException invalidToken() {
        return new AuthenticationException(
                "Invalid or expired authentication token. Please log in again."
        );
    }

    /**
     * Factory method: Expired JWT token
     */
    public static AuthenticationException expiredToken() {
        return new AuthenticationException(
                "Your authentication token has expired. Please log in again."
        );
    }

    /**
     * Factory method: Missing authentication
     */
    public static AuthenticationException missingAuth() {
        return new AuthenticationException(
                "Authentication credentials are missing. Please provide a valid token."
        );
    }
}
