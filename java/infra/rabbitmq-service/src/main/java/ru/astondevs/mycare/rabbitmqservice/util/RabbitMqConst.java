package ru.astondevs.mycare.rabbitmqservice.util;

public class RabbitMqConst {
    public final static String DEFAULT_QUEUE_NAME = "default.queue";
    public final static String ACK_QUEUE_NAME = "ack.queue";
    public final static String DEFAULT_FANOUT_EXCHANGE = "default-fanout-exchange";
    public final static String FANOUT_QUEUE_ONE = "fo.queue.one";
    public final static String FANOUT_QUEUE_TWO = "fo.queue.two";
    public final static String DEFAULT_TOPIC_EXCHANGE = "default-topic-exchange";
    public final static String TOPIC_QUEUE_ONE = "topic.queue.foo";
    public final static String TOPIC_QUEUE_TWO = "topic.queue.bar";
}
