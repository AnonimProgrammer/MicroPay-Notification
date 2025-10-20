package com.micropay.notification.mapper;

import com.micropay.notification.dto.FailureNotificationEvent;
import com.micropay.notification.dto.SuccessNotificationEvent;
import com.micropay.notification.model.NotificationModel;
import com.micropay.notification.model.NotificationType;
import com.micropay.notification.model.entity.Notification;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class NotificationMapperTest {

    private NotificationMapper mapper;
    private final static UUID EVENT_ID = UUID.randomUUID();

    @BeforeEach
    void setUp() {
        mapper = new NotificationMapperImpl();
    }

    @Test
    void shouldMapSuccessNotificationEventToModel() {
        SuccessNotificationEvent event = new SuccessNotificationEvent(
                EVENT_ID, 1L, "TOP_UP", "Operation succeeded."
        );
        NotificationType type = NotificationType.SUCCEEDED_TRANSACTION;

        NotificationModel model = mapper.toModel(event, type);

        assertNotNull(model);
        assertEquals(1L, model.getWalletId());
        assertEquals("TOP_UP", model.getTitle());
        assertEquals("Operation succeeded.", model.getContent());
        assertEquals(NotificationType.SUCCEEDED_TRANSACTION, model.getType());
    }

    @Test
    void shouldMapFailureNotificationEventToModel() {
        FailureNotificationEvent event = new FailureNotificationEvent(
                EVENT_ID, 1L, "FAILURE", "Operation failed."
        );
        NotificationType type = NotificationType.FAILED_TRANSACTION;

        NotificationModel model = mapper.toModel(event, type);

        assertNotNull(model);
        assertEquals(1L, model.getWalletId());
        assertEquals("FAILURE", model.getTitle());
        assertEquals("Operation failed.", model.getContent());
        assertEquals(NotificationType.FAILED_TRANSACTION, model.getType());
    }

    @Test
    void shouldMapModelToEntity() {
        NotificationModel model = new NotificationModel();
        model.setWalletId(1L);
        model.setTitle("Entity Title");
        model.setContent("Entity Content");
        model.setType(NotificationType.SUCCEEDED_TRANSACTION);

        Notification entity = mapper.toEntity(model);

        assertNotNull(entity);
        assertEquals(model.getWalletId(), entity.getWalletId());
        assertEquals(model.getTitle(), entity.getTitle());
        assertEquals(model.getContent(), entity.getContent());
        assertEquals(model.getType(), entity.getType());
    }

    @Test
    void shouldReturnNull_WhenInputIsNull() {
        assertNull(mapper.toModel((SuccessNotificationEvent) null, null));
        assertNull(mapper.toModel((FailureNotificationEvent) null, null));
        assertNull(mapper.toEntity(null));
    }
}
