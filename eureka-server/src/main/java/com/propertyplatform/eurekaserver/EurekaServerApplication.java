package com.propertyplatform.eurekaserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;


@SpringBootApplication
@EnableEurekaServer
public class EurekaServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(EurekaServerApplication.class, args);
        System.out.println("╔════════════════════════════════════════════════╗");
        System.out.println("║  ✅ EUREKA SERVER STARTED                      ║");
        System.out.println("║  Port: 8761                                   ║");
        System.out.println("║  Dashboard: http://localhost:8761/            ║");
        System.out.println("║                                                ║");
        System.out.println("║  All microservices will register with this    ║");
        System.out.println("║  server for service discovery.                ║");
        System.out.println("╚════════════════════════════════════════════════╝");
    }
}
