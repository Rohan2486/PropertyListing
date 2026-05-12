package com.propertyplatform.notificationservice.client;

import com.propertyplatform.notificationservice.dto.UserInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * ╔════════════════════════════════════════════════════════╗
 * ║     FEIGN CLIENT - User Service                        ║
 * ╠════════════════════════════════════════════════════════╣
 * ║  Inter-microservice communication using Feign.         ║
 * ║                                                        ║
 * ║  Notification Service calls User Service to:           ║
 * ║  • Validate user exists before sending notification  ║
 * ║  • Get user email/phone for sending                  ║
 * ║  • Get user preferences                              ║
 * ║                                                        ║
 * ║  Service Discovery:                                    ║
 * ║  @FeignClient(name = "user-service")                 ║
 * ║  Feign queries Eureka for user-service address       ║
 * ║  (could be 8082, could be different port)            ║
 * ║                                                        ║
 * ║  Usage Example:                                        ║
 * ║  @Autowired                                           ║
 * ║  private UserServiceClient userClient;                ║
 * ║                                                        ║
 * ║  public void sendNotification(Long userId, ...) {    ║
 * ║    UserInfo user = userClient.getUser(userId);        ║
 * ║    if (user == null) throw new NotFoundException();   ║
 * ║    // send email to user.getEmail()                  ║
 * ║  }                                                     ║
 * ╚════════════════════════════════════════════════════════╝
 */
@FeignClient(name = "user-service")
public interface UserServiceClient {

    /**
     * Get user information from User Service
     *
     * @param userId User ID to fetch
     * @return UserInfo with email and contact details
     */
    @GetMapping("/api/users/{id}")
    UserInfo getUser(@PathVariable("id") Long userId);

    /**
     * Check if user exists
     *
     * @param userId User ID to check
     * @return true if user exists
     */
    @GetMapping("/api/users/{id}/exists")
    boolean userExists(@PathVariable("id") Long userId);
}
