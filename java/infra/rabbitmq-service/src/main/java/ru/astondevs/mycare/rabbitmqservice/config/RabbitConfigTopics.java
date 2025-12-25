package ru.astondevs.mycare.rabbitmqservice.config;

import static ru.astondevs.mycare.rabbitmqservice.util.RabbitMqConst.DEFAULT_TOPIC_EXCHANGE;
import static ru.astondevs.mycare.rabbitmqservice.util.RabbitMqConst.TOPIC_QUEUE_ONE;
import static ru.astondevs.mycare.rabbitmqservice.util.RabbitMqConst.TOPIC_QUEUE_TWO;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfigTopics {
    //topicExchange
    @Bean
    public TopicExchange defaultTopicExchange() {
        return new TopicExchange(DEFAULT_TOPIC_EXCHANGE);
    }
    @Bean
    public Queue topicQueueOne() {
        return new Queue(TOPIC_QUEUE_ONE);
    }
    @Bean
    public Queue topicQueueTwo() {
        return new Queue(TOPIC_QUEUE_TWO);
    }
    @Bean
    public Binding bindingTopic(Queue topicQueueOne, TopicExchange topicExchange) {
        return BindingBuilder.bind(topicQueueOne).to(topicExchange).with("#.foo.#");
    }
    @Bean Binding bindingTopicTwo(Queue topicQueueTwo, TopicExchange topicExchange) {
        return BindingBuilder.bind(topicQueueTwo).to(topicExchange).with("bar.*");
    }
}
