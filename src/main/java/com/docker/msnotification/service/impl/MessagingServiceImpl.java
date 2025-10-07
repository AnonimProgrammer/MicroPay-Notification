package com.docker.msnotification.service.impl;

import com.docker.msnotification.dto.FailureNotificationEvent;
import com.docker.msnotification.dto.SuccessNotificationEvent;
import com.docker.msnotification.mapper.NotificationMapper;
import com.docker.msnotification.model.NotificationModel;
import com.docker.msnotification.model.NotificationType;
import com.docker.msnotification.service.MessagingService;
import com.docker.msnotification.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MessagingServiceImpl implements MessagingService {

    private final NotificationService notificationService;
    private final NotificationMapper mapper;

    @Override
    public void handleSuccessNotificationEvent(SuccessNotificationEvent event) {
        NotificationModel notificationModel = mapper.toModel(event, NotificationType.SUCCEEDED_TRANSACTION);

        notificationService.createNotification(notificationModel);
    }

    @Override
    public void handleFailureNotificationEvent(FailureNotificationEvent event) {
        NotificationModel notificationModel = mapper.toModel(event, NotificationType.FAILED_TRANSACTION);

        notificationService.createNotification(notificationModel);
    }

}
