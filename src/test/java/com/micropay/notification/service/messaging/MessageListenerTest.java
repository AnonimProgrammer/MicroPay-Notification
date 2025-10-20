package com.micropay.notification.service.messaging;

import com.micropay.notification.dto.FailureNotificationEvent;
import com.micropay.notification.dto.SuccessNotificationEvent;
import com.micropay.notification.service.coordinator.CoordinatorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import static org.mockito.Mockito.*;

class MessageListenerTest {

    @Mock
    private CoordinatorService coordinatorService;

    @Mock
    private InboxService inboxService;

    @InjectMocks
    private MessageListener messageListener;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldHandleSuccessNotificationEvent_WhenInboxCheckPasses() {
        SuccessNotificationEvent event = mock(SuccessNotificationEvent.class);

        messageListener.listenToSuccessNotificationEvent(event);

        verify(inboxService, times(1)).checkInbox(event.eventId());
        verify(coordinatorService, times(1)).handleSuccessNotificationEvent(event);
    }

    @Test
    void shouldNotHandleSuccessNotificationEvent_WhenInboxCheckFails() {
        SuccessNotificationEvent event = mock(SuccessNotificationEvent.class);
        doThrow(new RuntimeException("Duplicate event")).when(inboxService).checkInbox(any());

        messageListener.listenToSuccessNotificationEvent(event);

        verify(inboxService, times(1)).checkInbox(event.eventId());
        verify(coordinatorService, never()).handleSuccessNotificationEvent(any());
    }

    @Test
    void shouldHandleFailureNotificationEvent_WhenInboxCheckPasses() {
        FailureNotificationEvent event = mock(FailureNotificationEvent.class);

        messageListener.listenToFailureNotificationEvent(event);

        verify(inboxService, times(1)).checkInbox(event.eventId());
        verify(coordinatorService, times(1)).handleFailureNotificationEvent(event);
    }

    @Test
    void shouldNotHandleFailureNotificationEvent_WhenInboxCheckFails() {
        FailureNotificationEvent event = mock(FailureNotificationEvent.class);
        doThrow(new RuntimeException("Duplicate event")).when(inboxService).checkInbox(any());

        messageListener.listenToFailureNotificationEvent(event);

        verify(inboxService, times(1)).checkInbox(event.eventId());
        verify(coordinatorService, never()).handleFailureNotificationEvent(any());
    }
}
