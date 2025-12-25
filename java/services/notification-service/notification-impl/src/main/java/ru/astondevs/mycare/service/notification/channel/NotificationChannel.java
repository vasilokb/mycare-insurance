package ru.astondevs.mycare.service.notification.channel;

import ru.astondevs.mycare.dto.notification.NotificationPayload;
import ru.astondevs.mycare.exception.notification.channel.FatalChannelException;
import ru.astondevs.mycare.exception.notification.channel.TemporaryChannelException;
import ru.astondevs.mycare.model.enums.ChannelType;

/**
 * "Стратегия" (в рамках паттерна "Стратегия"),
 * определяющая общий контракт для *любого* канала отправки
 * (Email, SMS, Push...).
 *
 * <p>{@code NotificationTaskProcessor} использует
 * {@link ru.astondevs.mycare.service.notification.factory.NotificationChannelFactory}
 * для получения конкретной реализации этой стратегии на основе
 * {@link ChannelType}.</p>
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
public interface NotificationChannel {

    /**
     * Возвращает уникальный {@link ChannelType}, за который
     * отвечает эта реализация (Стратегия).
     * <p>
     * Используется {@code NotificationChannelFactory}
     * для сборки {@code Map<ChannelType, NotificationChannel>}
     * при старте приложения.
     *
     * @return {@link ChannelType} (e.g., EMAIL, PUSH).
     */
    ChannelType getChannelType();

    /**
     * Выполняет основную бизнес-логику: отправку уведомления
     * через внешнего провайдера (e.g., MailerSend, Firebase).
     *
     * @param payload DTO с адресатом (в {@code payload.attempt()})
     * и готовым, отрендеренным контентом.
     * @throws TemporaryChannelException если произошла временная,
     * исправимая ошибка (e.g., таймаут сети, 503 Service Unavailable).
     * Диспетчер поймает это и запланирует {@code RETRY}.
     * @throws FatalChannelException если произошла фатальная,
     * неисправимая ошибка (e.g., невалидный email, 401 Unauthorized).
     * Диспетчер поймает это и переведет задачу в статус {@code ERROR}.
     */
    void send(NotificationPayload payload)
        throws TemporaryChannelException, FatalChannelException;
}
