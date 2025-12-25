package ru.astondevs.mycare.kafka.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;
import ru.astondevs.mycare.kafka.KafkaService;
import ru.astondevs.mycare.dto.UserBlockMessage;
import ru.astondevs.mycare.kafka.properties.KafkaProperties;
import ru.astondevs.mycare.kafka.service.KafkaSender;

@Service
@RequiredArgsConstructor
public class KafkaServiceImpl implements KafkaService {

    private final KafkaSender sender;
    private final KafkaProperties properties;

    /**
     * Отправка сообщения о блокировке пользователя в топик
     * user_block_message.
     *
     * @param dto исходящее Дто
     */
    @Override
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void send(UserBlockMessage dto) {
        String topicName = properties.getProducer().getTopicNames()
            .get("user_block_message");
        sender.sendAsync(topicName, dto);
    }
}
