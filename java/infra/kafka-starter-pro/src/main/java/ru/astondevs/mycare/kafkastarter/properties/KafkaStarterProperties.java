package ru.astondevs.mycare.kafkastarter.properties;

import java.util.ArrayList;
import java.util.List;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.NestedConfigurationProperty;
import lombok.Getter;
import lombok.Setter;
import ru.astondevs.mycare.kafkastarter.properties.common.CommonProperties;
import ru.astondevs.mycare.kafkastarter.properties.common.MdcProperties;
import ru.astondevs.mycare.kafkastarter.properties.consumer.ConsumerProperties;
import ru.astondevs.mycare.kafkastarter.properties.producer.NonStrictProducerProperties;
import ru.astondevs.mycare.kafkastarter.properties.producer.StrictProducerProperties;
import ru.astondevs.mycare.kafkastarter.properties.topic.TopicProperties;
import ru.astondevs.mycare.kafkastarter.properties.validator.ConditionalValidation;

/**
 * Корневой класс для всех конфигурационных свойств Kafka-стартера.
 * <p>
 * Этот класс является единой точкой входа для всех настроек, доступных разработчику
 * под префиксом {@code starter.kafka}. Он агрегирует в себе все остальные, более
 * специфичные классы свойств и активирует для них "умную" условную валидацию
 * с помощью аннотации {@link ConditionalValidation}.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Getter
@Setter
@ConfigurationProperties(prefix = "starter.kafka")
@ConditionalValidation
public class KafkaStarterProperties {

    /**
     * Список декларативных определений топиков Kafka.
     * Если {@code topicCreationEnabled=true}, стартер попытается создать эти топики
     * при запуске, если они еще не существуют.
     */
    private List<TopicProperties> topics = new ArrayList<>();

    /**
     * Конфигурация для "строгого" продюсера, требующего максимальных гарантий доставки
     * (idempotence, transactions). Используется для критически важных бизнес-событий.
     * @see StrictProducerProperties
     */
    @NestedConfigurationProperty
    private StrictProducerProperties strictProducerProperties =
        new StrictProducerProperties();

    /**
     * Конфигурация для "нестрогого" продюсера, оптимизированного для высокой
     * пропускной способности (логи, метрики).
     * @see NonStrictProducerProperties
     */
    @NestedConfigurationProperty
    private NonStrictProducerProperties nonStrictProducerProperties =
        new NonStrictProducerProperties();

    /**
     * Общая конфигурация для всех императивных и реактивных Kafka-консьюмеров в приложении.
     * @see ConsumerProperties
     */
    @NestedConfigurationProperty
    private ConsumerProperties consumer = new ConsumerProperties();

    /**
     * Общие свойства, применимые как к продюсерам, так и к консьюмерам (например, SSL).
     * @see CommonProperties
     */
    @NestedConfigurationProperty
    private CommonProperties commonProperties = new CommonProperties();

    /**
     * Настройки для механизма сквозной трассировки через MDC (Mapped Diagnostic Context).
     * @see MdcProperties
     */
    @NestedConfigurationProperty
    private MdcProperties mdc = new MdcProperties();

    /**
     * Глобальный флаг, разрешающий или запрещающий автоматическое создание топиков
     * при старте приложения. По умолчанию выключено в пользу IaC/GitOps подходов.
     * @see ru.astondevs.mycare.kafkastarter.autoconfigure.topic.KafkaTopicAutoConfiguration
     */
    private boolean topicCreationEnabled = false;
}
