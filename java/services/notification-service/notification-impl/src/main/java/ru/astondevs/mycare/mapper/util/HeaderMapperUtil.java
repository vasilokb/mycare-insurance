package ru.astondevs.mycare.mapper.util;

import static net.logstash.logback.argument.StructuredArguments.keyValue;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.mapstruct.Named;
import org.springframework.messaging.MessageHeaders;
import org.springframework.stereotype.Component;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/**
 * Утилитарный компонент для помощи MapStruct в преобразовании
 * {@link MessageHeaders} в аудируемую JSON-строку.
 * <p>
 * Основная задача — очистить заголовки от "мусора" (e.g., spring_...)
 * и сохранить все бизнес-заголовки (e.g., correlation-id) и технические
 * заголовки Kafka (e.g., kafka_offset), приведя их к String.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Component
@Slf4j
@RequiredArgsConstructor
public class HeaderMapperUtil {

    /**
     * Инжектированный бин ObjectMapper
     * для сериализации очищенной {@link Map} заголовков в JSON-строку.
     */
    private final ObjectMapper objectMapper;

    /**
     * Константа для возврата в случае сбоя сериализации,
     * чтобы не нарушать NOT NULL constraint в БД.
     */
    private static final String EMPTY_JSON = "{}";

    /**
     * Сериализует {@link MessageHeaders} в JSON-строку.
     * <ol>
     * <li>Отфильтровывает технические заголовки Spring (начинающиеся с "spring_").</li>
     * <li>Конвертирует бизнес-заголовки (byte[]) в String (UTF-8).</li>
     * <li>Конвертирует технические заголовки Kafka (Long/Integer/String) в String.</li>
     * <li>В случае сбоя сериализации или null-входа возвращает "{}".</li>
     * </ol>
     *
     * @param headers Заголовки сообщения Kafka (могут быть null).
     * @return JSON-строка (никогда не null).
     */
    @Named("headersToJson")
    public String headersToString(MessageHeaders headers) {
        if (headers == null) {
            return EMPTY_JSON;
        }

        Map<String, String> simpleHeaders = new HashMap<>();

        for (Map.Entry<String, Object> entry : headers.entrySet()) {
            if (entry.getKey() == null || entry.getKey().startsWith("spring_")) {
                continue;
            }

            Object value = entry.getValue();
            if (value == null) {
                continue;
            }

            String valueAsString;
            if (value instanceof byte[] bytes) {
                valueAsString = new String(bytes, StandardCharsets.UTF_8);
            } else {
                valueAsString = String.valueOf(value);
            }

            simpleHeaders.put(entry.getKey(), valueAsString);
        }

        try {
            return objectMapper.writeValueAsString(simpleHeaders);
        } catch (JsonProcessingException e) {
            log.warn("Не удалось сериализовать заголовки Kafka в JSON. Возвращаем пустой json - {}.",
                keyValue("error", e.getMessage()),
                e
            );

            return EMPTY_JSON;
        }
    }
}
