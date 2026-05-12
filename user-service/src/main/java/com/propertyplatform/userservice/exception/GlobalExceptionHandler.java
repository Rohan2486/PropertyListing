package com.propertyplatform.userservice.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * ╔════════════════════════════════════════════════════════╗
 * ║    GLOBAL EXCEPTION HANDLER (User Service)             ║
 * ╠════════════════════════════════════════════════════════╣
 * ║  This class catches ALL exceptions in this service     ║
 * ║  and returns consistent, user-friendly error messages. ║
 * ║                                                        ║
 * ║  @ControllerAdvice = interceptor for ALL controllers   ║
 * ║  @Slf4j = automatic SLF4J logger injection             ║
 * ║                                                        ║
 * ║  Benefits:                                             ║
 * ║  1. Centralized error handling                        ║
 * ║  2. Consistent error format across all APIs           ║
 * ║  3. Proper HTTP status codes                          ║
 * ║  4. Detailed logging for debugging                    ║
 * ║  5. User-friendly error messages                      ║
 * ╚════════════════════════════════════════════════════════╝
 */
@ControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * Handle ResourceNotFoundException (404)
     * Examples: User not found, Favorite not found
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFoundException(
            ResourceNotFoundException ex,
            WebRequest request) {

        log.warn("Resource not found: {}", ex.getMessage());

        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.NOT_FOUND.value())
                .error("NOT_FOUND")
                .message(ex.getMessage())
                .path(request.getDescription(false).replace("uri=", ""))
                .details(Map.of(
                        "errorType", "ResourceNotFoundException",
                        "suggestion", "Please verify the resource ID and try again"
                ))
                .build();

        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }

    /**
     * Handle validation errors (400)
     * Examples: Invalid email format, Missing required fields
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(
            MethodArgumentNotValidException ex,
            WebRequest request) {

        log.warn("Validation error: {}", ex.getBindingResult().getFieldError());

        Map<String, Object> details = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                details.put(error.getField(), error.getDefaultMessage())
        );

        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .error("VALIDATION_ERROR")
                .message("Input validation failed")
                .path(request.getDescription(false).replace("uri=", ""))
                .details(details)
                .build();

        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    /**
     * Handle duplicate user errors (409 Conflict)
     * Examples: Email already registered
     */
    @ExceptionHandler(DuplicateUserException.class)
    public ResponseEntity<ErrorResponse> handleDuplicateUserException(
            DuplicateUserException ex,
            WebRequest request) {

        log.warn("Duplicate user error: {}", ex.getMessage());

        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.CONFLICT.value())
                .error("DUPLICATE_USER")
                .message(ex.getMessage())
                .path(request.getDescription(false).replace("uri=", ""))
                .details(Map.of(
                        "errorType", "DuplicateUserException",
                        "suggestion", "This user already exists. Try logging in instead."
                ))
                .build();

        return new ResponseEntity<>(errorResponse, HttpStatus.CONFLICT);
    }

    /**
     * Handle authentication errors (401)
     * Examples: Invalid credentials
     */
    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ErrorResponse> handleAuthenticationException(
            AuthenticationException ex,
            WebRequest request) {

        log.warn("Authentication error: {}", ex.getMessage());

        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.UNAUTHORIZED.value())
                .error("AUTHENTICATION_FAILED")
                .message(ex.getMessage())
                .path(request.getDescription(false).replace("uri=", ""))
                .details(Map.of(
                        "errorType", "AuthenticationException",
                        "suggestion", "Please provide valid credentials"
                ))
                .build();

        return new ResponseEntity<>(errorResponse, HttpStatus.UNAUTHORIZED);
    }

    /**
     * Handle JSON parsing errors (400)
     * Malformed JSON in request body
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleJsonParsingException(
            HttpMessageNotReadableException ex,
            WebRequest request) {

        log.warn("JSON parsing error: {}", ex.getMessage());

        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .error("BAD_REQUEST")
                .message("Invalid JSON in request body")
                .path(request.getDescription(false).replace("uri=", ""))
                .details(Map.of(
                        "errorType", "HttpMessageNotReadableException",
                        "errorMessage", ex.getMostSpecificCause() != null ? 
                            ex.getMostSpecificCause().getMessage() : ex.getMessage()
                ))
                .build();

        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    /**
     * Handle generic exceptions (500)
     * Unknown or unexpected errors
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGlobalException(
            Exception ex,
            WebRequest request) {

        log.error("Unexpected error occurred", ex);

        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .error("INTERNAL_SERVER_ERROR")
                .message("An unexpected error occurred. Please try again later.")
                .path(request.getDescription(false).replace("uri=", ""))
                .details(Map.of(
                        "errorType", ex.getClass().getSimpleName(),
                        "errorMessage", ex.getMessage()
                ))
                .build();

        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
