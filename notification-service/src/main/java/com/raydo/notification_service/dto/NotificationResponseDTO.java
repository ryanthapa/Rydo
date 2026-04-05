package com.raydo.notification_service.dto;

import com.raydo.notification_service.entity.NotificationType;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Data Transfer Object for notification responses.
 *
 * Contains the fields that will be returned when querying for notifications.
 */
@Getter
@Setter
@Builder
public class NotificationResponseDTO {

    /**
     * The unique identifier of the notification.
     */
    private UUID id;

    /**
     * The ID of the user for whom the notification was sent.
     */
    private UUID userId;

    /**
     * The message of the notification.
     */
    private String message;

    /**
     * The type of notification that was sent.
     */
    private String type;

    /**
     * The timestamp when the notification was created.
     */
    private LocalDateTime createdAt;

}
