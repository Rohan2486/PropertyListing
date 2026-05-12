package com.propertyplatform.userservice.service;

import com.propertyplatform.userservice.dto.*;
import com.propertyplatform.userservice.entity.Favorite;
import com.propertyplatform.userservice.entity.User;
import com.propertyplatform.userservice.repository.FavoriteRepository;
import com.propertyplatform.userservice.repository.UserRepository;
import com.propertyplatform.userservice.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * USER SERVICE — Business Logic Layer.
 * Handles registration, login (JWT), and favorites.
 */
@Service
public class UserService {

    private final UserRepository userRepository;
    private final FavoriteRepository favoriteRepository;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       FavoriteRepository favoriteRepository,
                       JwtUtil jwtUtil,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.favoriteRepository = favoriteRepository;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }

    // ─── REGISTER ───
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            return new AuthResponse(null, request.getEmail(), null, null, "Email already registered!");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole() != null ? request.getRole() : "USER");

        User saved = userRepository.save(user);
        String token = jwtUtil.generateToken(saved.getId(), saved.getEmail(), saved.getRole());

        return new AuthResponse(saved.getId(), token, saved.getEmail(), saved.getName(),
                saved.getRole(), "Registration successful!");
    }

    // ─── LOGIN ───
    public AuthResponse login(LoginRequest request) {
        return userRepository.findByEmail(request.getEmail())
                .map(user -> {
                    if (passwordEncoder.matches(request.getPassword(), user.getPassword())) {
                        String token = jwtUtil.generateToken(user.getId(), user.getEmail(), user.getRole());
                        return new AuthResponse(user.getId(), token, user.getEmail(), user.getName(),
                                user.getRole(), "Login successful!");
                    } else {
                        return new AuthResponse(null, request.getEmail(), null, null, "Invalid password!");
                    }
                })
                .orElse(new AuthResponse(null, request.getEmail(), null, null, "User not found!"));
    }

    // ─── ADD FAVORITE ───
    @Transactional
    public Map<String, Object> addFavorite(Long userId, Long propertyId) {
        if (favoriteRepository.findByUserIdAndPropertyId(userId, propertyId).isPresent()) {
            return Map.of("message", "Already in favorites", "propertyId", propertyId);
        }

        Favorite favorite = new Favorite();
        favorite.setUserId(userId);
        favorite.setPropertyId(propertyId);
        favoriteRepository.save(favorite);

        return Map.of("message", "Added to favorites", "propertyId", propertyId);
    }

    // ─── GET FAVORITES ───
    public List<Favorite> getFavorites(Long userId) {
        return favoriteRepository.findByUserId(userId);
    }

    @SuppressWarnings("null")
    public Optional<User> getUserById(Long userId) {
        return userRepository.findById((userId));
    }

    @SuppressWarnings("null")
    public boolean userExists(Long userId) {
        return userRepository.existsById((userId));
    }

    // ─── REMOVE FAVORITE ───
    @Transactional
    public Map<String, Object> removeFavorite(Long userId, Long propertyId) {
        favoriteRepository.deleteByUserIdAndPropertyId(userId, propertyId);
        return Map.of("message", "Removed from favorites", "propertyId", propertyId);
    }
}
