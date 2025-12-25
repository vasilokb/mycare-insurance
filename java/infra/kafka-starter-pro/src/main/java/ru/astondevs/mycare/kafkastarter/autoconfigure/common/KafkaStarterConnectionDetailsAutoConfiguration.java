package ru.astondevs.mycare.kafkastarter.autoconfigure.common;

import java.util.List;
import java.util.Arrays;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.AutoConfigureBefore;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.kafka.KafkaAutoConfiguration;
import org.springframework.boot.autoconfigure.kafka.KafkaConnectionDetails;
import org.springframework.context.annotation.Bean;
import org.springframework.util.StringUtils;
import ru.astondevs.mycare.kafkastarter.properties.KafkaStarterProperties;

/**
 * Автоконфигурация, отвечающая за перехват и предоставление бина
 * {@link KafkaConnectionDetails}.
 * <p>
 * В Spring Boot 3.2+ этот бин является центральной точкой для конфигурации
 * подключения (bootstrap-servers) для всех Kafka-клиентов (Admin, Producer, Consumer).
 * <p>
 * Мы регистрируем наш собственный бин {@literal @AutoConfigureBefore(KafkaAutoConfiguration.class)},
 * чтобы "победить" в гонке конфигураций. Это заставляет Spring Boot {@link KafkaAutoConfiguration}
 * использовать наш бин (который читает свойства из {@code starter.kafka.*}) вместо
 * создания своего дефолтного (который читает из {@code spring.kafka.*}).
 * <p>
 * Это решает проблему 60-секундной задержки {@code AdminClient} при старте.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@AutoConfiguration
@AutoConfigureBefore(KafkaAutoConfiguration.class)
public class KafkaStarterConnectionDetailsAutoConfiguration {

    /**
     * Создает и регистрирует {@literal @Primary} бин {@link KafkaConnectionDetails}.
     * <p>
     * Этот бин будет автоматически инжектирован Spring Boot во все
     * создаваемые им фабрики (Admin, Producer, Consumer), гарантируя,
     * что они используют {@code bootstrap-servers} из нашего стартера.
     *
     * @param kafkaStarterProperties Корневой бин со всеми свойствами {@code starter.kafka}.
     * @return Реализация {@link KafkaConnectionDetails},
     * содержащая корректные {@code bootstrap-servers}.
     */
    @Bean
    @ConditionalOnMissingBean
    public KafkaConnectionDetails kafkaConnectionDetails(
        KafkaStarterProperties kafkaStarterProperties
    ) {
        String bootstrapServers = determineBootstrapServers(kafkaStarterProperties);

        return new PropertiesKafkaConnectionDetails(bootstrapServers);
    }

    /**
     * Вспомогательный метод для поиска первого доступного URL {@code bootstrap-servers}
     * в конфигурации стартера.
     * <p>
     * Осуществляет поиск в приоритетном порядке:
     * <ol>
     * <li>Конфигурация Консьюмера</li>
     * <li>Конфигурация "Нестрогого" Продюсера</li>
     * <li>Конфигурация "Строгого" Продюсера</li>
     * </ol>
     * Это необходимо, так как в стартере нет единого поля
     * {@code starter.kafka.bootstrap-servers}.
     *
     * @param kafkaStarterProperties Корневой бин {@link KafkaStarterProperties}.
     * @return Первое найденное непустое значение {@code bootstrap-servers} или {@code null}.
     */
    private String determineBootstrapServers(KafkaStarterProperties kafkaStarterProperties) {

        if (kafkaStarterProperties.getConsumer() != null
            && StringUtils.hasText(kafkaStarterProperties.getConsumer().getBootstrapServers())) {

            return kafkaStarterProperties.getConsumer().getBootstrapServers();
        }
        if (kafkaStarterProperties.getNonStrictProducerProperties() != null
            && StringUtils.hasText(kafkaStarterProperties.getNonStrictProducerProperties().getBootstrapServers())) {

            return kafkaStarterProperties.getNonStrictProducerProperties().getBootstrapServers();
        }
        if (kafkaStarterProperties.getStrictProducerProperties() != null
            && StringUtils.hasText(kafkaStarterProperties.getStrictProducerProperties().getBootstrapServers())) {

            return kafkaStarterProperties.getStrictProducerProperties().getBootstrapServers();
        }
        return null;
    }

    /**
     * Простая внутренняя реализация {@link KafkaConnectionDetails} для Spring Boot 3.2.
     * <p>
     * Этот класс реализует все необходимые методы интерфейса, возвращая
     * единый список {@code bootstrap-servers} для всех типов клиентов.
     */
    private static class PropertiesKafkaConnectionDetails implements KafkaConnectionDetails {

        /**
         * Распарсенный список bootstrap-servers.
         */
        private final List<String> bootstrapServers;

        /**
         * Конструктор, который парсит строку серверов в список.
         * <p>
         * Если строка не задана ({@code null} или пустая), использует
         * дефолтное значение {@code localhost:9092}, чтобы
         * соответствовать поведению Spring Boot и избежать {@code NPE}.
         *
         * @param bootstrapServers Строка с серверами, разделенная запятыми,
         * полученная из {@link #determineBootstrapServers}.
         */
        PropertiesKafkaConnectionDetails(String bootstrapServers) {

            if (StringUtils.hasText(bootstrapServers)) {
                this.bootstrapServers = Arrays.asList(bootstrapServers.split(","));
            } else {
                this.bootstrapServers = List.of("localhost:9092");
            }
        }

        /**
         * Основной метод, возвращающий список bootstrap-servers.
         * @return Список серверов.
         */
        @Override
        public List<String> getBootstrapServers() {
            return this.bootstrapServers;
        }

        /**
         * Возвращает сервера для KafkaAdmin.
         * @return Список серверов.
         */
        @Override
        public List<String> getAdminBootstrapServers() {
            return getBootstrapServers();
        }

        /**
         * Возвращает сервера для Consumer.
         * @return Список серверов.
         */
        @Override
        public List<String> getConsumerBootstrapServers() {
            return getBootstrapServers();
        }

        /**
         * Возвращает сервера для Producer.
         * @return Список серверов.
         */
        @Override
        public List<String> getProducerBootstrapServers() {
            return getBootstrapServers();
        }

        /**
         * Возвращает сервера для Kafka Streams.
         * @return Список серверов.
         */
        @Override
        public List<String> getStreamsBootstrapServers() {
            return getBootstrapServers();
        }
    }
}
