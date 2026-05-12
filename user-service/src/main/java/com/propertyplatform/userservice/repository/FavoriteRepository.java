package com.propertyplatform.userservice.repository;

import com.propertyplatform.userservice.entity.Favorite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * ╔══════════════════════════════════════════════════╗
 * ║         FAVORITE REPOSITORY                      ║
 * ╠══════════════════════════════════════════════════╣
 * ║  Data access for the favorites table.            ║
 * ╚══════════════════════════════════════════════════╝
 */
@Repository
public interface FavoriteRepository extends JpaRepository<Favorite, Long> {

    // Get all favorites for a specific user
    List<Favorite> findByUserId(Long userId);

    // Check if a specific property is already favorited by a user
    Optional<Favorite> findByUserIdAndPropertyId(Long userId, Long propertyId);

    // Delete a favorite (unfavorite)
    void deleteByUserIdAndPropertyId(Long userId, Long propertyId);
}
