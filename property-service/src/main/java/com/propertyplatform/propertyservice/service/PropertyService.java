package com.propertyplatform.propertyservice.service;

import com.propertyplatform.propertyservice.entity.Property;
import com.propertyplatform.propertyservice.repository.PropertyRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * ╔══════════════════════════════════════════════════╗
 * ║          PROPERTY SERVICE (Business Logic)       ║
 * ╠══════════════════════════════════════════════════╣
 * ║  Contains all business rules for properties.     ║
 * ║                                                  ║
 * ║  WHY A SEPARATE SERVICE LAYER?                   ║
 * ║  ─────────────────────────────────────────────── ║
 * ║  Controller → handles HTTP requests/responses    ║
 * ║  Service    → handles business logic             ║
 * ║  Repository → handles database queries           ║
 * ║                                                  ║
 * ║  This separation makes code:                     ║
 * ║  • Testable (mock the service in controller tests) ║
 * ║  • Reusable (same logic for REST & Kafka events) ║
 * ║  • Maintainable (change logic without touching API) ║
 * ╚══════════════════════════════════════════════════╝
 */
@Service  // Marks this class as a Spring-managed service bean
public class PropertyService {

    // ─── DEPENDENCY INJECTION ───────────────────────────────
    // Spring automatically injects PropertyRepository here.
    // This is "Constructor Injection" — the recommended approach.
    // Why? It makes dependencies explicit and testable.
    private final PropertyRepository propertyRepository;

    public PropertyService(PropertyRepository propertyRepository) {
        this.propertyRepository = propertyRepository;
    }

    // ─── GET ALL PROPERTIES ─────────────────────────────────
    // Returns all active properties from the database.
    // Used by: GET /api/properties
    public List<Property> getAllProperties() {
        return propertyRepository.findByStatus("ACTIVE");
    }

    // ─── GET PROPERTY BY ID ─────────────────────────────────
    // Returns a single property or empty if not found.
    // Optional<Property> avoids NullPointerException — a Java best practice.
    // Used by: GET /api/properties/{id}
    @SuppressWarnings("null")
    public Optional<Property> getPropertyById(Long id) {
        return propertyRepository.findById((id));
    }

    // ─── SEARCH PROPERTIES ──────────────────────────────────
    // Flexible search with optional filters.
    // Any null parameter is ignored in the query.
    //
    // Example calls:
    //   searchProperties("Mumbai", null, null, null, null) → all Mumbai properties
    //   searchProperties(null, "APARTMENT", 5000000, 10000000, null) → apartments in price range
    //   searchProperties("Delhi", "HOUSE", null, null, 3) → 3BHK houses in Delhi
    public List<Property> searchProperties(String city, String type,
                                           BigDecimal minPrice, BigDecimal maxPrice,
                                           Integer bedrooms) {
        return propertyRepository.searchProperties(city, type, minPrice, maxPrice, bedrooms);
    }

    // ─── CREATE PROPERTY ────────────────────────────────────
    // Saves a new property listing to the database.
    // The @PrePersist hook in the entity auto-sets createdAt.
    //
    // In a real system, this would also:
    // 1. Validate the agent's JWT token
    // 2. Upload the image to cloud storage
    // 3. Publish "property.added" event to Kafka
    // Used by: POST /api/properties
    public Property createProperty(Property property) {
        property.setStatus("ACTIVE");
        Property saved = propertyRepository.save(property);

        // 🔔 In production: publish Kafka event here
        // kafkaTemplate.send("property.added", saved);
        System.out.println("📧 [Kafka Simulation] Event published: property.added → " + saved.getTitle());

        return saved;
    }

    // ─── UPDATE PROPERTY ────────────────────────────────────
    // Updates an existing property. Returns null if not found.
    // Used by: PUT /api/properties/{id}
    @SuppressWarnings("null")
    public Property updateProperty(Long id, Property updated) {
        return propertyRepository.findById((id))
                .map(existing -> {
                    existing.setTitle(updated.getTitle());
                    existing.setDescription(updated.getDescription());
                    existing.setPrice(updated.getPrice());
                    existing.setCity(updated.getCity());
                    existing.setPropertyType(updated.getPropertyType());
                    existing.setBedrooms(updated.getBedrooms());
                    existing.setImageUrl(updated.getImageUrl());
                    existing.setAgentName(updated.getAgentName());
                    existing.setAgentEmail(updated.getAgentEmail());
                    return propertyRepository.save(existing);
                })
                .orElse(null);
    }

    // ─── DELETE PROPERTY ────────────────────────────────────
    // Soft-delete: sets status to "DELETED" instead of removing the row.
    // Why? We can restore accidentally deleted properties.
    // Used by: DELETE /api/properties/{id}
    @SuppressWarnings("null")
    public boolean deleteProperty(Long id) {
        return propertyRepository.findById((id))
                .map(property -> {
                    property.setStatus("DELETED");
                    propertyRepository.save(property);
                    System.out.println("🗑️ Property deleted (soft): " + property.getTitle());
                    return true;
                })
                .orElse(false);
    }

    // ─── GET PROPERTIES BY CITY ─────────────────────────────
    // Quick filter by city name.
    public List<Property> getPropertiesByCity(String city) {
        return propertyRepository.findByCityIgnoreCase(city);
    }

    // ─── COUNT ACTIVE PROPERTIES ────────────────────────────
    // Used for dashboard stats.
    public long countActiveProperties() {
        return propertyRepository.findByStatus("ACTIVE").size();
    }
}
