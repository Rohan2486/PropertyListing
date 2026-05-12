package com.propertyplatform.userservice.dto;

/**
 * ╔════════════════════════════════════════════════════════╗
 * ║     USER RESPONSE DTO                                  ║
 * ╠════════════════════════════════════════════════════════╣
 * ║  Returned when querying user information.              ║
 * ║                                                        ║
 * ║  Never includes sensitive data:                        ║
 * ║  ✗ Password hash                                       ║
 * ║  ✗ JWT token                                           ║
 * ║  ✗ Internal IDs (except userId)                       ║
 * ║                                                        ║
 * ║  Only public/needed information:                       ║
 * ║  ✓ User ID                                             ║
 * ║  ✓ First & last name                                  ║
 * ║  ✓ Email                                               ║
 * ║  ✓ Phone                                               ║
 * ║  ✓ Created date                                        ║
 * ╚════════════════════════════════════════════════════════╝
 */
public class UserResponse {

    private Long id;

    private String firstName;

    private String lastName;

    private String email;

    private String phone;

    public UserResponse() {
    }

    public UserResponse(Long id, String firstName, String lastName, String email, String phone) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    /**
     * Concatenated full name for convenience
     */
    public String getFullName() {
        return firstName + " " + lastName;
    }
}
