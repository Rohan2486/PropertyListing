package com.propertyplatform.reviewservice.controller;

import com.propertyplatform.reviewservice.dto.ReviewDTO;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/reviews")
@CrossOrigin(origins = "*")
public class ReviewController {

    private final AtomicLong ids = new AtomicLong(1);
    private final List<ReviewDTO> reviews = new CopyOnWriteArrayList<>();

    @PostMapping
    public ResponseEntity<ReviewDTO> createReview(@Valid @RequestBody ReviewDTO request) {
        long now = Instant.now().toEpochMilli();
        ReviewDTO saved = ReviewDTO.builder()
                .id(ids.getAndIncrement())
                .propertyId(request.getPropertyId())
                .userId(request.getUserId())
                .rating(request.getRating())
                .comment(request.getComment())
                .userName(request.getUserName())
                .createdAt(now)
                .updatedAt(now)
                .build();

        reviews.add(saved);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public ResponseEntity<List<ReviewDTO>> getReviews() {
        return ResponseEntity.ok(reviews);
    }

    @GetMapping("/property/{propertyId}")
    public ResponseEntity<List<ReviewDTO>> getReviewsByProperty(@PathVariable Long propertyId) {
        return ResponseEntity.ok(reviews.stream()
                .filter(review -> propertyId.equals(review.getPropertyId()))
                .toList());
    }

    @GetMapping("/rating/{propertyId}")
    public ResponseEntity<Map<String, Object>> getAverageRating(@PathVariable Long propertyId) {
        List<ReviewDTO> propertyReviews = reviews.stream()
                .filter(review -> propertyId.equals(review.getPropertyId()))
                .toList();

        double average = propertyReviews.stream()
                .mapToInt(ReviewDTO::getRating)
                .average()
                .orElse(0.0);

        return ResponseEntity.ok(Map.of(
                "propertyId", propertyId,
                "averageRating", average,
                "reviewCount", propertyReviews.size()
        ));
    }

    @PutMapping("/{reviewId}")
    public ResponseEntity<ReviewDTO> updateReview(
            @PathVariable Long reviewId,
            @Valid @RequestBody ReviewDTO request
    ) {
        return reviews.stream()
                .filter(review -> reviewId.equals(review.getId()))
                .findFirst()
                .map(existing -> {
                    existing.setRating(request.getRating());
                    existing.setComment(request.getComment());
                    existing.setUpdatedAt(Instant.now().toEpochMilli());
                    return ResponseEntity.ok(existing);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{reviewId}")
    public ResponseEntity<Map<String, String>> deleteReview(@PathVariable Long reviewId) {
        boolean removed = reviews.removeIf(review -> reviewId.equals(review.getId()));
        if (!removed) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(Map.of("message", "Review deleted successfully", "id", reviewId.toString()));
    }
}
