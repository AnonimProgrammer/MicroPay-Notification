package com.docker.msnotification.messaging;

import com.docker.msnotification.config.RabbitConstants;
import com.docker.msnotification.dto.FailureNotificationEvent;
import com.docker.msnotification.dto.SuccessNotificationEvent;
import com.docker.msnotification.service.MessagingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class MessageListener {

    private final MessagingService messagingService;
    private final Logger logger = LoggerFactory.getLogger(MessageListener.class);

    public MessageListener(MessagingService messagingService) {
        this.messagingService = messagingService;
    }

    @RabbitListener(queues = RabbitConstants.NOTIFICATION_SUCCESS_QUEUE)
    public void listenToSuccessNotificationEvent(SuccessNotificationEvent successNotificationEvent) {
        logger.info("[MessageListener] - Listening to SuccessNotificationEvent: {}", successNotificationEvent);
        messagingService.handleSuccessNotificationEvent(successNotificationEvent);
    }

    @RabbitListener(queues = RabbitConstants.NOTIFICATION_FAILURE_QUEUE)
    public void listenToFailureNotificationEvent(FailureNotificationEvent failureNotificationEvent) {
        logger.info("[MessageListener] - Listening to FailureNotificationEvent: {}", failureNotificationEvent);
        messagingService.handleFailureNotificationEvent(failureNotificationEvent);
    }
}
