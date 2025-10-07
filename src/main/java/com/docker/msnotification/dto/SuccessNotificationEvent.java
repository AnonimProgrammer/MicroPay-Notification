package com.docker.msnotification.dto;

public record SuccessNotificationEvent(Long walletId, String title, String content) {}
