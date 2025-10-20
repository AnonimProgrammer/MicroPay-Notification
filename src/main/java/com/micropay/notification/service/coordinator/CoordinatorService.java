package com.micropay.notification.service.coordinator;

import com.micropay.notification.dto.FailureNotificationEvent;
import com.micropay.notification.dto.SuccessNotificationEvent;

public interface CoordinatorService {

    void handleSuccessNotificationEvent(SuccessNotificationEvent event);

    void handleFailureNotificationEvent(FailureNotificationEvent event);
}
