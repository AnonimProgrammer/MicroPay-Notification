package com.micropay.notification.model;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class NotificationModel {

    private Long id;
    private Long walletId;
    private NotificationType type;
    private String title;
    private String content;
    private LocalDateTime createdAt;

}
