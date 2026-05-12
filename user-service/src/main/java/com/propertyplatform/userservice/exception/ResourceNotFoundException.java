package com.propertyplatform.userservice.exception;

/**
 * ╔════════════════════════════════════════════════════════╗
 * ║     RESOURCE NOT FOUND EXCEPTION                       ║
 * ╠════════════════════════════════════════════════════════╣
 * ║  Thrown when a user or favorite is not found          ║
 * ║  in the database.                                      ║
 * ║                                                        ║
 * ║  This is a checked exception but used as unchecked    ║
 * ║  (extends RuntimeException) for convenience in        ║
 * ║  a REST API context.                                  ║
 * ║                                                        ║
 * ║  Usage:                                               ║
 * ║    User user = userRepository.findById(id)            ║
 * ║        .orElseThrow(() ->                             ║
 * ║            ResourceNotFoundException.userNotFound(id) ║
 * ║        );                                              ║
 * ╚════════════════════════════════════════════════════════╝
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public ResourceNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Factory method: User not found
     */
    public static ResourceNotFoundException userNotFound(Long userId) {
        return new ResourceNotFoundException(
                String.format("User with ID %d not found", userId)
        );
    }

    /**
     * Factory method: User not found by email
     */
    public static ResourceNotFoundException userNotFoundByEmail(String email) {
        return new ResourceNotFoundException(
                String.format("User with email '%s' not found", email)
        );
    }

    /**
     * Factory method: Favorite property not found
     */
    public static ResourceNotFoundException favoriteNotFound(Long favoriteId) {
        return new ResourceNotFoundException(
                String.format("Favorite with ID %d not found", favoriteId)
        );
    }
}
