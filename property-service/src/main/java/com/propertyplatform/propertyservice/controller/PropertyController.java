package com.propertyplatform.propertyservice.controller;

import com.propertyplatform.propertyservice.entity.Property;
import com.propertyplatform.propertyservice.service.PropertyService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * ╔══════════════════════════════════════════════════╗
 * ║        PROPERTY CONTROLLER (REST API Layer)      ║
 * ╠══════════════════════════════════════════════════╣
 * ║  Handles HTTP requests and returns JSON responses.║
 * ║                                                  ║
 * ║  ENDPOINTS:                                       ║
 * ║  ─────────────────────────────────────────────── ║
 * ║  GET    /api/properties         → List all       ║
 * ║  GET    /api/properties/{id}    → Get one        ║
 * ║  GET    /api/properties/search  → Search/filter  ║
 * ║  POST   /api/properties         → Create new     ║
 * ║  PUT    /api/properties/{id}    → Update          ║
 * ║  DELETE /api/properties/{id}    → Delete          ║
 * ╚══════════════════════════════════════════════════╝
 *
 *  REQUEST FLOW:
 *  ┌──────────┐     ┌────────────┐     ┌─────────┐     ┌────────────┐
 *  │  Client  │ ──→ │ Controller │ ──→ │ Service │ ──→ │ Repository │
 *  │ (Angular)│     │ (REST API) │     │ (Logic) │     │ (Database) │
 *  └──────────┘     └────────────┘     └─────────┘     └────────────┘
 */
@RestController                    // Combines @Controller + @ResponseBody (returns JSON)
@RequestMapping("/api/properties") // Base URL for all endpoints in this controller
@CrossOrigin(origins = "*")        // Allow requests from Angular frontend (CORS)
public class PropertyController {

    private final PropertyService propertyService;

    // Constructor injection — Spring autowires PropertyService automatically
    public PropertyController(PropertyService propertyService) {
        this.propertyService = propertyService;
    }

    // ═══════════════════════════════════════════════════
    //  GET /api/properties
    //  Returns all active property listings
    // ═══════════════════════════════════════════════════
    // Example response: [{"id":1,"title":"2BHK near station","price":7500000,...}, ...]
    @GetMapping
    public ResponseEntity<List<Property>> getAllProperties() {
        List<Property> properties = propertyService.getAllProperties();
        return ResponseEntity.ok(properties);
        // ResponseEntity.ok() → HTTP 200 status + JSON body
    }

    // ═══════════════════════════════════════════════════
    //  GET /api/properties/{id}
    //  Returns a single property by its ID
    // ═══════════════════════════════════════════════════
    // Example: GET /api/properties/5 → returns property with id=5
    // If not found: returns 404 Not Found
    @GetMapping("/{id}")
    public ResponseEntity<Property> getPropertyById(@PathVariable Long id) {
        //                                         ↑ Extracts {id} from the URL
        return propertyService.getPropertyById(id)
                .map(ResponseEntity::ok)                          // Found → 200
                .orElse(ResponseEntity.notFound().build());      // Not found → 404
    }

    @GetMapping("/{id}/exists")
    public ResponseEntity<Boolean> propertyExists(@PathVariable Long id) {
        return ResponseEntity.ok(propertyService.getPropertyById(id).isPresent());
    }

    // ═══════════════════════════════════════════════════
    //  GET /api/properties/search?city=Mumbai&type=APARTMENT
    //  Search with optional filters
    // ═══════════════════════════════════════════════════
    // @RequestParam extracts query parameters from the URL.
    // All parameters are optional (required=false).
    //
    // Examples:
    //   /api/properties/search?city=Mumbai
    //   /api/properties/search?type=APARTMENT&minPrice=5000000
    //   /api/properties/search?city=Delhi&bedrooms=3
    @GetMapping("/search")
    public ResponseEntity<List<Property>> searchProperties(
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(required = false) Integer bedrooms
    ) {
        List<Property> results = propertyService.searchProperties(
                city, type, minPrice, maxPrice, bedrooms
        );
        return ResponseEntity.ok(results);
    }

    // ═══════════════════════════════════════════════════
    //  POST /api/properties
    //  Create a new property listing
    // ═══════════════════════════════════════════════════
    // @RequestBody converts incoming JSON to Property object.
    // @Valid triggers validation annotations on the entity.
    //
    // Example request body:
    // {
    //   "title": "3BHK Villa in Whitefield",
    //   "price": 15000000,
    //   "city": "Bangalore",
    //   "propertyType": "VILLA",
    //   "bedrooms": 3,
    //   "agentName": "Rohit Sharma"
    // }
    @PostMapping
    public ResponseEntity<Property> createProperty(@Valid @RequestBody Property property) {
        Property created = propertyService.createProperty(property);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
        // HTTP 201 Created → tells client the resource was successfully created
    }

    // ═══════════════════════════════════════════════════
    //  PUT /api/properties/{id}
    //  Update an existing property
    // ═══════════════════════════════════════════════════
    @PutMapping("/{id}")
    public ResponseEntity<Property> updateProperty(
            @PathVariable Long id,
            @Valid @RequestBody Property property
    ) {
        Property updated = propertyService.updateProperty(id, property);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }

    // ═══════════════════════════════════════════════════
    //  DELETE /api/properties/{id}
    //  Soft-delete a property listing
    // ═══════════════════════════════════════════════════
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteProperty(@PathVariable Long id) {
        boolean deleted = propertyService.deleteProperty(id);
        if (deleted) {
            // Return a confirmation message as JSON
            return ResponseEntity.ok(Map.of(
                    "message", "Property deleted successfully",
                    "id", id.toString()
            ));
        }
        return ResponseEntity.notFound().build();
    }

    // ═══════════════════════════════════════════════════
    //  GET /api/properties/stats
    //  Dashboard statistics
    // ═══════════════════════════════════════════════════
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStats() {
        return ResponseEntity.ok(Map.of(
                "totalActive", propertyService.countActiveProperties(),
                "service", "property-service",
                "port", 8081,
                "status", "UP"
        ));
    }
}
