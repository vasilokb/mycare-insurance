package ru.astondevs.mycare.event;


import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.time.Instant;
import java.util.UUID;
import ru.astondevs.mycare.event.employee.EmployeeCreatedEvent;

/**
 * Интерфейс-контракт, описывающий доменное событие.
 * <p>
 * Все DTO событий должны реализовывать этот интерфейс.
 * <p>
 * Аннотации Jackson {@link JsonTypeInfo} и {@link JsonSubTypes} обеспечивают
 * полиморфную сериализацию/десериализацию для всех событий.
 * Это позволяет `OutboxService` обрабатывать `DomainEvent`
 * без знания о конкретной реализации.
 *
 * @author Ivan Sakharov
 * @since 11/29/2025
 */
@JsonTypeInfo(
    use = JsonTypeInfo.Id.NAME,
    include = JsonTypeInfo.As.PROPERTY,
    property = "eventType"
)
@JsonSubTypes({
    @JsonSubTypes.Type(
        value = EmployeeCreatedEvent.class,
        name = "EmployeeCreatedEvent"),
/*    @JsonSubTypes.Type(
        value = EmployeeChangedEvent.class,
        name = "EmployeeChangedEvent")*/
})
public interface DomainEvent {

    /**
     * Возвращает уникальный идентификатор события.
     * <p>
     * Используется для трассировки и обеспечения идемпотентности на стороне консьюмера.
     *
     * @return Уникальный идентификатор события (UUID).
     */
    UUID eventId();

    /**
     * Возвращает временную метку (в UTC), когда событие произошло.
     * <p>
     * Фиксирует точное время бизнес-факта и используется
     * для соблюдения порядка обработки.
     *
     * @return Временная метка ({@link Instant}).
     */
    Instant occurredOn();
}
