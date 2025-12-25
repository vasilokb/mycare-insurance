package ru.astondevs.mycare.util.dto.request;

import java.util.UUID;
import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.model.entity.OutboxEvent;

@UtilityClass
public class OutboxEventDtoUtil {

    public static OutboxEvent getOutboxEvent(UUID blockId, String blockCreatedEvent) {
        return OutboxEvent.builder()
            .id(UUID.randomUUID())
            .aggregateId(blockId)
            .eventType(blockCreatedEvent)
            .eventPayload("{...}")
            .processed(false)
            .build();
    }

}
