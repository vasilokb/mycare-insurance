package ru.astondevs.mycare.kafka;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;
import ru.astondevs.mycare.kafka.dto.ClaimStatusChangedEvent;
import ru.astondevs.mycare.kafka.properties.KafkaProperties;
import ru.astondevs.mycare.kafka.service.KafkaSender;

/**
 * Сервис для работы с Кафкой.
 *
 * @author Mikhail Snikhovskii
 */
@Service
@RequiredArgsConstructor
public class KafkaServiceImpl implements KafkaService {

    private final KafkaSender sender;
    private final KafkaProperties properties;

    /**
     * Отправка сообщения об изменении статуса заявки на получение страховой выплаты в топик
     * claim_status_changed.
     *
     * @param dto исходящее Дто
     */
    @Override
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void send(ClaimStatusChangedEvent dto) {
        String topicName = properties.getProducer().getTopicNames()
            .get("claim_status_changed");
        sender.sendAsync(topicName, dto);
    }
}
