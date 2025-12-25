package ru.astondevs.mycare;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Главный класс и точка входа для сервиса уведомлений.
 *
 * <p><b>Ключевые аннотации:</b>
 * <ul>
 * <li>{@link SpringBootApplication}: Включает автоконфигурацию,
 * сканирование компонентов.</li>
 * <li>{@link EnableJpaAuditing}: Активирует JPA Auditing
 * (для автоматического заполнения полей
 * {@code createdAt} и {@code updatedAt}).</li>
 * <li>{@link EnableScheduling}: Активирует планировщик Spring
 * (для {@link ru.astondevs.mycare.service.notification.dispatcher.NotificationDispatcher}).</li>
 * </ul>
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@SpringBootApplication
@EnableJpaAuditing
@EnableScheduling
public class EmailNotificationApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmailNotificationApplication.class, args);
	}
}
