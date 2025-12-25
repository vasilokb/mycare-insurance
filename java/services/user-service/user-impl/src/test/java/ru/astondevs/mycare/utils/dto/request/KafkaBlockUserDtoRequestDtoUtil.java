package ru.astondevs.mycare.utils.dto.request;

import java.time.LocalDateTime;
import java.util.UUID;
import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.KafkaBlockUserDto;
import ru.astondevs.mycare.model.enums.BlockStatus;
import ru.astondevs.mycare.model.enums.BlockingPeriod;

@UtilityClass
public class KafkaBlockUserDtoRequestDtoUtil {

    public static KafkaBlockUserDto getKafkaBlockUserDto(UUID userId) {
        return KafkaBlockUserDto.builder()
            .key("test-key")
            .payload("block user")
            .blockingPeriod(BlockingPeriod.MONTH)
            .operationDateTime(LocalDateTime.now())
            .userId(userId)
            .blockStatus(BlockStatus.BLOCK)
            .build();
    }
}
