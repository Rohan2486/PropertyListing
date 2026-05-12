package com.propertyplatform.reviewservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * ╔══════════════════════════════════════════════════════╗
 * ║       REVIEW & RATING SERVICE (Port 8084)           ║
 * ╠══════════════════════════════════════════════════════╣
 * ║  Handles property reviews and ratings                ║
 * ║                                                      ║
 * ║  FEATURES:                                           ║
 * ║  • Add property reviews                             ║
 * ║  • Rate properties (1-5 stars)                      ║
 * ║  • Calculate average ratings                        ║
 * ║  • Get all reviews for a property                   ║
 * ║  • Update/Delete reviews                            ║
 * ║  • User authentication (only authenticated users    ║
 * ║    can review)                                       ║
 * ║                                                      ║
 * ║  INTEGRATION:                                        ║
 * ║  • Calls Property Service to validate property      ║
 * ║  • Calls User Service to validate user              ║
 * ║  • Sends notifications to Property Service          ║
 * ║                                                      ║
 * ║  ENDPOINTS:                                          ║
 * ║  POST   /api/reviews - Add review                   ║
 * ║  GET    /api/reviews/property/{propertyId}          ║
 * ║  GET    /api/reviews/rating/{propertyId}            ║
 * ║  PUT    /api/reviews/{reviewId} - Update review     ║
 * ║  DELETE /api/reviews/{reviewId} - Delete review     ║
 * ║                                                      ║
 * ║  DATABASE:                                           ║
 * ║  • Reviews table - Individual reviews               ║
 * ║  • RatingSummary table - Avg rating per property    ║
 * ╚══════════════════════════════════════════════════════╝
 */
@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class ReviewServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ReviewServiceApplication.class, args);
        System.out.println("╔════════════════════════════════════════════════╗");
        System.out.println("║  ✅ REVIEW SERVICE STARTED                     ║");
        System.out.println("║  Port: 8084                                   ║");
        System.out.println("║  Registered with Eureka Service Discovery    ║");
        System.out.println("║                                                ║");
        System.out.println("║  Features:                                     ║");
        System.out.println("║  • Property reviews and ratings               ║");
        System.out.println("║  • Average rating calculations                ║");
        System.out.println("║  • Inter-service communication                ║");
        System.out.println("║                                                ║");
        System.out.println("║  Swagger: http://localhost:8084/swagger-ui   ║");
        System.out.println("╚════════════════════════════════════════════════╝");
    }
}
