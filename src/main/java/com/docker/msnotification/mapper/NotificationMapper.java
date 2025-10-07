package com.docker.msnotification.mapper;

import org.mapstruct.Mapper;
import com.docker.msnotification.dto.FailureNotificationEvent;
import com.docker.msnotification.dto.SuccessNotificationEvent;
import com.docker.msnotification.model.NotificationModel;
import com.docker.msnotification.model.NotificationType;
import com.docker.msnotification.model.entity.Notification;

@Mapper(componentModel = "spring")
public interface NotificationMapper {

    NotificationModel toModel(SuccessNotificationEvent event, NotificationType type);

    NotificationModel toModel(FailureNotificationEvent event, NotificationType type);

    Notification toEntity(NotificationModel model);
}
