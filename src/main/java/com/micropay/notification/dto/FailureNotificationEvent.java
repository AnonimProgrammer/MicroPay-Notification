package com.micropay.notification.dto;

import java.util.UUID;

public record FailureNotificationEvent(
        UUID eventId,
        Long walletId,
        String title,
        String content
) {}
