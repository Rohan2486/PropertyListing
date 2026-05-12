package com.propertyplatform.userservice.dto;

/**
 * DTO — Login input from client.
 * Client sends: { "email": "...", "password": "..." }
 */
public class LoginRequest {
    private String email;
    private String password;

    public LoginRequest() {}

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
