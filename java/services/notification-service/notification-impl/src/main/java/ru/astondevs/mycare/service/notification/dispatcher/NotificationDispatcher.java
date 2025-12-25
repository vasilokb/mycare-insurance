package ru.astondevs.mycare.service.notification.dispatcher;

/**
 * "Планировщик" (Scheduler), отвечающий за поллинг
 * очереди задач из БД.
 * <p>
 * Его единственная задача — регулярно (по {@code @Scheduled})
 * запрашивать пачку задач (используя {@code SKIP LOCKED})
 * и делегировать их поштучную обработку
 * {@link NotificationTaskProcessor}.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
public interface NotificationDispatcher {

    /**
     * Основной метод, запускаемый по расписанию (e.g., {@code @Scheduled}).
     * <p>
     * Ищет и пессимистически блокирует пачку готовых к
     * обработке задач в БД и передает
     * их {@link NotificationTaskProcessor} для
     * поштучной, атомарной обработки.
     */
    void dispatchPendingNotifications();
}
