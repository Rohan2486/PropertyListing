package com.propertyplatform.notificationservice.controller;

import com.propertyplatform.notificationservice.dto.NotificationDTO;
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
@RequestMapping("/api/notifications")
@CrossOrigin(origins = "*")
public class NotificationController {

    private final AtomicLong ids = new AtomicLong(1);
    private final List<NotificationDTO> notifications = new CopyOnWriteArrayList<>();

    @GetMapping
    public ResponseEntity<List<NotificationDTO>> getNotifications() {
        return ResponseEntity.ok(notifications);
    }

    @GetMapping("/{id}")
    public ResponseEntity<NotificationDTO> getNotification(@PathVariable Long id) {
        return notifications.stream()
                .filter(notification -> id.equals(notification.getId()))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<NotificationDTO> sendNotification(@Valid @RequestBody NotificationDTO request) {
        NotificationDTO saved = NotificationDTO.builder()
                .id(ids.getAndIncrement())
                .type(request.getType())
                .recipient(request.getRecipient())
                .subject(request.getSubject())
                .message(request.getMessage())
                .status("SENT")
                .createdAt(Instant.now().toEpochMilli())
                .sentAt(Instant.now().toEpochMilli())
                .userId(request.getUserId())
                .build();

        notifications.add(saved);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PostMapping("/email")
    public ResponseEntity<NotificationDTO> sendEmail(@RequestBody NotificationDTO request) {
        request.setType("EMAIL");
        return sendNotification(request);
    }

    @PostMapping("/sms")
    public ResponseEntity<NotificationDTO> sendSms(@RequestBody NotificationDTO request) {
        request.setType("SMS");
        return sendNotification(request);
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStats() {
        return ResponseEntity.ok(Map.of(
                "total", notifications.size(),
                "service", "notification-service",
                "port", 8083,
                "status", "UP"
        ));
    }
}
