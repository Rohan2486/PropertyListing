package com.propertyplatform.userservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * ╔════════════════════════════════════════════════════════╗
 * ║     USER LOGIN REQUEST DTO                             ║
 * ╠════════════════════════════════════════════════════════╣
 * ║  Used for user login requests.                         ║
 * ║                                                        ║
 * ║  Response includes JWT token and user info.            ║
 * ║                                                        ║
 * ║  Example Request:                                      ║
 * ║  POST /api/auth/login                                 ║
 * ║  {                                                     ║
 * ║    "email": "john@example.com",                       ║
 * ║    "password": "SecurePass123!"                       ║
 * ║  }                                                     ║
 * ║                                                        ║
 * ║  Success Response (200):                               ║
 * ║  {                                                     ║
 * ║    "token": "eyJhbGciOiJIUzUxMiIsInR5cCI...",        ║
 * ║    "type": "Bearer",                                   ║
 * ║    "expiresIn": 86400000,                             ║
 * ║    "user": {                                           ║
 * ║      "id": 1,                                          ║
 * ║      "firstName": "John",                             ║
 * ║      "email": "john@example.com"                      ║
 * ║    }                                                   ║
 * ║  }                                                     ║
 * ╚════════════════════════════════════════════════════════╝
 */
public class UserLoginRequest {

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;

    @NotBlank(message = "Password is required")
    private String password;

    public UserLoginRequest() {
    }

    public UserLoginRequest(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
