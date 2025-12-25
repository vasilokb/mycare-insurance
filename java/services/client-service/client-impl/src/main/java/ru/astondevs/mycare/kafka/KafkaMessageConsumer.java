package ru.astondevs.mycare.kafka;


import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.kafka.dto.KafkaBlockClientDto;
import ru.astondevs.mycare.service.ClientService;


/**
 * Kafka consumer, обрабатывающий сообщения о блокировке/разблокировке пользователей. Прослушивает
 * указанный топик и делегирует обработку сервису {@link ClientService}.
 *
 * @author Ruslan Radevich
 */

@Component
@RequiredArgsConstructor
public class KafkaMessageConsumer {

    private final ClientService userService;

    /**
     * Метод, вызываемый при получении Kafka-сообщения из топика блокировок. Использует данные из
     * {@link KafkaBlockClientDto} для изменения статуса блокировки пользователя.
     *
     * @param message объект, содержащий userId, блокирующий статус и период блокировки
     */
    @KafkaListener(
        topics = "${mycare.kafka.consumer.topic-names.block}",
        groupId = "${spring.kafka.consumer.group-id}"
    )
    public void listen(@Payload KafkaBlockClientDto message) {
        userService.blockClient(String.valueOf(message.userId()), false);
    }

}
