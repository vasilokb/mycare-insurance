package ru.astondevs.mycare.service.impl;

import static ru.astondevs.mycare.util.constants.ConstantsUtil.EXCEPTION_MESSAGE_PATTERN;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.text.MessageFormat;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.astondevs.mycare.exception.SerializationException;
import ru.astondevs.mycare.kafka.dto.KafkaMessageDto;
import ru.astondevs.mycare.model.entity.Outbox;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.model.enums.Status;
import ru.astondevs.mycare.repository.OutboxRepository;
import ru.astondevs.mycare.service.OutboxService;
import ru.astondevs.mycare.util.constants.ExceptionMessage;

/**
 * Реализация сервиса для {@linkplain Outbox} - событий.
 * <p>
 * Отвечает за сохранение событий в таблицу Outbox. События фиксируются в рамках бизнес-транзакций,
 * после чего будут обработаны и отправлены внешним процессором.
 *
 * @author Pavel Bakanov
 */
@Service
@RequiredArgsConstructor
public class OutboxServiceImpl implements OutboxService {

    private final OutboxRepository outboxRepository;
    private final ObjectMapper objectMapper;

    /**
     * Сохраняет событие в таблицу Outbox.
     * <p>
     * DTO-сообщение конвертируется в JSON перед сохранением.
     *
     * @param payLoad DTO-сообщение для Kafka, реализующее {@link KafkaMessageDto}
     * @throws SerializationException в случае ошибки сериализации DTO в JSON
     */
    @Override
    @Transactional
    public void saveEvent(KafkaMessageDto payLoad, InsuranceStatus insuranceStatus) {
        try {
            String payloadJson = objectMapper.writeValueAsString(payLoad);

            Outbox outbox = new Outbox();
            outbox.setLoadMessage(payloadJson); // сохраняем JSON
            outbox.setCreationDate(LocalDateTime.now());
            outbox.setInsuranceStatus(insuranceStatus);
            outbox.setStatus(Status.PENDING); // сообщение ожидает отправки
            outbox.setLastAttempt(null); // пока ещё не было попыток отправки

            outboxRepository.save(outbox);

        } catch (JsonProcessingException e) {
            throw new SerializationException(
                MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                    ExceptionMessage.SERIALIZATION_FAILED,
                    payLoad.key()));
        }
    }
}
