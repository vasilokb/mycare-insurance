package ru.astondevs.mycare.event;


import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import java.time.Instant;
import java.util.UUID;

/**
 * Контракт для всех доменных событий, отправляемых через outbox.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "eventType"
)
@JsonSubTypes({
        @JsonSubTypes.Type(
                value = ClientCreatedEvent.class,
                name = "ClientCreated"
        )
})
public interface DomainEvent {

    /**
     * Уникальный идентификатор события.
     */
    UUID eventId();

    /**
     * Временная метка возникновения события.
     */
    Instant occurredOn();
}
