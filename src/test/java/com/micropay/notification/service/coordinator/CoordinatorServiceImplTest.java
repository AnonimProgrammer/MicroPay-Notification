package com.micropay.notification.service.coordinator;

import com.micropay.notification.dto.FailureNotificationEvent;
import com.micropay.notification.dto.SuccessNotificationEvent;
import com.micropay.notification.mapper.NotificationMapper;
import com.micropay.notification.model.NotificationModel;
import com.micropay.notification.model.NotificationType;
import com.micropay.notification.service.notification.NotificationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import static org.mockito.Mockito.*;

class CoordinatorServiceImplTest {

    @Mock
    private NotificationService notificationService;

    @Mock
    private NotificationMapper mapper;

    @InjectMocks
    private CoordinatorServiceImpl coordinatorService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldHandleSuccessNotificationEvent() {
        SuccessNotificationEvent event = mock(SuccessNotificationEvent.class);
        NotificationModel model = new NotificationModel();
        when(mapper.toModel(event, NotificationType.SUCCEEDED_TRANSACTION)).thenReturn(model);

        coordinatorService.handleSuccessNotificationEvent(event);

        verify(mapper, times(1)).toModel(event, NotificationType.SUCCEEDED_TRANSACTION);
        verify(notificationService, times(1)).createNotification(model);
    }

    @Test
    void shouldHandleFailureNotificationEvent() {
        FailureNotificationEvent event = mock(FailureNotificationEvent.class);
        NotificationModel model = new NotificationModel();
        when(mapper.toModel(event, NotificationType.FAILED_TRANSACTION)).thenReturn(model);

        coordinatorService.handleFailureNotificationEvent(event);

        verify(mapper, times(1)).toModel(event, NotificationType.FAILED_TRANSACTION);
        verify(notificationService, times(1)).createNotification(model);
    }
}
