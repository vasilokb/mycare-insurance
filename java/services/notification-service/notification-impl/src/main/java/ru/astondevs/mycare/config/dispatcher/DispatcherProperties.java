package ru.astondevs.mycare.config.dispatcher;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

/**
 * Конфигурационные свойства для NotificationDispatcher.
 * <p>
 * Позволяет гибко настраивать параметры поллинга (опроса)
 * очереди задач в БД и логику повторных попыток (retry).
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Component
@ConfigurationProperties(prefix = "app.dispatcher")
@Validated
@Getter
@Setter
public class DispatcherProperties {

    /**
     * Включает или отключает запуск NotificationDispatcher.
     */
    private boolean enabled = true;

    /**
     * Задержка (в мс) между окончанием одного цикла обработки
     * и началом следующего.
     */
    @Min(1000)
    private long pollDelayMs = 5000L;

    /**
     * Максимальное количество задач (LIMIT), которое
     * диспетчер заберет из БД за один цикл.
     */
    @Min(1)
    private int batchSize = 1;

    /**
     * Таймаут (в мс), после которого задача со статусом PROCESSING
     * считается "зависшей" (zombie) и подлежит повторному захвату.
     */
    @Min(60000)
    private long zombieTaskTimeoutMs = 300000L;

    /**
     * Вложенная конфигурация для стратегии повторных попыток (retry).
     */
    @Valid
    @NotNull
    private RetryProperties retry = new RetryProperties();

    /**
     * Вложенный POJO для настроек Retry.
     */
    @Getter
    @Setter
    public static class RetryProperties {

        /**
         * Максимальное количество повторных попыток
         * (после этого задача уйдет в ERROR).
         */
        @Min(1)
        private int maxAttempts = 5;

        /**
         * Базовое время (в минутах) для первой повторной попытки.
         */
        @Min(1)
        private long initialDelayMinutes = 5;

        /**
         * Множитель для экспоненциальной задержки
         * (e.g., 2 -> 5м, 10м, 20м, 40м, 80м).
         */
        @Min(1)
        private double multiplier = 1.5;
    }
}
