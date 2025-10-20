package com.micropay.notification.config;

public class RabbitConstants {

    public static final String NOTIFICATION_EXCHANGE = "notification.event";
    public static final String NOTIFICATION_SUCCESS_QUEUE = "notification.success.queue";
    public static final String NOTIFICATION_FAILURE_QUEUE = "notification.failure.queue";

    public static final String NOTIFICATION_SUCCESS_ROUTING_KEY = "notification.success";
    public static final String NOTIFICATION_FAILURE_ROUTING_KEY = "notification.failure";

}
