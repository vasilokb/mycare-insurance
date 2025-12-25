package ru.astondevs.mycare.config;

import com.mailersend.sdk.MailerSend;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.time.Clock;
import ru.astondevs.mycare.config.mail.MailersendProperties;

/**
 * Общая конфигурация приложения.
 * <p>
 * Определяет и конфигурирует инфраструктурные бины,
 * которые используются в различных частях сервиса.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Configuration
public class ApplicationConfig {

    /**
     * Предоставляет системные часы (UTC) как бин Spring.
     * <p>
     * <b>Архитектурное решение:</b>
     * Это позволяет инжектировать {@link Clock} в сервисы
     * (например, {@code NotificationDispatcher})
     * вместо статического вызова {@code Instant.now()}.
     * <p>
     * Это критически важно для тестируемости,
     * так как позволяет легко мокать время в
     * юнит-тестах.
     * @return Системный {@link Clock} в зоне UTC.
     */
    @Bean
    public Clock clock() {
        return Clock.systemUTC();
    }

    /**
     * Создает и конфигурирует SDK-клиент для MailerSend.
     * <p>
     * Клиент создается как синглтон и
     * инжектируется во все сервисы, которым требуется
     * отправлять email.
     *
     * @param properties Свойства, содержащие API-токен.
     * @return Сконфигурированный {@link MailerSend} клиент.
     */
    @Bean
    public MailerSend mailerSendClient(MailersendProperties properties) {

        MailerSend mailerSend = new MailerSend();
        mailerSend.setToken(properties.getApiToken());

        return mailerSend;
    }
}
