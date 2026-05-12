package com.propertyplatform.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * 
 *      API GATEWAY (Port 8080)                         
 
 * Single entry point for ALL client requests.           
 *                                                         
 *   Routes incoming requests to microservices:            
 *   • /api/properties/**    → Property Service (8081)    
 *  • /api/auth/**          → User Service (8082)        
 *   • /api/users/**         → User Service (8082)        
 *   • /api/favorites/**     → User Service (8082)        
 *   • /api/reviews/**       → Review Service (8084)      
 *   • /api/notifications/** → Notification Svc (8083)    
                                                       
 *  Uses SERVICE NAMES (not hardcoded URLs) for routing  
 *   Eureka Server resolves service names → IP:port       
 *                                                        
 * Benefits:                                             
 *   • Dynamic service discovery                          
 *   • Services can move without config changes           
 *   • Load balancing support                             
 *   • Health checks automatic                            
 *                                                         
 *   Built with Spring Cloud Gateway (reactive):          
 *   • Non-blocking I/O with Netty                       
 *   • Handles thousands of connections                   
 *  • Better performance than traditional servlet       
 
 */
@SpringBootApplication
@EnableDiscoveryClient
public class ApiGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApiGatewayApplication.class, args);
        System.out.println("╔════════════════════════════════════════════════╗");
        System.out.println("║  ✅ API GATEWAY STARTED                        ║");
        System.out.println("║  Port: 8080                                   ║");
        System.out.println("║  Registered with Eureka Service Discovery    ║");
        System.out.println("║                                                ║");
        System.out.println("║  Dynamic Service Routing (via Eureka):         ║");
        System.out.println("║  /api/properties/**    → property-service     ║");
        System.out.println("║  /api/auth/**          → user-service         ║");
        System.out.println("║  /api/users/**         → user-service         ║");
        System.out.println("║  /api/favorites/**     → user-service         ║");
        System.out.println("║  /api/reviews/**       → review-service       ║");
        System.out.println("║  /api/notifications/** → notification-service ║");
        System.out.println("║                                                ║");
        System.out.println("║  Access Points:                                 ║");
        System.out.println("║  Gateway: http://localhost:8080               ║");
        System.out.println("║  Swagger: http://localhost:8080/swagger-ui   ║");
        System.out.println("║  Eureka: http://localhost:8761/               ║");
        System.out.println("╚════════════════════════════════════════════════╝");
    }
}
