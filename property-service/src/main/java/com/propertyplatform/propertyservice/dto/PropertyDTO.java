package com.propertyplatform.propertyservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/**
 * ╔════════════════════════════════════════════════════════╗
 * ║     PROPERTY REQUEST/RESPONSE DTO                      ║
 * ╠════════════════════════════════════════════════════════╣
 * ║  Used for property creation and retrieval.             ║
 * ║                                                        ║
 * ║  Validation Rules:                                     ║
 * ║  • Title: 5-200 characters                            ║
 * ║  • Price: 1,000 - 1,000,000                          ║
 * ║  • Bedrooms: 1-10                                      ║
 * ║  • Bathrooms: 1-10                                     ║
 * ║  • Area: 100-100,000 sqft                             ║
 * ║                                                        ║
 * ║  Example Request:                                      ║
 * ║  POST /api/properties                                 ║
 * ║  {                                                     ║
 * ║    "title": "Beautiful House in NYC",                 ║
 * ║    "description": "Spacious 3BR house...",            ║
 * ║    "price": 450000,                                    ║
 * ║    "city": "New York",                                ║
 * ║    "state": "NY",                                      ║
 * ║    "bedrooms": 3,                                      ║
 * ║    "bathrooms": 2,                                     ║
 * ║    "area": 2500                                        ║
 * ║  }                                                     ║
 * ╚════════════════════════════════════════════════════════╝
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PropertyDTO {

    private Long id;

    @NotBlank(message = "Property title is required")
    @Size(min = 5, max = 200, message = "Title must be between 5 and 200 characters")
    private String title;

    @NotBlank(message = "Description is required")
    @Size(min = 10, max = 1000, message = "Description must be between 10 and 1000 characters")
    private String description;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "1000", message = "Price must be at least 1000")
    @DecimalMax(value = "1000000", message = "Price cannot exceed 1000000")
    private BigDecimal price;

    @NotBlank(message = "City is required")
    private String city;

    @NotBlank(message = "State is required")
    @Size(min = 2, max = 2, message = "State must be 2 characters (e.g., 'NY')")
    private String state;

    @NotNull(message = "Number of bedrooms is required")
    @Min(value = 1, message = "Bedrooms must be at least 1")
    @Max(value = 10, message = "Bedrooms cannot exceed 10")
    private Integer bedrooms;

    @NotNull(message = "Number of bathrooms is required")
    @Min(value = 1, message = "Bathrooms must be at least 1")
    @Max(value = 10, message = "Bathrooms cannot exceed 10")
    private Integer bathrooms;

    @NotNull(message = "Area (sqft) is required")
    @Min(value = 100, message = "Area must be at least 100 sqft")
    @Max(value = 100000, message = "Area cannot exceed 100000 sqft")
    private Integer area;

    @Pattern(
            regexp = "^(APARTMENT|HOUSE|CONDO|TOWNHOUSE|COMMERCIAL|LAND)$",
            message = "Property type must be one of: APARTMENT, HOUSE, CONDO, TOWNHOUSE, COMMERCIAL, LAND"
    )
    private String propertyType;

    private String imageUrl;

    private Boolean available;

    private Long ownerId;
}
