package com.propertyplatform.notificationservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class NotificationServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(NotificationServiceApplication.class, args);
        System.out.println("╔════════════════════════════════════════════════╗");
        System.out.println("║  ✅ NOTIFICATION SERVICE STARTED               ║");
        System.out.println("║  Port: 8083                                   ║");
        System.out.println("║  Registered with Eureka Service Discovery    ║");
        System.out.println("║                                                ║");
        System.out.println("║  Features:                                     ║");
        System.out.println("║  • Email notifications                        ║");
        System.out.println("║  • SMS alerts                                 ║");
        System.out.println("║  • Async queue processing                    ║");
        System.out.println("║  • Status tracking                            ║");
        System.out.println("║                                                ║");
        System.out.println("║  Swagger: http://localhost:8083/swagger-ui   ║");
        System.out.println("╚════════════════════════════════════════════════╝");
    }
}
