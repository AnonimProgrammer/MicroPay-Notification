package com.docker.msnotification.service.impl;

import com.docker.msnotification.mapper.NotificationMapper;
import com.docker.msnotification.model.NotificationModel;
import com.docker.msnotification.model.entity.Notification;
import com.docker.msnotification.repo.NotificationRepository;
import com.docker.msnotification.service.NotificationService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final NotificationMapper mapper;

    @Override
    @Transactional
    public void createNotification(NotificationModel notificationModel) {
        Notification notification = mapper.toEntity(notificationModel);

        notificationRepository.save(notification);
    }

}
