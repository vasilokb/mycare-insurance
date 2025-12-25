package ru.astondevs.mycare.service.scheduler;

/**
 * Сервис для обработки {@linkplain ru.astondevs.mycare.model.entity.Outbox Outbox}-событий.
 *
 * Отвечает за пакетную обработку событий, их отправку в Kafka и обновление статусов.
 *
 * Все события со статусом {@code PENDING} или {@code ERROR} обрабатываются повторно.
 * После успешной отправки статус обновляется на {@code SUCCESS}.
 * При ошибке статус меняется на {@code ERROR} и фиксируется время последней попытки.
 *
 * @author Pavel Bakanov
 */
public interface OutboxProcessorService {

    /**
     * Запускает обработку всех новых и неуспешных событий из Outbox.
     */
    void processOutboxEvents();
}
