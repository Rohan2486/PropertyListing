package com.propertyplatform.userservice.exception;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * ╔════════════════════════════════════════════════════════╗
 * ║     ERROR RESPONSE DTO                                 ║
 * ╠════════════════════════════════════════════════════════╣
 * ║  Standard format for all error responses.              ║
 * ║  Ensures consistent error structure across all APIs.   ║
 * ║                                                        ║
 * ║  Lombok Annotations:                                   ║
 * ║  @Data = @Getter + @Setter + @ToString +              ║
 * ║          @EqualsAndHashCode + @RequiredArgsConstructor║
 * ║  @Builder = fluent object construction                ║
 * ║  @AllArgsConstructor = constructor with all fields    ║
 * ║  @NoArgsConstructor = default constructor             ║
 * ║                                                        ║
 * ║  Example JSON Response:                               ║
 * ║  {                                                     ║
 * ║    "timestamp": "2026-04-27T10:30:45",                ║
 * ║    "status": 404,                                      ║
 * ║    "error": "NOT_FOUND",                              ║
 * ║    "message": "User with ID 123 not found",           ║
 * ║    "path": "/api/users/123",                          ║
 * ║    "details": {                                        ║
 * ║      "errorType": "ResourceNotFoundException",         ║
 * ║      "suggestion": "Verify the user ID"               ║
 * ║    }                                                   ║
 * ║  }                                                     ║
 * ╚════════════════════════════════════════════════════════╝
 */
public class ErrorResponse {

    /**
     * Timestamp when error occurred
     * Format: ISO 8601 (2026-04-27T10:30:45)
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime timestamp;

    /**
     * HTTP status code (404, 400, 401, 500, etc.)
     */
    private int status;

    /**
     * Error type (NOT_FOUND, BAD_REQUEST, UNAUTHORIZED, etc.)
     */
    private String error;

    /**
     * User-friendly error message
     * Example: "User with ID 123 not found"
     */
    private String message;

    /**
     * API endpoint path where error occurred
     * Example: "/api/users/123"
     */
    private String path;

    /**
     * Additional error details (flexible key-value pairs)
     * Useful for debugging and providing context
     * Example: {"errorType": "ResourceNotFoundException", "suggestion": "..."}
     */
    private Map<String, Object> details;

    public ErrorResponse() {
    }

    public ErrorResponse(LocalDateTime timestamp, int status, String error, String message,
                         String path, Map<String, Object> details) {
        this.timestamp = timestamp;
        this.status = status;
        this.error = error;
        this.message = message;
        this.path = path;
        this.details = details;
    }

    public static Builder builder() {
        return new Builder();
    }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }
    public String getError() { return error; }
    public void setError(String error) { this.error = error; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }
    public Map<String, Object> getDetails() { return details; }
    public void setDetails(Map<String, Object> details) { this.details = details; }

    public static class Builder {
        private LocalDateTime timestamp;
        private int status;
        private String error;
        private String message;
        private String path;
        private Map<String, Object> details;

        public Builder timestamp(LocalDateTime timestamp) { this.timestamp = timestamp; return this; }
        public Builder status(int status) { this.status = status; return this; }
        public Builder error(String error) { this.error = error; return this; }
        public Builder message(String message) { this.message = message; return this; }
        public Builder path(String path) { this.path = path; return this; }
        public Builder details(Map<String, Object> details) { this.details = details; return this; }

        public ErrorResponse build() {
            return new ErrorResponse(timestamp, status, error, message, path, details);
        }
    }
}
