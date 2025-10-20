package com.micropay.notification.service.notification;

import com.micropay.notification.mapper.NotificationMapper;
import com.micropay.notification.model.NotificationModel;
import com.micropay.notification.model.entity.Notification;
import com.micropay.notification.repo.NotificationRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NotificationServiceImplTest {

    @Mock
    private NotificationRepository notificationRepository;

    @Mock
    private NotificationMapper mapper;

    @InjectMocks
    private NotificationServiceImpl notificationService;

    @Test
    void shouldCreateNotification() {
        NotificationModel model = new NotificationModel();
        Notification entity = new Notification();
        when(mapper.toEntity(model)).thenReturn(entity);

        notificationService.createNotification(model);

        verify(mapper, times(1)).toEntity(model);
        verify(notificationRepository, times(1)).save(entity);
    }
}
