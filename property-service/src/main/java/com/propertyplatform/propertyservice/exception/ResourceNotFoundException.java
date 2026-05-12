package com.propertyplatform.propertyservice.exception;

/**
 * Thrown when a requested resource is not found
 */
public class ResourceNotFoundException extends RuntimeException {
    
    public ResourceNotFoundException(String message) {
        super(message);
    }
    
    public ResourceNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
    
    public static ResourceNotFoundException propertyNotFound(Long id) {
        return new ResourceNotFoundException("Property with ID " + id + " not found");
    }
    
    public static ResourceNotFoundException favoriteNotFound(Long id) {
        return new ResourceNotFoundException("Favorite with ID " + id + " not found");
    }
}
