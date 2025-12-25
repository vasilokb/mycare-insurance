package ru.astondevs.mycare.service.notification.factory;

import org.springframework.stereotype.Component;
import ru.astondevs.mycare.model.enums.ChannelType;
import ru.astondevs.mycare.service.notification.channel.NotificationChannel;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Фабрика для реализации паттерна "Стратегия" для {@link NotificationChannel}.
 * <p>
 * Собирает все бины, реализующие {@link NotificationChannel},
 * в {@link Map} для поиска по {@link ChannelType}.
 * <p>
 * <b>Архитектурное решение:</b>
 * Гарантирует "Fail-Fast" при старте приложения, если две
 * реализации (e.g., {@code SmtpChannel} и {@code MailerSendChannel})
 * попытаются зарегистрировать один и тот же
 * {@code ChannelType.EMAIL}
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Component
public class NotificationChannelFactory {

    /**
     * Готовая Map, хранящая [Тип Канала -> Реализация].
     * Является неизменяемой после старта.
     */
    private final Map<ChannelType, NotificationChannel> channelMap;

    /**
     * Конструктор, который Spring DI использует для инъекции всех бинов,
     * реализующих {@link NotificationChannel}, и немедленной
     * сборки {@code channelMap}.
     *
     * @param channelStrategies {@link List} всех бинов-реализаций,
     * найденных Spring в контексте.
     */
    public NotificationChannelFactory(List<NotificationChannel> channelStrategies) {

        this.channelMap = channelStrategies
            .stream()
            .collect(Collectors.toMap(
                NotificationChannel::getChannelType,
                Function.identity())
            );
    }

    /**
     * Находит нужный канал (стратегию) по типу.
     *
     * @param channelType Тип канала (EMAIL, PERSONAL_WORK и т.д.)
     * @return {@link Optional} с каналом или {@link Optional#empty()},
     * если реализация (бин) для этого типа не найдена.
     */
    public Optional<NotificationChannel> getChannel(ChannelType channelType) {

        return Optional
            .ofNullable(channelMap.get(channelType));
    }
}
