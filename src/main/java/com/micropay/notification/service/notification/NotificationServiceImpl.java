package com.micropay.notification.service.notification;

import com.micropay.notification.mapper.NotificationMapper;
import com.micropay.notification.model.NotificationModel;
import com.micropay.notification.model.entity.Notification;
import com.micropay.notification.repo.NotificationRepository;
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
