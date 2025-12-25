package ru.astondevs.mycare.rabbitmqservice.config;

import static ru.astondevs.mycare.rabbitmqservice.util.RabbitMqConst.DEFAULT_FANOUT_EXCHANGE;
import static ru.astondevs.mycare.rabbitmqservice.util.RabbitMqConst.FANOUT_QUEUE_ONE;
import static ru.astondevs.mycare.rabbitmqservice.util.RabbitMqConst.FANOUT_QUEUE_TWO;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.FanoutExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfigFanout {
    //fanout exchange
    @Bean
    public FanoutExchange defaultFanoutExchange() {
        return new FanoutExchange(DEFAULT_FANOUT_EXCHANGE);
    }
    @Bean
    public Queue foQueueOne(){
        return new Queue(FANOUT_QUEUE_ONE);
    }
    @Bean
    public Queue foQueueTwo(){
        return new Queue(FANOUT_QUEUE_TWO);
    }
    @Bean
    public Binding foBindingOne(Queue foQueueOne, FanoutExchange fanoutExchange) {
        return BindingBuilder.bind(foQueueOne).to(fanoutExchange);
    }
    @Bean
    public Binding foBindingTwo(Queue foQueueTwo, FanoutExchange fanoutExchange) {
        return BindingBuilder.bind(foQueueTwo).to(fanoutExchange);
    }
}
