package com.raydo.notification_service.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;


/**
 * Data Transfer Object for creating a new notification.
 *
 * Contains the required fields for creating a new notification.
 */
@Getter
@Setter
public class NotificationRequestDTO {

    /**
     * The ID of the user for whom the notification will be sent.
     */
    private UUID userId;

    /**
     * The message for the notification.
     */
    private String message;

    /**
     * The type of notification to be sent.
     * Possible values are "PUSH", "SMS", or "EMAIL".
     */
    private String type;
}