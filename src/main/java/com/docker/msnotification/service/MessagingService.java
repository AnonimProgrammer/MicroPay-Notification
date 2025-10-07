package com.docker.msnotification.service;

import com.docker.msnotification.dto.FailureNotificationEvent;
import com.docker.msnotification.dto.SuccessNotificationEvent;

public interface MessagingService {

    void handleSuccessNotificationEvent(SuccessNotificationEvent event);

    void handleFailureNotificationEvent(FailureNotificationEvent event);
}
