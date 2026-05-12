package com.propertyplatform.gateway.controller;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Mono;

@RestController
public class GatewayFallbackController {

    @GetMapping("/")
    public Mono<Map<String, Object>> home() {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("service", "api-gateway");
        response.put("message", "Gateway is running. Use an API route.");
        response.put("routes", List.of(
                "/api/properties",
                "/api/auth",
                "/api/users",
                "/api/favorites",
                "/api/reviews",
                "/api/notifications"));
        response.put("timestamp", LocalDateTime.now());
        return Mono.just(response);
    }

    @RequestMapping("/fallback/{serviceName}")
    public Mono<ResponseEntity<Map<String, Object>>> fallback(@PathVariable String serviceName) {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("status", HttpStatus.SERVICE_UNAVAILABLE.value());
        response.put("error", "Service Unavailable");
        response.put("message", serviceName + " is unavailable or returned an error. Please try again later.");
        response.put("service", serviceName);
        response.put("timestamp", LocalDateTime.now());
        return Mono.just(ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(response));
    }
}
