package ru.astondevs.mycare.kafkastarter.properties.consumer;

import jakarta.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import ru.astondevs.mycare.kafkastarter.properties.validator.ConsumerValidationGroup;

/**
 * Определяет конфигурационные свойства для Kafka-консьюмера.
 * <p>
 * Этот класс является централизованным местом для всех настроек, связанных с потреблением
 * сообщений из Kafka, включая параметры подключения, десериализации, многопоточности
 * и стратегии обработки ошибок (DLT).
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Getter
@Setter
public class ConsumerProperties {

    /**
     * Включает или отключает создание бинов для консьюмера.
     */
    private boolean enabled;

    /**
     * Список хостов и портов брокеров Kafka (bootstrap servers).
     * Обязательное поле для работы консьюмера.
     */
    @NotBlank(
        message = "starter.kafka.consumer.bootstrap-servers must be provided",
        groups = ConsumerValidationGroup.class
    )
    private String bootstrapServers;

    /**
     * Уникальный идентификатор группы потребителей (consumer group).
     * Все инстансы с одинаковым group-id будут работать в рамках одной группы,
     * распределяя между собой партиции топика. Обязательное поле.
     */
    @NotBlank(
        message = "starter.kafka.consumer.group-id must be provided for consumer to work",
        groups = ConsumerValidationGroup.class
    )
    private String groupId;

    /**
     * Стратегия поведения консьюмера при первом запуске с новым group-id.
     * 'earliest' - начать читать с самого начала топика.
     * 'latest' - начать читать только новые сообщения.
     * Внимание: 'earliest' при первом запуске в production может вызвать "шторм" обработки старых данных.
     */
    private String autoOffsetReset = "latest";

    /**
     * Класс-десериализатор для ключей сообщений.
     */
    private String keyDeserializer = "org.apache.kafka.common.serialization.StringDeserializer";

    /**
     * Класс-десериализатор для значений сообщений. Стартер автоматически оборачивает его
     * в {@link org.springframework.kafka.support.serializer.ErrorHandlingDeserializer} для
     * безопасной обработки "poison pill" сообщений.
     */
    private String valueDeserializer = "org.springframework.kafka.support.serializer.JsonDeserializer";

    /**
     * Список доверенных пакетов для десериализации JSON.
     * В целях безопасности, в production-среде настоятельно рекомендуется переопределять
     * это свойство, указывая конкретный пакет с DTO (например, "com.myapp.events.dto").
     * Значение по умолчанию '*' удобно для разработки, но небезопасно.
     */
    private String trustedPackages = "*";

    /**
     * Количество потоков-потребителей, которые будут запущены в рамках одного инстанса приложения.
     * Общее число потоков во всей consumer group не должно превышать количество партиций в топике.
     */
    private int concurrency = 3;

    /**
     * Уровень изоляции для чтения сообщений. Для работы с транзакционным продюсером
     * следует установить 'read_committed', чтобы не читать "грязные" (незакоммиченные) сообщения.
     */
    private String isolationLevel = "read_committed";

    /**
     * Максимальное количество записей, получаемых за один вызов poll().
     * Влияет на размер "пачки" сообщений, передаваемой в batch-лисенер.
     * Низкое значение (как 5) подходит для долгой обработки каждого сообщения.
     * Для быстрой обработки лучше использовать значения от 100 до 500.
     */
    private Integer maxPollRecords = 1;

    /**
     * Максимальное время в миллисекундах между вызовами poll(). Если обработка
     * пачки сообщений занимает больше времени, консьюмер будет считаться "мертвым",
     * что приведет к ребалансировке. Необходимо увеличивать для долгоиграющих задач.
     */
    private Integer maxPollIntervalMs = 300000;

    /**
     * Минимальный объем данных в байтах, который брокер должен вернуть для запроса poll.
     * Увеличение этого значения может снизить нагрузку на брокер за счет уменьшения числа запросов.
     */
    private Integer fetchMinBytes = 1;

    /**
     * Максимальный объем данных в байтах, который брокер вернет за один запрос poll.
     */
    private Integer fetchMaxBytes = 52428800;

    /**
     * Интервал в миллисекундах, с которым консьюмер автоматически коммитит офсеты,
     * если включен auto-commit.
     */
    private Integer autoCommitIntervalMs = 5000;

    /**
     * Вложенные свойства для настройки механизма повторных попыток (retries) и
     * отправки в Dead Letter Topic (DLT).
     */
    private Dlt dlt = new Dlt();

    /**
     * Внутренний статический класс для группировки DLT-настроек.
     */
    @Getter
    @Setter
    public static class Dlt {

        /**
         * Шаблон для именования DLT.
         * По умолчанию: "#{topic}.#{groupId}#{suffix}"
         * Доступные плейсхолдеры: #{topic}, #{groupId}, #{suffix}
         */
        private String topicNameTemplate = "#{topic}.#{groupId}#{suffix}";

        /**
         * Суффикс, который будет добавляться к имени основного топика для формирования
         * имени DLT-топика.
         */
        private String topicSuffix = ".DLT";

        /**
         * Максимальное количество повторных попыток обработки, прежде чем сообщение
         * будет отправлено в DLT.
         */
        private long maxAttempts = 7L;

        /**
         * Тип стратегии повторных попыток.
         * 'fixed' - фиксированный интервал.
         * 'exponential' - экспоненциально нарастающий интервал.
         */
        private String backoffType = "exponential";

        /**
         * Начальный интервал в миллисекундах для 'fixed' и 'exponential' стратегий.
         */
        private long initialInterval = 2000L;

        /**
         * Множитель, на который увеличивается интервал после каждой неудачной попытки.
         */
        private double multiplier = 2.0;

        /**
         * Максимальный интервал в миллисекундах, до которого будет расти задержка.
         * Предотвращает слишком долгие ожидания.
         */
        private long maxInterval = 30000L;

        /**
         * Список полных имен классов исключений, которые НЕ должны вызывать повторные попытки.
         * При возникновении такого исключения сообщение будет сразу отправлено в DLT.
         * Идеально подходит для ошибок валидации данных.
         */
        private List<Class<? extends Exception>> nonRetryableExceptions = new ArrayList<>();

        /**
         * Включает механизм джиттера (случайного разброса) для 'exponential' стратегии.
         * Помогает предотвратить "атаку громоподобного стада" при массовых сбоях.
         */
        private boolean jitterEnabled = true;

        /**
         * Коэффициент джиттера. Например, 0.1 означает +/- 10% от текущего интервала.
         */
        private double jitterFactor = 0.1;
    }
}
