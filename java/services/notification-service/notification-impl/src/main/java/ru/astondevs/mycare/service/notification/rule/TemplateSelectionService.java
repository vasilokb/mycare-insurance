package ru.astondevs.mycare.service.notification.rule;

import ru.astondevs.mycare.exception.notification.channel.FatalChannelException;
import ru.astondevs.mycare.model.entity.NotificationTask;

/**
 * Сервис-помощник, отвечающий за логику выбора шаблона.
 * <p>
 * Инкапсулирует логику сопоставления
 * 'eventPayload' задачи с 'conditionsJson' из правил.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
public interface TemplateSelectionService {

    /**
     * Выбирает наиболее подходящий 'templateKey' (e.g., "application_approved_email")
     * на основе типа события и его payload (JSON).
     *
     * @param task Задача, содержащая eventType и eventPayload.
     * @return Уникальный 'templateKey'.
     * @throws FatalChannelException если ни одно правило не найдено или не подошло.
     */
    String selectTemplateKey(NotificationTask task);
}
