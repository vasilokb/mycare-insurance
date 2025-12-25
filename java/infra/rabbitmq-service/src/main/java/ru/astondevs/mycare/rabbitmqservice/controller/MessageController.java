package ru.astondevs.mycare.rabbitmqservice.controller;

import static ru.astondevs.mycare.rabbitmqservice.util.RabbitMqConst.ACK_QUEUE_NAME;
import static ru.astondevs.mycare.rabbitmqservice.util.RabbitMqConst.DEFAULT_FANOUT_EXCHANGE;
import static ru.astondevs.mycare.rabbitmqservice.util.RabbitMqConst.DEFAULT_QUEUE_NAME;
import static ru.astondevs.mycare.rabbitmqservice.util.RabbitMqConst.DEFAULT_TOPIC_EXCHANGE;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rabbitmq-messages")
@Tag(name = "MessageController", description = "Демонстрация возможностей RabbitMQ "
                                               + "(см. результаты в <a href=\"http://172.17.1.36:8888/\" target=\"blank_\">логах</a>. "
                                               + "UI скорее всего <a href=\"http://172.17.1.36:15672/\">здесь</a> "
                                               + "<br /><b><i>TODO: удалить нафиг после \"боевой\" реализации</i></b>")
@RequiredArgsConstructor
public class MessageController {
    private final RabbitTemplate rabbitTemplate;
    private final AmqpTemplate amqpTemplate;

    @PostMapping("/simple")
    @Operation(description = "Отправка сообщения в очередь")
    public String sendMessage(@RequestParam(defaultValue = "Hellow, world!") String message) {
        rabbitTemplate.convertAndSend(DEFAULT_QUEUE_NAME, message);

        return LocalDateTime.now() + " Message sent: " + message;
    }

    @PostMapping("/ack")
    @Operation(description = "Отправка сообщения с подтверждением (отправь <i>\"reject\"</i>, чтобы "
                             + "сервис отклонил сообщение). Таймаут 7 сек во время"
                             + " \"обработки\", чтобы успеть посмотреть в UI")
    public String sendMessageWithAckRequired(
        @RequestParam(defaultValue = "[do not ]reject") String message) {
        rabbitTemplate.convertAndSend(ACK_QUEUE_NAME, message);

        return LocalDateTime.now() + " Message sent: " + message;
    }

    @PostMapping("/fanout")
    @Operation(description = "Отправка сообщения в fanout-exchange (сразу в несколько очередей)")
    public String sendMessageFanout(
        @RequestParam (defaultValue = "Fanout exchange message") String message) {
       amqpTemplate.convertAndSend(DEFAULT_FANOUT_EXCHANGE,"", message);

       return LocalDateTime.now() + " Message sent: " + message;
    }

    @PostMapping("/topic")
    @Operation(description = "Отправка сообщений в топики. Маски: \"<b>#.foo.#</b>\" "
                             + "(one.foo.two, one.two.foo.three,four), \"<b>bar.*</b>\" (bar.whatever)")
    public String sendMessageTopic(
        @RequestParam(defaultValue = "one.foo.bar") String topic,
        @RequestParam(defaultValue = "Topic exchange message") String message) {
        amqpTemplate.convertAndSend(DEFAULT_TOPIC_EXCHANGE, topic, message);

        return LocalDateTime.now() + " Message sent: " + message;
    }
}
