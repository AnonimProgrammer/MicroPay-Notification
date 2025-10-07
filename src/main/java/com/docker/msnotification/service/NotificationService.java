package com.docker.msnotification.service;

import com.docker.msnotification.model.NotificationModel;

public interface NotificationService {

    void createNotification(NotificationModel notificationModel);

}
