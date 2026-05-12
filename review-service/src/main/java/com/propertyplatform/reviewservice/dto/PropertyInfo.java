package com.propertyplatform.reviewservice.dto;

import java.math.BigDecimal;

/**
 * ╔════════════════════════════════════════════════════════╗
 * ║     PROPERTY INFO DTO (minimal data)                   ║
 * ╠════════════════════════════════════════════════════════╣
 * ║  Minimal property data returned from Property Service. ║
 * ║                                                        ║
 * ║  Used by Review Service when validating property ID   ║
 * ║  before creating review.                              ║
 * ║                                                        ║
 * ║  Only essential fields to reduce data transfer        ║
 * ║  between services.                                     ║
 * ║                                                        ║
 * ║  Example:                                              ║
 * ║  {                                                     ║
 * ║    "id": 42,                                           ║
 * ║    "title": "Beautiful House",                        ║
 * ║    "price": 450000,                                    ║
 * ║    "city": "New York"                                 ║
 * ║  }                                                     ║
 * ╚════════════════════════════════════════════════════════╝
 */
public class PropertyInfo {

    private Long id;

    private String title;

    private BigDecimal price;

    private String city;

    private Integer bedrooms;

    private String propertyType;

    public PropertyInfo() {
    }

    public PropertyInfo(Long id, String title, BigDecimal price, String city, Integer bedrooms, String propertyType) {
        this.id = id;
        this.title = title;
        this.price = price;
        this.city = city;
        this.bedrooms = bedrooms;
        this.propertyType = propertyType;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public Integer getBedrooms() { return bedrooms; }
    public void setBedrooms(Integer bedrooms) { this.bedrooms = bedrooms; }
    public String getPropertyType() { return propertyType; }
    public void setPropertyType(String propertyType) { this.propertyType = propertyType; }
}
