package com.propertyplatform.reviewservice.client;

import com.propertyplatform.reviewservice.dto.PropertyInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * ╔════════════════════════════════════════════════════════╗
 * ║     FEIGN CLIENT - Property Service                    ║
 * ╠════════════════════════════════════════════════════════╣
 * ║  Inter-microservice communication using Feign.         ║
 * ║                                                        ║
 * ║  Feign automatically generates HTTP client based on   ║
 * ║  this interface definition.                           ║
 * ║                                                        ║
 * ║  What it does:                                         ║
 * ║  1. Review Service calls Property Service             ║
 * ║  2. Feign creates HTTP GET request                    ║
 * ║  3. Uses Eureka to find property-service address     ║
 * ║  4. Sends request: GET /api/properties/{id}           ║
 * ║  5. Returns PropertyInfo POJO                         ║
 * ║                                                        ║
 * ║  Benefits:                                             ║
 * ║  • Declarative (looks like RestTemplate)             ║
 * ║  • Service name resolution via Eureka                 ║
 * ║  • Automatic error handling                           ║
 * ║  • Supports circuit breaker (Hystrix)                ║
 * ║                                                        ║
 * ║  Example Usage in Service:                            ║
 * ║  @Autowired                                           ║
 * ║  private PropertyServiceClient propertyClient;        ║
 * ║                                                        ║
 * ║  public Review createReview(ReviewDTO dto) {          ║
 * ║    PropertyInfo prop = propertyClient.getProperty(    ║
 * ║        dto.getPropertyId()                            ║
 * ║    );                                                  ║
 * ║    if (prop == null) throw new NotFoundException();   ║
 * ║    // ... create review                               ║
 * ║  }                                                     ║
 * ╚════════════════════════════════════════════════════════╝
 */
@FeignClient(name = "property-service")
public interface PropertyServiceClient {

    /**
     * Get property by ID from Property Service
     *
     * @param propertyId Property ID to fetch
     * @return PropertyInfo with basic property details
     */
    @GetMapping("/api/properties/{id}")
    PropertyInfo getProperty(@PathVariable("id") Long propertyId);

    /**
     * Check if property exists
     *
     * @param propertyId Property ID to check
     * @return true if property exists
     */
    @GetMapping("/api/properties/{id}/exists")
    boolean propertyExists(@PathVariable("id") Long propertyId);
}
