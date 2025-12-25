package ru.astondevs.mycare.dto;

import java.util.UUID;
import ru.astondevs.mycare.kafka.dto.KafkaMessageDto;

public record KafkaUpdateVacancyDto(
    String key,
    String payload,
    UUID vacancyId
) implements KafkaMessageDto {

    @Override
    public String key() {
        return key;
    }

}
