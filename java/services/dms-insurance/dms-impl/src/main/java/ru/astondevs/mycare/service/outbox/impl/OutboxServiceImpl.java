package ru.astondevs.mycare.service.outbox.impl;

import static net.logstash.logback.argument.StructuredArguments.keyValue;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.micrometer.tracing.Baggage;
import io.micrometer.tracing.Span;
import io.micrometer.tracing.Tracer;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import ru.astondevs.mycare.event.DomainEvent;
import ru.astondevs.mycare.exception.kafka.EventSerializationException;
import ru.astondevs.mycare.models.entity.OutboxEvent;
import ru.astondevs.mycare.models.enums.OutboxStatus;
import ru.astondevs.mycare.repository.OutboxRepository;
import ru.astondevs.mycare.service.outbox.OutboxService;

/**
 * Реализация {@link OutboxService}.
 * <p>
 * Обеспечивает транзакционное сохранение любых {@link DomainEvent} в виде
 * {@link OutboxEvent} для последующей асинхронной отправки через Debezium.
 * <p>
 * Также отвечает за ручной проброс контекста трассировки ({@link Tracer})
 * в поле `headers` для сквозного мониторинга (Zipkin, Kibana).
 *
 * @author Ivan Sergienko
 * @version 1.2
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class OutboxServiceImpl implements OutboxService {

    /**
     * Репозиторий для прямого доступа к таблице `outbox`.
     */
    private final OutboxRepository outboxRepository;

    /**
     * Jackson-маппер для сериализации DTO событий в JSON (payload).
     */
    private final ObjectMapper objectMapper;

    /**
     * Micrometer Tracer для доступа к текущему Span и Baggage (correlation-id).
     * Необходим для ручного проброса трассировки в Outbox.
     */
    private final Tracer tracer;

    /**
     * {@inheritDoc}
     * <p>
     * Этот метод должен вызываться внутри существующей транзакции
     * основного бизнес-метода для обеспечения атомарности.
     * <p>
     * В случае ошибки сериализации JSON выбрасывает {@link EventSerializationException},
     * что приводит к откату транзакции.
     */
    @Transactional(propagation = Propagation.MANDATORY)
    @Override
    public <T extends DomainEvent> void createAndSaveEvent(
        String topic,
        UUID aggregateId,
        String aggregateType,
        T payload) {

        try {
            String payloadJson = objectMapper.writeValueAsString(payload);

            String headersJson = buildTracingHeaders();

            OutboxEvent event = OutboxEvent
                .builder()
                .aggregateId(aggregateId)
                .aggregateType(aggregateType)
                .topic(topic)
                .payload(payloadJson)
                .headers(headersJson)
                .outboxStatus(OutboxStatus.PENDING)
                .build();

            outboxRepository.save(event);

            log.info("Saved PENDING event to outbox",
                keyValue("eventId", payload.eventId()),
                keyValue("topic", topic),
                keyValue("aggregateId", aggregateId)
            );

        } catch (JsonProcessingException e) {
            log.error("CRITICAL: Failed to serialize event. Transaction will be rolled back.",
                keyValue("eventId", payload.eventId()),
                keyValue("aggregateId", aggregateId),
                keyValue("aggregateType", aggregateType),
                keyValue("payloadClass", payload.getClass().getSimpleName()),
                keyValue("errorMessage", e.getMessage())
            );

            throw new EventSerializationException(
                "Event serialization failed. See error log for details.", e
            );
        }
    }

    /**
     * Собирает текущий контекст трассировки (W3C, Baggage)
     * и сериализует его в JSON-строку для Debezium.
     *
     * @return JSON-строка с заголовками или {@code null} в случае ошибки сериализации.
     */
    private String buildTracingHeaders() {
        Map<String, String> tracingHeaders = new HashMap<>();

        Span currentSpan = tracer.currentSpan();
        if (currentSpan != null) {
            tracingHeaders.put("traceparent", currentSpan.context().traceId());
        }

        Baggage correlationId = tracer.getBaggage("correlation-id");
        if (correlationId != null) {
            tracingHeaders.put("correlation-id", correlationId.get());
        }
        Baggage clientId = tracer.getBaggage("client-id");
        if (clientId != null) {
            tracingHeaders.put("client-id", clientId.get());
        }
        Baggage userAgent = tracer.getBaggage("user-agent");
        if (userAgent != null) {
            tracingHeaders.put("user-agent", userAgent.get());
        }
        Baggage ipAddress = tracer.getBaggage("ip-address");
        if (ipAddress != null) {
            tracingHeaders.put("ip-address", ipAddress.get());
        }

        try {
            if (tracingHeaders.isEmpty()) {
                return null;
            }
            return objectMapper.writeValueAsString(tracingHeaders);
        } catch (JsonProcessingException e) {
            log.warn("Failed to serialize tracing headers for Outbox",
                keyValue("error", e.getMessage()), e
            );
            return null;
        }
    }
}
