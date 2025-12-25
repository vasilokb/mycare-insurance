package ru.astondevs.mycare.kafka.impl;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;
import ru.astondevs.mycare.kafka.KafkaService;
import ru.astondevs.mycare.kafka.dto.ClientBlockMessage;
import ru.astondevs.mycare.kafka.service.KafkaSender;
import ru.astondevs.mycare.kafkastarter.properties.KafkaStarterProperties;
import ru.astondevs.mycare.service.impl.SecurityServiceImpl;
import ru.astondevs.mycare.service.topic.TopicService;


/**
 * Реализация {@link KafkaService} для отправки сообщений в Kafka.
 * <p>
 * Использует {@link TopicService} для получения имен топиков из конфигурации
 * {@link KafkaStarterProperties} (единообразно с {@link SecurityServiceImpl}).
 *
 */
@Service
@RequiredArgsConstructor
public class KafkaServiceImpl implements KafkaService {

    /**
     * Сервис для поиска и валидации имен топиков Kafka.
     */
    private final TopicService topicService;

    /**
     * Конфигурационные свойства Kafka-стартера
     * (для доступа к списку топиков).
     */
    private final KafkaStarterProperties kafkaProperties;

    private final KafkaSender sender;

    /**
     * Используется для fail-fast валидации через {@link TopicService}.
     */
    @Value("${mycare.kafka.producer.topic-names.user_block_message}")
    private String expectedBlockMessageTopicName;

    /**
     * Имя топика Kafka для сообщений о блокировке пользователя.
     * Инициализируется в {@link #initTopics()}.
     */
    private String topicBlockMessage;

    /**
     * Выполняет валидацию и инициализацию имен топиков
     * Kafka сразу после внедрения всех зависимостей.
     * <p>
     * Гарантирует, что сервис не запустится,
     * если требуемые топики не сконфигурированы
     * в {@link KafkaStarterProperties} (Fail-fast).
     *
     */
    @PostConstruct
    protected void initTopics() {
        this.topicBlockMessage =
                topicService.findTopicNameOrFail(
                        kafkaProperties,
                        expectedBlockMessageTopicName
                );
    }

    /**
     * Отправка сообщения о блокировке пользователя в топик
     * client-to-notification-block-message.
     *
     * @param dto исходящее DTO
     */
    @Override
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void send(ClientBlockMessage dto) {
        sender.sendAsync(topicBlockMessage, dto);
    }
}
