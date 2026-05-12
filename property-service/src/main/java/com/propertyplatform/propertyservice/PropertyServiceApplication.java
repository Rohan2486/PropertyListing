package com.propertyplatform.propertyservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;


@SpringBootApplication
@EnableDiscoveryClient
public class PropertyServiceApplication {

    public static void main(String[] args) {
        // Starts the embedded Tomcat server on port 8081
        // (port configured in application.yml)
        SpringApplication.run(PropertyServiceApplication.class, args);
        System.out.println("✅ Property Service is running on port 8081");
    }
}
