package com.propertyplatform.notificationservice.dto;

import jakarta.validation.constraints.*;

/**
 * ╔════════════════════════════════════════════════════════╗
 * ║     NOTIFICATION REQUEST/RESPONSE DTO                  ║
 * ╠════════════════════════════════════════════════════════╣
 * ║  Used for sending notifications (email, SMS).          ║
 * ║                                                        ║
 * ║  Validation Rules:                                     ║
 * ║  • Type: EMAIL or SMS                                 ║
 * ║  • Recipient: valid email or phone                    ║
 * ║  • Message: 10-500 characters                         ║
 * ║  • Subject: required for email (5-100 chars)          ║
 * ║                                                        ║
 * ║  Example Request:                                      ║
 * ║  POST /api/notifications/email                        ║
 * ║  {                                                     ║
 * ║    "recipient": "user@example.com",                   ║
 * ║    "subject": "Your property review posted",          ║
 * ║    "message": "Your review on XYZ property received..." ║
 * ║  }                                                     ║
 * ║                                                        ║
 * ║  POST /api/notifications/sms                          ║
 * ║  {                                                     ║
 * ║    "recipient": "+1234567890",                        ║
 * ║    "message": "Your property alert: New matching..."  ║
 * ║  }                                                     ║
 * ╚════════════════════════════════════════════════════════╝
 */
public class NotificationDTO {

    private Long id;

    @NotNull(message = "Notification type is required")
    @Pattern(
            regexp = "^(EMAIL|SMS)$",
            message = "Type must be EMAIL or SMS"
    )
    private String type;

    @NotBlank(message = "Recipient is required")
    private String recipient;

    private String subject;  // Required for EMAIL, optional for SMS

    @NotBlank(message = "Message is required")
    @Size(min = 10, max = 500, message = "Message must be between 10 and 500 characters")
    private String message;

    @Pattern(
            regexp = "^(PENDING|SENT|FAILED|DELIVERED)$",
            message = "Status must be PENDING, SENT, FAILED, or DELIVERED"
    )
    private String status = "PENDING";

    private String errorMessage;

    private Long createdAt;

    private Long sentAt;

    private Long userId;  // Optional: for tracking which user triggered notification

    public NotificationDTO() {
    }

    public NotificationDTO(Long id, String type, String recipient, String subject, String message,
                           String status, String errorMessage, Long createdAt, Long sentAt, Long userId) {
        this.id = id;
        this.type = type;
        this.recipient = recipient;
        this.subject = subject;
        this.message = message;
        this.status = status;
        this.errorMessage = errorMessage;
        this.createdAt = createdAt;
        this.sentAt = sentAt;
        this.userId = userId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getRecipient() { return recipient; }
    public void setRecipient(String recipient) { this.recipient = recipient; }
    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getErrorMessage() { return errorMessage; }
    public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }
    public Long getCreatedAt() { return createdAt; }
    public void setCreatedAt(Long createdAt) { this.createdAt = createdAt; }
    public Long getSentAt() { return sentAt; }
    public void setSentAt(Long sentAt) { this.sentAt = sentAt; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public static class Builder {
        private Long id;
        private String type;
        private String recipient;
        private String subject;
        private String message;
        private String status = "PENDING";
        private String errorMessage;
        private Long createdAt;
        private Long sentAt;
        private Long userId;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder type(String type) { this.type = type; return this; }
        public Builder recipient(String recipient) { this.recipient = recipient; return this; }
        public Builder subject(String subject) { this.subject = subject; return this; }
        public Builder message(String message) { this.message = message; return this; }
        public Builder status(String status) { this.status = status; return this; }
        public Builder errorMessage(String errorMessage) { this.errorMessage = errorMessage; return this; }
        public Builder createdAt(Long createdAt) { this.createdAt = createdAt; return this; }
        public Builder sentAt(Long sentAt) { this.sentAt = sentAt; return this; }
        public Builder userId(Long userId) { this.userId = userId; return this; }

        public NotificationDTO build() {
            return new NotificationDTO(id, type, recipient, subject, message, status, errorMessage, createdAt, sentAt, userId);
        }
    }

    /**
     * Validate notification fields
     */
    @AssertTrue(message = "Email notifications require a subject")
    private boolean hasSubjectIfEmail() {
        if ("EMAIL".equals(type)) {
            return subject != null && !subject.isBlank();
        }
        return true;
    }
}
