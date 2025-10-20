package com.micropay.notification.service.messaging;

import java.util.UUID;

public interface InboxService {

    void checkInbox(UUID eventId);
}
