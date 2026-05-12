package com.propertyplatform.userservice.dto;

/**
 * ╔════════════════════════════════════════════════════════╗
 * ║     JWT TOKEN RESPONSE DTO                             ║
 * ╠════════════════════════════════════════════════════════╣
 * ║  Returned after successful login.                      ║
 * ║                                                        ║
 * ║  Contains:                                             ║
 * ║  • JWT token (use in Authorization header)            ║
 * ║  • Token type (always "Bearer")                       ║
 * ║  • Expiration time in milliseconds                    ║
 * ║  • User information                                   ║
 * ║                                                        ║
 * ║  Example Response:                                     ║
 * ║  {                                                     ║
 * ║    "token": "eyJhbGciOiJIUzUxMiIsInR5cCI6IkpXVCJ9...", ║
 * ║    "type": "Bearer",                                   ║
 * ║    "expiresIn": 86400000,                             ║
 * ║    "user": {                                           ║
 * ║      "id": 123,                                        ║
 * ║      "firstName": "John",                             ║
 * ║      "lastName": "Doe",                               ║
 * ║      "email": "john@example.com"                      ║
 * ║    }                                                   ║
 * ║  }                                                     ║
 * ║                                                        ║
 * ║  Usage in subsequent requests:                        ║
 * ║  curl -H "Authorization: Bearer <token>" \\           ║
 * ║       http://localhost:8080/api/properties            ║
 * ╚════════════════════════════════════════════════════════╝
 */
public class JwtTokenResponse {

    /**
     * The JWT token itself
     * Include in Authorization header: "Bearer <token>"
     */
    private String token;

    /**
     * Token type (always "Bearer" for JWT)
     */
    private String type = "Bearer";

    /**
     * Token expiration time in milliseconds (24 hours default)
     * Calculate remaining time: expiresIn - (System.currentTimeMillis())
     */
    private long expiresIn;

    /**
     * Basic user information
     */
    private UserResponse user;

    public JwtTokenResponse() {
    }

    public JwtTokenResponse(String token, String type, long expiresIn, UserResponse user) {
        this.token = token;
        this.type = type;
        this.expiresIn = expiresIn;
        this.user = user;
    }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public long getExpiresIn() { return expiresIn; }
    public void setExpiresIn(long expiresIn) { this.expiresIn = expiresIn; }
    public UserResponse getUser() { return user; }
    public void setUser(UserResponse user) { this.user = user; }
}
