package ru.astondevs.mycare.config;

import java.util.List;
import java.util.Map;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * Конфигурационный класс для настройки доступа к шлюзу. Использует свойства из конфигурации с
 * префиксом "gateway.access".
 */
@Configuration
@ConfigurationProperties(prefix = "gateway.access")
@Data
public class GatewayAccessProperties {

    /**
     * Карта сервисов, где ключ - имя сервиса, значение - настройки доступа к нему.
     */
    private Map<String, ServiceAccess> services;

    /**
     * Внутренний класс, представляющий настройки доступа к конкретному сервису.
     */
    @Data
    public static class ServiceAccess {

        /**
         * Путь к сервису.
         */
        private String path;

        /**
         * Список ролей, которым разрешен доступ к сервису.
         */
        private List<String> roles;
    }
}