package com.propertyplatform.userservice.controller;

import com.propertyplatform.userservice.dto.*;
import com.propertyplatform.userservice.entity.Favorite;
import com.propertyplatform.userservice.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * ╔══════════════════════════════════════════════════╗
 * ║        USER CONTROLLER (REST API Layer)          ║
 * ╠══════════════════════════════════════════════════╣
 * ║  ENDPOINTS:                                       ║
 * ║  ─────────────────────────────────────────────── ║
 * ║  POST /api/auth/register    → Create account     ║
 * ║  POST /api/auth/login       → Login, get JWT     ║
 * ║  GET  /api/favorites/{uid}  → Get user favorites ║
 * ║  POST /api/favorites        → Add favorite       ║
 * ║  DELETE /api/favorites      → Remove favorite    ║
 * ╚══════════════════════════════════════════════════╝
 */
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // ═══════════════════════════════════════════════════
    //  POST /api/auth/register
    //  Create a new user account
    // ═══════════════════════════════════════════════════
    // Request:  { "name": "Rahul", "email": "rahul@mail.com", "password": "pass123", "role": "AGENT" }
    // Response: { "token": "eyJ...", "email": "rahul@mail.com", "name": "Rahul", "role": "AGENT", "message": "..." }
    @PostMapping("/auth/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request) {
        AuthResponse response = userService.register(request);
        if (response.getToken() != null) {
            return ResponseEntity.ok(response);
        }
        return ResponseEntity.badRequest().body(response);
    }

    // ═══════════════════════════════════════════════════
    //  POST /api/auth/login
    //  Login and receive JWT token
    // ═══════════════════════════════════════════════════
    // Request:  { "email": "rahul@mail.com", "password": "pass123" }
    // Response: { "token": "eyJ...", "email": "...", "role": "AGENT", "message": "Login successful!" }
    @PostMapping("/auth/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        AuthResponse response = userService.login(request);
        if (response.getToken() != null) {
            return ResponseEntity.ok(response);
        }
        return ResponseEntity.status(401).body(response);
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<UserResponse> getUser(@PathVariable Long id) {
        return userService.getUserById(id)
                .map(user -> {
                    String[] nameParts = user.getName().split(" ", 2);
                    String firstName = nameParts[0];
                    String lastName = nameParts.length > 1 ? nameParts[1] : "";
                    return ResponseEntity.ok(new UserResponse(
                            user.getId(),
                            firstName,
                            lastName,
                            user.getEmail(),
                            null
                    ));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/users/{id}/exists")
    public ResponseEntity<Boolean> userExists(@PathVariable Long id) {
        return ResponseEntity.ok(userService.userExists(id));
    }

    // ═══════════════════════════════════════════════════
    //  GET /api/favorites/{userId}
    //  Get all favorite properties for a user
    // ═══════════════════════════════════════════════════
    @GetMapping("/favorites/{userId}")
    public ResponseEntity<List<Favorite>> getFavorites(@PathVariable Long userId) {
        return ResponseEntity.ok(userService.getFavorites(userId));
    }

    // ═══════════════════════════════════════════════════
    //  POST /api/favorites
    //  Add a property to favorites
    // ═══════════════════════════════════════════════════
    // Request: { "userId": 1, "propertyId": 5 }
    @PostMapping("/favorites")
    public ResponseEntity<Map<String, Object>> addFavorite(
            @RequestBody Map<String, Long> request
    ) {
        Long userId = request.get("userId");
        Long propertyId = request.get("propertyId");
        return ResponseEntity.ok(userService.addFavorite(userId, propertyId));
    }

    // ═══════════════════════════════════════════════════
    //  DELETE /api/favorites
    //  Remove a property from favorites
    // ═══════════════════════════════════════════════════
    @DeleteMapping("/favorites")
    public ResponseEntity<Map<String, Object>> removeFavorite(
            @RequestBody Map<String, Long> request
    ) {
        Long userId = request.get("userId");
        Long propertyId = request.get("propertyId");
        return ResponseEntity.ok(userService.removeFavorite(userId, propertyId));
    }
}
