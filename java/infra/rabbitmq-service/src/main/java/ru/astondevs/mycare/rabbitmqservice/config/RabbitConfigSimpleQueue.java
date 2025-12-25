package ru.astondevs.mycare.rabbitmqservice.config;

import static ru.astondevs.mycare.rabbitmqservice.util.RabbitMqConst.DEFAULT_QUEUE_NAME;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfigSimpleQueue {
    //simple message routing
    @Bean
    public Queue defaultQueue() {
        return new Queue(DEFAULT_QUEUE_NAME);
    }
}
