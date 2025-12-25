package ru.astondevs.mycare.kafkastarter.properties.common;

import lombok.Getter;
import lombok.Setter;
import ru.astondevs.mycare.kafkastarter.properties.validator.ValidSslConfig;

/**
 * Определяет конфигурационные свойства для настройки SSL/TLS соединений с брокерами Kafka.
 * <p>
 * Применяется как к продюсерам, так и к консьюмерам. Включает кастомную валидацию
 * {@link ValidSslConfig} для обеспечения корректности зависимых полей (например, паролей).
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Getter
@Setter
@ValidSslConfig
public class SslProperties {

    /**
     * Протокол безопасности, используемый для подключения к Kafka.
     * Например: 'SSL', 'SASL_SSL'. Если не указан, SSL/TLS не используется.
     */
    private String protocol;

    /**
     * Тип хранилища ключей (keystore).
     */
    private String keystoreType = "JKS";

    /**
     * Путь к файлу хранилища ключей (keystore).
     * Например: 'file:/path/to/keystore.jks'.
     */
    private String keystoreLocation;

    /**
     * Пароль для доступа к хранилищу ключей.
     */
    private String keystorePassword;

    /**
     * Пароль для доступа к приватному ключу внутри хранилища ключей.
     */
    private String keyPassword;

    /**
     * Тип хранилища доверенных сертификатов (truststore).
     */
    private String truststoreType = "JKS";

    /**
     * Путь к файлу хранилища доверенных сертификатов (truststore).
     * Например: 'file:/path/to/truststore.jks'.
     */
    private String truststoreLocation;

    /**
     * Пароль для доступа к хранилищу доверенных сертификатов.
     */
    private String truststorePassword;

    /**
     * Алгоритм для проверки имени хоста сервера по его сертификату.
     * Значение по умолчанию 'https' защищает от атак Man-in-the-Middle.
     * Для отключения в тестовых средах можно установить в пустую строку.
     */
    private String endpointIdentificationAlgorithm = "https";

    /**
     * Список разрешенных версий протокола SSL/TLS через запятую.
     * Рекомендуемое значение для production: 'TLSv1.3,TLSv1.2'.
     * Если не задано, используются дефолты JVM.
     */
    private String enabledProtocols;
}
