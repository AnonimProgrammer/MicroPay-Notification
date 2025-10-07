package com.docker.msnotification.dto;

public record FailureNotificationEvent(Long walletId, String title, String content) {}
