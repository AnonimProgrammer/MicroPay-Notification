package com.micropay.notification.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MessagingConfiguration {

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public TopicExchange notificationExchange() {
        return new TopicExchange(RabbitConstants.NOTIFICATION_EXCHANGE, true, false);
    }

    @Bean
    public Queue notificationSuccessQueue() {
        return new Queue(RabbitConstants.NOTIFICATION_SUCCESS_QUEUE, true);
    }
    @Bean
    public Queue notificationFailureQueue() {
        return new Queue(RabbitConstants.NOTIFICATION_FAILURE_QUEUE, true);
    }

    @Bean
    public Binding notificationSuccessBinding() {
        return BindingBuilder
                .bind(notificationSuccessQueue())
                .to(notificationExchange())
                .with(RabbitConstants.NOTIFICATION_SUCCESS_ROUTING_KEY);
    }
    @Bean
    public Binding notificationFailureBinding() {
        return BindingBuilder
                .bind(notificationFailureQueue())
                .to(notificationExchange())
                .with(RabbitConstants.NOTIFICATION_FAILURE_ROUTING_KEY);
    }

}
