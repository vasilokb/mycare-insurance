package ru.astondevs.mycare.event;

import java.util.UUID;

/**
 * Базовый контракт для всех входящих бизнес-событий.
 * <p>
 * Определяет поля, необходимые для идемпотентности, трассировки
 * (clientId) и полиморфной маршрутизации (aggregateId, aggregateType).
 * @author Ivan Sergienko
 * @since 1.0.0
 */
public interface BaseInsuranceEvent {

    /**
     * Уникальный идентификатор события (из Outbox).
     */
    UUID eventId();

    /**
     * Тип события (e.g., "ApplicationCreated", "ApplicationStatusChanged").
     */
    String eventType();

    /**
     * ID клиента, инициировавшего событие или связанного с ним.
     */
    UUID clientId();

    /**
     * Возвращает ID бизнес-сущности (агрегата).
     * (e.g., ID Заявления, ID Полиса).
     */
    UUID aggregateId();

    /**
     * Возвращает тип бизнес-сущности (агрегата).
     * (e.g., "InsuranceApplication", "Policy").
     */
    String aggregateType();
}
