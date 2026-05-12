package com.propertyplatform.userservice.dto;

import jakarta.validation.constraints.*;

/**
 * ╔════════════════════════════════════════════════════════╗
 * ║     USER REGISTRATION REQUEST DTO                      ║
 * ╠════════════════════════════════════════════════════════╣
 * ║  Used for user sign-up requests.                       ║
 * ║                                                        ║
 * ║  Validation Annotations:                               ║
 * ║  @NotBlank = field cannot be empty/null/whitespace   ║
 * ║  @Email = valid email format                          ║
 * ║  @Size(min,max) = string length validation            ║
 * ║  @Pattern = regex validation                          ║
 * ║                                                        ║
 * ║  Example Request:                                      ║
 * ║  POST /api/auth/register                              ║
 * ║  {                                                     ║
 * ║    "firstName": "John",                               ║
 * ║    "lastName": "Doe",                                 ║
 * ║    "email": "john@example.com",                       ║
 * ║    "password": "SecurePass123!",                      ║
 * ║    "phone": "+1234567890"                             ║
 * ║  }                                                     ║
 * ╚════════════════════════════════════════════════════════╝
 */
public class UserRegistrationRequest {

    @NotBlank(message = "First name is required")
    @Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters")
    private String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "Password must be at least 8 characters")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]+$",
            message = "Password must contain uppercase, lowercase, digit, and special character"
    )
    private String password;

    @Pattern(
            regexp = "^[+]?[0-9]{10,15}$",
            message = "Phone number must be valid (10-15 digits)"
    )
    private String phone;

    public UserRegistrationRequest() {
    }

    public UserRegistrationRequest(String firstName, String lastName, String email, String password, String phone) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.phone = phone;
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
