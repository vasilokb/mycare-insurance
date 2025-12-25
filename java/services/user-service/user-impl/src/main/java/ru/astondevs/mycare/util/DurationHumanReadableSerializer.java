package ru.astondevs.mycare.util;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.io.IOException;
import java.time.Duration;

/**
 * Сериализатор для {@link Duration}, преобразующий его в человекочитаемый формат.
 * <p>
 * Пример: {@code Duration.ofSeconds(3661)} будет сериализован как {@code "1 ч 1 мин 1 сек"}.
 * <p>
 * Если значение {@code null} или отрицательное, будет сериализовано как {@code "expired"}.
 *
 * <p>Используется для улучшения читаемости TTL и других временных интервалов
 * при сериализации DTO в JSON, особенно в REST API и UI-ответах.
 *
 * @author Ruslan Radevich
 */

public class DurationHumanReadableSerializer extends JsonSerializer<Duration> {

    public void serialize(Duration value, JsonGenerator gen, SerializerProvider serializers)
        throws IOException {
        if (value == null || value.isNegative()) {
            gen.writeString("expired");
        } else {
            long hours = value.toHours();
            long minutes = value.toMinutesPart();
            long seconds = value.toSecondsPart();
            gen.writeString(String.format("%d ч %d мин %d сек", hours, minutes, seconds));
        }
    }
}
