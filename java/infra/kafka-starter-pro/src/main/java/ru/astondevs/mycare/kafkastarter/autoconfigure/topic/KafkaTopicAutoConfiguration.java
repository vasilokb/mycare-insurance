package ru.astondevs.mycare.kafkastarter.autoconfigure.topic;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.BeanDefinitionRegistryPostProcessor;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.AutoConfigureBefore;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.kafka.KafkaAutoConfiguration;
import org.springframework.boot.context.properties.bind.Binder;
import org.springframework.context.EnvironmentAware;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.Environment;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.lang.NonNull;
import ru.astondevs.mycare.kafkastarter.properties.KafkaStarterProperties;
import ru.astondevs.mycare.kafkastarter.properties.topic.TopicProperties;

/**
 * Автоконфигурация для динамического создания топиков Kafka при старте приложения.
 * <p>
 * Этот класс использует низкоуровневый механизм Spring {@link BeanDefinitionRegistryPostProcessor}
 * для программной регистрации бинов {@link NewTopic} на основе конфигурации,
 * предоставленной в {@code starter.kafka.topics}.
 * <p>
 * Такой подход необходим, поскольку количество создаваемых топиков заранее неизвестно
 * и определяется пользователем стартера.
 * <p>
 * <b>Ключевое замечание по порядку загрузки:</b>
 * Эта конфигурация запускается {@literal @AutoConfigureBefore(KafkaAutoConfiguration.class)}.
 * Это критически важно, поскольку бины {@link NewTopic} должны быть
 * зарегистрированы в {@link BeanDefinitionRegistry} до того, как
 * {@link KafkaAutoConfiguration} создаст бин {@link org.springframework.kafka.core.KafkaAdmin}
 * (используя наш {@code KafkaConnectionDetails}). {@code KafkaAdmin} при
 * своем запуске ищет в контексте все бины типа {@link NewTopic} и
 * выполняет их создание в брокере Kafka.
 * <p>
 * Активируется только при наличии свойства {@code starter.kafka.topic-creation-enabled=true}.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@AutoConfiguration
@AutoConfigureBefore(KafkaAutoConfiguration.class)
@ConditionalOnProperty(
    prefix = "starter.kafka",
    name = "topic-creation-enabled",
    havingValue = "true"
)
public class KafkaTopicAutoConfiguration
    implements BeanDefinitionRegistryPostProcessor, EnvironmentAware {

    /**
     * Экземпляр окружения Spring.
     * <p>
     * Инициализируется через коллбэк {@link EnvironmentAware}.
     * Необходим для "ручного" связывания ({@link Binder}) свойств,
     * поскольку этот {@link BeanDefinitionRegistryPostProcessor}
     * запускается до того, как стандартный механизм {@literal @ConfigurationProperties}
     * полностью настроен и готов к инъекции.
     */
    private ConfigurableEnvironment environment;

    /**
     * Метод жизненного цикла Spring (из {@link BeanDefinitionRegistryPostProcessor}),
     * который вызывается на самом раннем этапе инициализации контекста,
     * когда доступны только "определения" (чертежи) бинов.
     * <p>
     * Логика:
     * <ol>
     * <li>"Вручную" считывает {@link KafkaStarterProperties} из {@code environment}
     * с помощью {@link Binder}.</li>
     * <li>Итерируется по списку {@code starter.kafka.topics}.</li>
     * <li>Для каждого включенного топика ({@code .isEnabled()}) создает бин {@link NewTopic}
     * с помощью {@link TopicBuilder}.</li>
     * <li>Программно регистрирует этот бин в {@link BeanDefinitionRegistry},
     * чтобы {@code KafkaAdmin} мог его "увидеть" при своем создании.</li>
     * </ol>
     *
     * @param registry Реестр определений бинов, в который добавляются
     * новые "чертежи" топиков.
     * @throws BeansException в случае ошибок Spring.
     */
    @Override
    public void postProcessBeanDefinitionRegistry(
        @NonNull BeanDefinitionRegistry registry) throws BeansException {

        KafkaStarterProperties starterProperties = Binder.get(environment)
            .bind("starter.kafka", KafkaStarterProperties.class)
            .orElse(new KafkaStarterProperties());

        if (starterProperties.getTopics() == null) {
            return;
        }

        starterProperties.getTopics()
            .stream()
            .filter(TopicProperties::isEnabled)
            .forEach(topicSettings -> {

                String beanName = "newTopic_" + topicSettings.getName();

                if (!registry.containsBeanDefinition(beanName)) {
                    NewTopic newTopic = TopicBuilder
                        .name(topicSettings.getName())
                        .partitions(topicSettings.getPartitions())
                        .replicas(topicSettings.getReplicas())
                        .configs(topicSettings.getConfigs())
                        .build();

                    BeanDefinitionBuilder definitionBuilder =
                        BeanDefinitionBuilder.genericBeanDefinition(
                            NewTopic.class, () -> newTopic
                        );
                    registry.registerBeanDefinition(beanName, definitionBuilder.getBeanDefinition());
                }
            });
    }

    /**
     * Метод жизненного цикла Spring (из {@link BeanDefinitionRegistryPostProcessor}),
     * позволяющий модифицировать саму "фабрику бинов"
     * (уже созданные определения).
     * <p>
     * В данной конфигурации не используется. Вся логика реализована
     * в {@link #postProcessBeanDefinitionRegistry(BeanDefinitionRegistry)},
     * поскольку нам нужно добавить новые определения бинов на самом раннем этапе.
     *
     * @param beanFactory Фабрика бинов.
     * @throws BeansException в случае ошибок Spring.
     */
    @Override
    public void postProcessBeanFactory(
        @NonNull ConfigurableListableBeanFactory beanFactory) throws BeansException {}

    /**
     * Коллбэк-метод из интерфейса {@link EnvironmentAware}.
     * <p>
     * Spring вызывает его на раннем этапе, передавая {@link Environment}, что позволяет
     * нам сохранить ссылку на него для использования в
     * {@link #postProcessBeanDefinitionRegistry(BeanDefinitionRegistry)}.
     *
     * @param environment Окружение текущего приложения.
     */
    @Override
    public void setEnvironment(@NonNull Environment environment) {
        this.environment = (ConfigurableEnvironment) environment;
    }
}
