package com.propertyplatform.gateway.exception;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * ╔════════════════════════════════════════════════════════╗
 * ║     ERROR RESPONSE DTO (API Gateway)                   ║
 * ╠════════════════════════════════════════════════════════╣
 * ║  Standard format for all gateway error responses.       ║
 * ║  Ensures consistent error structure across all APIs.   ║
 * ║                                                        ║
 * ║  Example JSON Response:                               ║
 * ║  {                                                     ║
 * ║    "timestamp": "2026-04-27T10:30:45",                ║
 * ║    "status": 502,                                      ║
 * ║    "error": "BAD_GATEWAY",                            ║
 * ║    "message": "Property Service unavailable",         ║
 * ║    "path": "/api/properties",                         ║
 * ║    "details": {                                        ║
 * ║      "service": "property-service",                    ║
 * ║      "reason": "Connection timeout"                   ║
 * ║    }                                                   ║
 * ║  }                                                     ║
 * ╚════════════════════════════════════════════════════════╝
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GatewayErrorResponse {

    /**
     * Timestamp when error occurred
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime timestamp;

    /**
     * HTTP status code
     */
    private int status;

    /**
     * Error type
     */
    private String error;

    /**
     * User-friendly error message
     */
    private String message;

    /**
     * API endpoint path
     */
    private String path;

    /**
     * Additional error details
     */
    private Map<String, Object> details;
}
