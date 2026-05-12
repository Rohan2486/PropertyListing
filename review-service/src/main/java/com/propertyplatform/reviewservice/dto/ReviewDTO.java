package com.propertyplatform.reviewservice.dto;

import jakarta.validation.constraints.*;

/**
 * ╔════════════════════════════════════════════════════════╗
 * ║     REVIEW REQUEST/RESPONSE DTO                        ║
 * ╠════════════════════════════════════════════════════════╣
 * ║  Used for property reviews and ratings.                ║
 * ║                                                        ║
 * ║  Validation Rules:                                     ║
 * ║  • Rating: 1-5 stars                                   ║
 * ║  • Comment: 10-500 characters                         ║
 * ║  • Property ID: Required                              ║
 * ║  • User ID: Required                                  ║
 * ║                                                        ║
 * ║  Example Request:                                      ║
 * ║  POST /api/reviews                                    ║
 * ║  {                                                     ║
 * ║    "propertyId": 42,                                   ║
 * ║    "userId": 12,                                       ║
 * ║    "rating": 5,                                        ║
 * ║    "comment": "Amazing house! Very clean and spacious" ║
 * ║  }                                                     ║
 * ╚════════════════════════════════════════════════════════╝
 */
public class ReviewDTO {

    private Long id;

    @NotNull(message = "Property ID is required")
    private Long propertyId;

    @NotNull(message = "User ID is required")
    private Long userId;

    @NotNull(message = "Rating is required")
    @Min(value = 1, message = "Rating must be at least 1 star")
    @Max(value = 5, message = "Rating cannot exceed 5 stars")
    private Integer rating;

    @NotBlank(message = "Comment is required")
    @Size(min = 10, max = 500, message = "Comment must be between 10 and 500 characters")
    private String comment;

    private String userName;

    private Long createdAt;

    private Long updatedAt;

    public ReviewDTO() {
    }

    public ReviewDTO(Long id, Long propertyId, Long userId, Integer rating, String comment,
                     String userName, Long createdAt, Long updatedAt) {
        this.id = id;
        this.propertyId = propertyId;
        this.userId = userId;
        this.rating = rating;
        this.comment = comment;
        this.userName = userName;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getPropertyId() { return propertyId; }
    public void setPropertyId(Long propertyId) { this.propertyId = propertyId; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public Integer getRating() { return rating; }
    public void setRating(Integer rating) { this.rating = rating; }
    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    public Long getCreatedAt() { return createdAt; }
    public void setCreatedAt(Long createdAt) { this.createdAt = createdAt; }
    public Long getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Long updatedAt) { this.updatedAt = updatedAt; }

    public static class Builder {
        private Long id;
        private Long propertyId;
        private Long userId;
        private Integer rating;
        private String comment;
        private String userName;
        private Long createdAt;
        private Long updatedAt;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder propertyId(Long propertyId) { this.propertyId = propertyId; return this; }
        public Builder userId(Long userId) { this.userId = userId; return this; }
        public Builder rating(Integer rating) { this.rating = rating; return this; }
        public Builder comment(String comment) { this.comment = comment; return this; }
        public Builder userName(String userName) { this.userName = userName; return this; }
        public Builder createdAt(Long createdAt) { this.createdAt = createdAt; return this; }
        public Builder updatedAt(Long updatedAt) { this.updatedAt = updatedAt; return this; }

        public ReviewDTO build() {
            return new ReviewDTO(id, propertyId, userId, rating, comment, userName, createdAt, updatedAt);
        }
    }
}
