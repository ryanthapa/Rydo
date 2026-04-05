package com.raydo.notification_service.controller;

import com.raydo.notification_service.dto.NotificationRequestDTO;
import com.raydo.notification_service.dto.NotificationResponseDTO;
import com.raydo.notification_service.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping("/send")
    public ResponseEntity<NotificationResponseDTO> sendNotification(
            @RequestBody NotificationRequestDTO request
    ) {

        NotificationResponseDTO response = notificationService.sendNotification(request);

        return ResponseEntity.status(201).body(response);
    }
}