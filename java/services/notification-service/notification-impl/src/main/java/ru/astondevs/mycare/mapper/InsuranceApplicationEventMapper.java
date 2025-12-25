package ru.astondevs.mycare.mapper;

import java.time.Clock;
import java.time.Instant;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import org.springframework.messaging.MessageHeaders;
import ru.astondevs.mycare.event.insuranceapplication.InsuranceApplicationCreatedEvent;
import ru.astondevs.mycare.event.insuranceapplication.InsuranceApplicationStatusChangedEvent;
import ru.astondevs.mycare.mapper.util.HeaderMapperUtil;
import ru.astondevs.mycare.model.entity.NotificationTask;
import ru.astondevs.mycare.model.enums.TaskStatus;

/**
 * "Чистый" MapStruct-маппер для преобразования
 * DTO событий в доменную сущность {@link NotificationTask}.
 * <p>
 * Вся логика десериализации и получения сырых данных
 * (e.g., {@code payload}) вынесена в
 * {@link ru.astondevs.mycare.consumer.insuranceapplication.InsuranceApplicationEventConsumer}.
 * <p>
 * <b>Архитектурное решение:</b>
 * Использует {@code componentModel = "spring"} и {@code uses = {...}}
 * для инъекции {@link HeaderMapperUtil} (для маппинга заголовков)
 * и {@link Clock} (для установки временных меток).
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Mapper(
    componentModel = "spring",
    uses = {
        HeaderMapperUtil.class,
        Clock.class
    },
    unmappedTargetPolicy = ReportingPolicy.IGNORE,
    imports = {
        Instant.class,
        TaskStatus.class
    }
)
public interface InsuranceApplicationEventMapper {

    /**
     * Маппинг из {@link InsuranceApplicationCreatedEvent} в
     * {@link NotificationTask}.
     * <p>
     * @param event        Десериализованное DTO события.
     * @param rawPayload   Сырая JSON-строка (для аудита
     * в {@code eventPayload}).
     * @param headers      Заголовки Kafka (для аудита
     * в {@code headers}).
     * @param clock        Инжектированный бин {@link Clock}
     * (переданный из консьюмера)
     * для установки временных меток.
     * @return {@link NotificationTask}, готовый к сохранению.
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "originalEventId", source = "event.eventId")
    @Mapping(target = "eventType", source = "event.eventType")
    @Mapping(target = "clientId", source = "event.clientId")
    @Mapping(target = "aggregateId", source = "event.aggregateId")
    @Mapping(target = "aggregateType", expression = "java(event.aggregateType())")
    @Mapping(target = "eventPayload", source = "rawPayload")
    @Mapping(target = "headers", source = "headers", qualifiedByName = "headersToJson")
    @Mapping(target = "taskStatus", expression = "java(TaskStatus.PENDING)")
    @Mapping(target = "retryCount", constant = "0")
    @Mapping(target = "nextRetryAt", expression = "java(clock.instant())")
    NotificationTask toTask(
        InsuranceApplicationCreatedEvent event,
        String rawPayload,
        MessageHeaders headers,
        Clock clock
    );

    /**
     * Маппинг из {@link InsuranceApplicationStatusChangedEvent}
     * в {@link NotificationTask}.
     *
     * @param event        Десериализованное DTO события.
     * @param rawPayload   Сырая JSON-строка (для аудита).
     * @param headers      Заголовки Kafka (для аудита).
     * @param clock        Инжектированный бин {@link Clock}
     * (переданный из консьюмера)
     * для установки временных меток.
     * @return {@link NotificationTask}, готовый к сохранению.
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "originalEventId", source = "event.eventId")
    @Mapping(target = "eventType", source = "event.eventType")
    @Mapping(target = "clientId", source = "event.clientId")
    @Mapping(target = "aggregateId", source = "event.aggregateId")
    @Mapping(target = "aggregateType", expression = "java(event.aggregateType())")
    @Mapping(target = "eventPayload", source = "rawPayload")
    @Mapping(target = "headers", source = "headers", qualifiedByName = "headersToJson")
    @Mapping(target = "taskStatus", expression = "java(TaskStatus.PENDING)")
    @Mapping(target = "retryCount", constant = "0")
    @Mapping(target = "nextRetryAt", expression = "java(clock.instant())")
    NotificationTask toTask(
        InsuranceApplicationStatusChangedEvent event,
        String rawPayload,
        MessageHeaders headers,
        Clock clock
    );
}
