package com.propertyplatform.propertyservice.repository;

import com.propertyplatform.propertyservice.entity.Property;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * ╔══════════════════════════════════════════════════╗
 * ║           PROPERTY REPOSITORY (Data Access)      ║
 * ╠══════════════════════════════════════════════════╣
 * ║  JpaRepository gives us CRUD for FREE:           ║
 * ║                                                  ║
 * ║  • save(property)      → INSERT / UPDATE         ║
 * ║  • findById(id)        → SELECT ... WHERE id=?   ║
 * ║  • findAll()           → SELECT * FROM properties ║
 * ║  • deleteById(id)      → DELETE ... WHERE id=?   ║
 * ║  • count()             → SELECT COUNT(*)         ║
 * ║                                                  ║
 * ║  We just define the interface — Spring generates  ║
 * ║  the actual SQL queries at runtime!               ║
 * ╚══════════════════════════════════════════════════╝
 *
 *  HOW SPRING DATA JPA NAMING WORKS:
 *  ────────────────────────────────────────────────
 *  Method name          →  Generated SQL
 *  ────────────────────────────────────────────────
 *  findByCity("Mumbai") →  WHERE city = 'Mumbai'
 *  findByPriceLessThan  →  WHERE price < ?
 *  findByPropertyType   →  WHERE property_type = ?
 *  ────────────────────────────────────────────────
 *  Spring reads the method name and builds the query!
 */
@Repository  // Marks this as a Spring-managed data access component
public interface PropertyRepository extends JpaRepository<Property, Long> {
    //                                         ↑          ↑
    //                                      Entity     ID Type

    // ─── SEARCH BY CITY ─────────────────────────────────────
    // SQL: SELECT * FROM properties WHERE LOWER(city) = LOWER(?)
    // Case-insensitive: "mumbai", "Mumbai", "MUMBAI" all work
    List<Property> findByCityIgnoreCase(String city);

    // ─── SEARCH BY PROPERTY TYPE ────────────────────────────
    // SQL: SELECT * FROM properties WHERE property_type = ?
    List<Property> findByPropertyType(String propertyType);

    // ─── SEARCH BY STATUS ───────────────────────────────────
    // SQL: SELECT * FROM properties WHERE status = ?
    List<Property> findByStatus(String status);

    // ─── SEARCH BY PRICE RANGE ──────────────────────────────
    // SQL: SELECT * FROM properties WHERE price BETWEEN ? AND ?
    List<Property> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);

    // ─── SEARCH BY CITY AND TYPE (Combined Filter) ─────────
    // SQL: SELECT * FROM properties WHERE LOWER(city) = LOWER(?) AND property_type = ?
    List<Property> findByCityIgnoreCaseAndPropertyType(String city, String propertyType);

    // ─── CUSTOM QUERY: Advanced Search ──────────────────────
    // When method naming gets too complex, use @Query with JPQL
    // JPQL = Java Persistence Query Language (similar to SQL but uses entity names)
    @Query("SELECT p FROM Property p WHERE " +
           "(:city IS NULL OR LOWER(p.city) = LOWER(:city)) AND " +
           "(:type IS NULL OR p.propertyType = :type) AND " +
           "(:minPrice IS NULL OR p.price >= :minPrice) AND " +
           "(:maxPrice IS NULL OR p.price <= :maxPrice) AND " +
           "(:bedrooms IS NULL OR p.bedrooms = :bedrooms) AND " +
           "p.status = 'ACTIVE'")
    List<Property> searchProperties(
            @Param("city") String city,
            @Param("type") String type,
            @Param("minPrice") BigDecimal minPrice,
            @Param("maxPrice") BigDecimal maxPrice,
            @Param("bedrooms") Integer bedrooms
    );
}
