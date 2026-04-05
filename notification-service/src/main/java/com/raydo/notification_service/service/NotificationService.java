package com.raydo.notification_service.service;

import com.raydo.notification_service.dto.NotificationRequestDTO;
import com.raydo.notification_service.dto.NotificationResponseDTO;
import com.raydo.notification_service.entity.Notification;
import com.raydo.notification_service.entity.NotificationType;
import com.raydo.notification_service.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationResponseDTO sendNotification(NotificationRequestDTO request) {

        // convert String → Enum with validation
        NotificationType type;
        try {
            type = NotificationType.valueOf(request.getType().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid notification type: " + request.getType());
        }

        // build entity
        Notification notification = Notification.builder()
                .userId(request.getUserId())
                .message(request.getMessage())
                .type(type)
                .createdAt(LocalDateTime.now())
                .build();

        // save
        Notification saved = notificationRepository.save(notification);

        // simulate sending
        logNotification(saved);

        // return response DTO
        return NotificationResponseDTO.builder()
                .id(saved.getId())
                .userId(saved.getUserId())
                .message(saved.getMessage())
                .type(saved.getType().name())
                .createdAt(saved.getCreatedAt())
                .build();
    }

    private void logNotification(Notification notification) {
        System.out.println("==== Notification Sent ====");
        System.out.println("User ID: " + notification.getUserId());
        System.out.println("Type: " + notification.getType());
        System.out.println("Message: " + notification.getMessage());
        System.out.println("Time: " + notification.getCreatedAt());
    }
}