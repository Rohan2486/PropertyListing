package com.propertyplatform.notificationservice.dto;

/**
 * ╔════════════════════════════════════════════════════════╗
 * ║     USER INFO DTO (minimal data)                       ║
 * ╠════════════════════════════════════════════════════════╣
 * ║  Minimal user data returned from User Service.         ║
 * ║                                                        ║
 * ║  Used by Notification Service to get contact info    ║
 * ║  (email/phone) for sending notifications.             ║
 * ║                                                        ║
 * ║  Example:                                              ║
 * ║  {                                                     ║
 * ║    "id": 123,                                          ║
 * ║    "email": "john@example.com",                       ║
 * ║    "phone": "+1234567890"                             ║
 * ║  }                                                     ║
 * ╚════════════════════════════════════════════════════════╝
 */
public class UserInfo {

    private Long id;

    private String email;

    private String phone;

    private String firstName;

    private String lastName;

    public UserInfo() {
    }

    public UserInfo(Long id, String email, String phone, String firstName, String lastName) {
        this.id = id;
        this.email = email;
        this.phone = phone;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
}
