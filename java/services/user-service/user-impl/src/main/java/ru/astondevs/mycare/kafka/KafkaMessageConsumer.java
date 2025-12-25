package ru.astondevs.mycare.kafka;


import java.time.Duration;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.dto.KafkaBlockUserDto;
import ru.astondevs.mycare.exception.UserNotFoundException;
import ru.astondevs.mycare.model.entity.User;
import ru.astondevs.mycare.repository.UserRepository;
import ru.astondevs.mycare.service.UserService;
import ru.astondevs.mycare.starterexceptionhandler.exception.ApplicationException;
import ru.astondevs.mycare.util.ConstantsUtil;

/**
 * Kafka consumer, обрабатывающий события блокировки и разблокировки пользователей.
 * <p>
 * Слушает Kafka-топик, указанный в конфигурации, и обрабатывает входящие сообщения типа
 * {@link KafkaBlockUserDto}. Для предотвращения повторной обработки используется Redis с
 * TTL-базированной дедупликацией.
 * </p>
 *
 * <p><b>Механизм дедупликации:</b></p>
 * <ul>
 *   <li>Каждое сообщение Kafka имеет уникальный ключ.</li>
 *   <li>Перед обработкой проверяется наличие ключа в Redis.</li>
 *   <li>Если ключ уже существует — сообщение считается дубликатом и игнорируется.</li>
 *   <li>Если ключ отсутствует — он записывается в Redis с TTL 10 минут и сообщение обрабатывается.</li>
 * </ul>
 *
 * <p><b>Типовые ошибки:</b></p>
 * <ul>
 *   <li>{@code ApplicationException} с кодом 404 — если пользователь не найден в базе.</li>
 * </ul>
 *
 * @author Ruslan Radevich
 */

@Slf4j
@Component
@RequiredArgsConstructor
public class KafkaMessageConsumer {

    /**
     * Время жизни ключа дедупликации в Redis.
     */
    private static final Duration DEDUP_TTL = Duration.ofMinutes(10);


    private final UserService userService;
    private final StringRedisTemplate redis;
    private final UserRepository userRepository;


    /**
     * Kafka listener, обрабатывающий события блокировки/разблокировки пользователей.
     *
     * @param message десериализованное сообщение Kafka с информацией о блокировке
     * @param key     уникальный ключ Kafka-сообщения, используется для дедупликации
     */

    @KafkaListener(
        topics = "${mycare.kafka.consumer.topic-names.block}",
        groupId = "${spring.kafka.consumer.group-id}"
    )
    public void listen(@Payload KafkaBlockUserDto message,
        @Header(KafkaHeaders.RECEIVED_KEY) String key) {

        String redisKey = "dedup:block:" + key;

        Boolean alreadyProcessed = redis.hasKey(redisKey);
        if (Boolean.TRUE.equals(alreadyProcessed)) {
            log.warn("Duplicate Kafka key detected: {}", key);
            return;
        }

        Boolean success = redis.opsForValue().setIfAbsent(redisKey, "1", DEDUP_TTL);
        if (Boolean.FALSE.equals(success)) {
            log.warn("Kafka key already processed recently: {}", key);
            return;
        }

        User user = userRepository.findById(message.userId())
            .orElseThrow(
                () -> new UserNotFoundException(ConstantsUtil.NOT_FOUND_USER));
        userService.handleBlockStatusChangeByUserId(
            message.userId(),
            message.blockStatus(),
            message.blockingPeriod(),
            user
        );

        log.info(" Kafka block event processed: {}", key);
    }
}
