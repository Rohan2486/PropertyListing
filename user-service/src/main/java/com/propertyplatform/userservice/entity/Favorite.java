package com.propertyplatform.userservice.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * FAVORITE ENTITY — stores which user saved which property.
 * Only stores property ID — doesn't call Property Service (loose coupling).
 */
@Entity
@Table(name = "favorites",
       uniqueConstraints = @UniqueConstraint(
           columnNames = {"user_id", "property_id"}
       ))
public class Favorite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "property_id", nullable = false)
    private Long propertyId;

    @Column(name = "saved_at", updatable = false)
    private LocalDateTime savedAt;

    public Favorite() {}

    // ─── GETTERS & SETTERS ───
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getPropertyId() { return propertyId; }
    public void setPropertyId(Long propertyId) { this.propertyId = propertyId; }

    public LocalDateTime getSavedAt() { return savedAt; }

    @PrePersist
    protected void onCreate() {
        this.savedAt = LocalDateTime.now();
    }
}
