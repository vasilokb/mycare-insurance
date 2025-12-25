package ru.astondevs.mycare.kafkastarter.properties.producer;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import ru.astondevs.mycare.kafkastarter.properties.validator.ProducerValidationGroup;

/**
 * Определяет конфигурационные свойства для "нестрогого" (non-strict) Kafka-продюсера.
 * <p>
 * Этот класс содержит настройки, оптимизированные для сценариев с высокой пропускной
 * способностью (например, отправка логов или метрик), где производительность
 * важнее строгих гарантий доставки.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Getter
@Setter
public class NonStrictProducerProperties {

    /**
     * Включает или отключает создание бинов для этого продюсера.
     */
    private boolean enabled;

    /**
     * Список хостов и портов брокеров Kafka (bootstrap servers).
     * Обязательное поле для работы продюсера.
     */
    @NotBlank(
        message = "starter.kafka.non-strict-producer.bootstrap-servers must be provided",
        groups = ProducerValidationGroup.class
    )
    private String bootstrapServers;

    /**
     * Класс-сериализатор для ключей сообщений.
     */
    private String keySerializer = "org.apache.kafka.common.serialization.StringSerializer";

    /**
     * Класс-сериализатор для значений сообщений.
     */
    private String valueSerializer = "org.springframework.kafka.support.serializer.JsonSerializer";

    /**
     * Уровень подтверждения доставки сообщений. Значение '1' означает, что лидер
     * партиции должен подтвердить запись. Это хороший баланс между скоростью и надежностью.
     */
    private String acks = "1";

    /**
     * Задержка в миллисекундах, которую продюсер будет ждать для накопления сообщений в батч.
     * Помогает увеличить пропускную способность при неравномерном потоке сообщений.
     */
    private String lingerMs = "20";

    /**
     * Тип сжатия для сообщений. 'snappy' обеспечивает хороший баланс между степенью
     * сжатия и нагрузкой на CPU. Уменьшает сетевой трафик и место на дисках брокеров.
     */
    private String compressionType = "snappy";

    /**
     * Максимальный размер пакета (батча) в байтах. Продюсер будет пытаться собрать
     * сообщения в батчи такого размера перед отправкой для повышения эффективности.
     * Значение по умолчанию в 64 КБ является оптимизацией по сравнению со стандартными 16 КБ.
     */
    private Integer batchSize = 65536;

    /**
     * Количество повторных попыток отправки в случае временной ошибки.
     * Небольшое значение (1-3) позволяет пережить кратковременные сбои сети.
     */
    private Integer retries = 2;

    /**
     * Общий таймаут на доставку сообщения, включая все повторные попытки.
     * Должен быть больше, чем linger.ms + request.timeout.ms.
     */
    private String deliveryTimeoutMs = "60000";

    /**
     * Таймаут для одного запроса к брокеру.
     * Должен быть меньше, чем deliveryTimeoutMs.
     */
    private String requestTimeoutMs = "15000";

    /**
     * Максимальное время в миллисекундах, которое вызов send() будет блокироваться,
     * если буфер продюсера переполнен. Для некритичных данных (логи, метрики) установлено
     * низкое значение для стратегии "fail-fast", чтобы не блокировать основной поток приложения.
     */
    private Long maxBlockMs = 2000L;
}
