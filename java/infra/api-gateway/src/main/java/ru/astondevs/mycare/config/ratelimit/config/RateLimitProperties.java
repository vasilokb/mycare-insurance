package ru.astondevs.mycare.config.ratelimit.config;

import java.util.Map;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Класс свойств конфигурации ограничения скорости запросов (Rate Limiting). Содержит настройки для
 * управления лимитами запросов к различным сервисам системы. Поддерживает как общую политику по
 * умолчанию, так и специфичные настройки для отдельных сервисов.
 *
 * @author Aleksandr Zuev
 * @since 1.0.0
 */
@Setter
@Getter
@Component
@ConfigurationProperties(prefix = "rate-limiter-settings.rate-limit")
public class RateLimitProperties {

    /**
     * Конфигурация ограничения скорости по умолчанию. Применяется ко всем сервисам, для которых не
     * задана специфичная конфигурация.
     */
    private LimitConfig defaultPolicy;

    /**
     * Карта конфигураций для отдельных сервисов. Ключ - имя сервиса, значение - настройки
     * ограничения скорости.
     */
    private Map<String, LimitConfig> services;

    /**
     * Конфигурация параметров ограничения скорости для сервиса. Использует алгоритм токенного
     * bucket для контроля частоты запросов.
     */
    @Data
    public static class LimitConfig {

        /**
         * Скорость пополнения токенов в bucket (токенов в секунду). Определяет среднюю допустимую
         * частоту запросов.
         */
        private int replenishRate;

        /**
         * Максимальная ёмкость bucket для обработки всплесков нагрузки. Позволяет обрабатывать
         * кратковременные пики запросов.
         */
        private int burstCapacity;
    }
}
