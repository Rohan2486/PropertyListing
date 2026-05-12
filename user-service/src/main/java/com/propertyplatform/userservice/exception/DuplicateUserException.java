package com.propertyplatform.userservice.exception;

/**
 * ╔════════════════════════════════════════════════════════╗
 * ║     DUPLICATE USER EXCEPTION                           ║
 * ╠════════════════════════════════════════════════════════╣
 * ║  Thrown when attempting to register a user with      ║
 * ║  an email that already exists.                        ║
 * ║                                                        ║
 * ║  HTTP Status: 409 Conflict                            ║
 * ║                                                        ║
 * ║  Usage:                                               ║
 * ║    User existing = userRepository.findByEmail(email)  ║
 * ║    if (existing != null) {                            ║
 * ║        throw DuplicateUserException.emailAlready...() ║
 * ║    }                                                   ║
 * ╚════════════════════════════════════════════════════════╝
 */
public class DuplicateUserException extends RuntimeException {

    public DuplicateUserException(String message) {
        super(message);
    }

    /**
     * Factory method: Email already registered
     */
    public static DuplicateUserException emailAlreadyRegistered(String email) {
        return new DuplicateUserException(
                String.format("Email '%s' is already registered. Please use a different email or log in.", email)
        );
    }

    /**
     * Factory method: Username already exists
     */
    public static DuplicateUserException usernameAlreadyExists(String username) {
        return new DuplicateUserException(
                String.format("Username '%s' is already taken. Please choose a different username.", username)
        );
    }
}
