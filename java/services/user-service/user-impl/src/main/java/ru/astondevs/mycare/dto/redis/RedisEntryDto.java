package ru.astondevs.mycare.dto.redis;


import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.time.Duration;
import lombok.Builder;
import ru.astondevs.mycare.util.DurationHumanReadableSerializer;

@Builder
public record RedisEntryDto(
    String key,
    String value,

    @JsonSerialize(using = DurationHumanReadableSerializer.class)
    Duration ttlSeconds) {


}
