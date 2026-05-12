package com.propertyplatform.userservice.repository;

import com.propertyplatform.userservice.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * ╔══════════════════════════════════════════════════╗
 * ║            USER REPOSITORY                       ║
 * ╠══════════════════════════════════════════════════╣
 * ║  Data access for the users table.                ║
 * ║  Extends JpaRepository → gets CRUD for free.     ║
 * ╚══════════════════════════════════════════════════╝
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // SQL: SELECT * FROM users WHERE email = ?
    // Used for login — find user by their email address
    Optional<User> findByEmail(String email);

    // SQL: SELECT CASE WHEN COUNT(*) > 0 THEN true ELSE false END
    //      FROM users WHERE email = ?
    // Used during registration to check if email already exists
    boolean existsByEmail(String email);
}
