package com.micropay.notification.service.messaging;

import com.micropay.notification.config.RabbitConstants;
import com.micropay.notification.dto.FailureNotificationEvent;
import com.micropay.notification.dto.SuccessNotificationEvent;
import com.micropay.notification.service.coordinator.CoordinatorService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class MessageListener {

    private final CoordinatorService coordinatorService;
    private final InboxService inboxService;

    @RabbitListener(queues = RabbitConstants.NOTIFICATION_SUCCESS_QUEUE)
    public void listenToSuccessNotificationEvent(SuccessNotificationEvent event) {
        log.info("Listening to SuccessNotificationEvent: {}", event);

        try {
            inboxService.checkInbox(event.eventId());
        } catch (Exception exception) { return; }
        coordinatorService.handleSuccessNotificationEvent(event);
    }

    @RabbitListener(queues = RabbitConstants.NOTIFICATION_FAILURE_QUEUE)
    public void listenToFailureNotificationEvent(FailureNotificationEvent event) {
        log.info("Listening to FailureNotificationEvent: {}", event);

        try {
            inboxService.checkInbox(event.eventId());
        } catch (Exception exception) { return; }
        coordinatorService.handleFailureNotificationEvent(event);
    }
}
