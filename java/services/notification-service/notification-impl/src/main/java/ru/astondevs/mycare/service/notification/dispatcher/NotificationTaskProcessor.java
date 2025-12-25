package ru.astondevs.mycare.service.notification.dispatcher;

import ru.astondevs.mycare.model.entity.NotificationTask;

/**
 * Воркер, отвечающий за обработку одной задачи.
 * <p>
 * Выделен в отдельный компонент (от {@link NotificationDispatcher}),
 * чтобы обеспечить гранулярное управление транзакциями
 * ({@code PROPAGATION_REQUIRES_NEW}) для каждой задачи.
 * <p>
 * Это предотвращает сбой всего батча, если сбойнула
 * одна задача.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
public interface NotificationTaskProcessor {

    /**
     * Выполняет полный, атомарный цикл обработки одной задачи.
     * <p>
     * Оркестрирует всю бизнес-логику отправки уведомления,
     * вызывая специализированные сервисы:
     * <ol>
     * <li>Выбор каналов ({@link ru.astondevs.mycare.service.notification.rule.ChannelSelectionService})</li>
     * <li>Выбор шаблона ({@link ru.astondevs.mycare.service.notification.rule.TemplateSelectionService})</li>
     * <li>Рендеринг ({@link ru.astondevs.mycare.service.notification.rule.TemplateRenderingService})</li>
     * <li>Отправка ({@link ru.astondevs.mycare.service.notification.factory.NotificationChannelFactory}
     * и {@link ru.astondevs.mycare.service.notification.channel.NotificationChannel})</li>
     * <li>Аудит ({@link ru.astondevs.mycare.repository.NotificationAttemptRepository})</li>
     * <li>Обновление статуса задачи ({@link ru.astondevs.mycare.repository.NotificationTaskRepository})</li>
     * </ol>
     *
     * @param task Задача из БД со статусом PENDING, RETRY или PROCESSING(zombie).
     */
    void processTask(NotificationTask task);
}
