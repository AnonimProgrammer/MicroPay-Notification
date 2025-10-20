package com.micropay.notification.mapper;

import org.mapstruct.Mapper;
import com.micropay.notification.dto.FailureNotificationEvent;
import com.micropay.notification.dto.SuccessNotificationEvent;
import com.micropay.notification.model.NotificationModel;
import com.micropay.notification.model.NotificationType;
import com.micropay.notification.model.entity.Notification;

@Mapper(componentModel = "spring")
public interface NotificationMapper {

    NotificationModel toModel(SuccessNotificationEvent event, NotificationType type);

    NotificationModel toModel(FailureNotificationEvent event, NotificationType type);

    Notification toEntity(NotificationModel model);
}
