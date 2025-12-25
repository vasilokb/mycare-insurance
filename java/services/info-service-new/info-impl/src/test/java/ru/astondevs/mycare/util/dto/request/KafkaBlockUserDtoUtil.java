package ru.astondevs.mycare.util.dto.request;

import java.time.LocalDateTime;
import java.util.UUID;
import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.KafkaBlockUserDto;

@UtilityClass
public class KafkaBlockUserDtoUtil {

    public static KafkaBlockUserDto getKafkaBlockUserDto() {
        return KafkaBlockUserDto.builder()
            .key("user-block-key")
            .payload("payload")
            .blockingPeriod("1d")
            .operationDateTime(LocalDateTime.now())
            .userId(UUID.randomUUID())
            .blockStatus("BLOCKED")
            .build();
    }

}
