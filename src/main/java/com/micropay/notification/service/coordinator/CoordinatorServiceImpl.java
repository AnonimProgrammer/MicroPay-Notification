package com.micropay.notification.service.coordinator;

import com.micropay.notification.dto.FailureNotificationEvent;
import com.micropay.notification.dto.SuccessNotificationEvent;
import com.micropay.notification.mapper.NotificationMapper;
import com.micropay.notification.model.NotificationModel;
import com.micropay.notification.model.NotificationType;
import com.micropay.notification.service.notification.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CoordinatorServiceImpl implements CoordinatorService {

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
