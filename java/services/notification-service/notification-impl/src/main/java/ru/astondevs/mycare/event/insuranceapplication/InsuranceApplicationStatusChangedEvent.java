package ru.astondevs.mycare.event.insuranceapplication;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import ru.astondevs.mycare.event.BaseInsuranceEvent;
import ru.astondevs.mycare.model.enums.InsuranceApplicationStatus;
import java.time.Instant;
import java.util.UUID;

/**
 * DTO для события
 * {@code insurance.dms-applications-insuranceApplicationStatus-changed-event}.
 * <p>
 * Представляет факт изменения статуса существующего заявления.
 * Реализует {@link BaseInsuranceEvent} для полиморфной обработки.
 *
 * @param insuranceApplicationStatus Новый статус (APPROVED, REJECTED, etc.).
 * @param eventId                Уникальный идентификатор события (из Outbox).
 * @param clientId               ID клиента, связанного с событием.
 * @param changedAt              Время изменения (UTC) в исходном сервисе.
 * @param eventType              Тип события (e.g., "ApplicationStatusChanged").
 * @param rejectionReport        Причина отклонения (если {@code insuranceApplicationStatus=REJECTED}).
 * @param aggregateId            ID бизнес-сущности (агрегата), (ID Заявления).
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record InsuranceApplicationStatusChangedEvent(

    InsuranceApplicationStatus insuranceApplicationStatus,
    UUID eventId,
    UUID clientId,
    Instant changedAt,
    String eventType,
    String rejectionReport,

    @JsonProperty("insuranceApplicationId")
    UUID aggregateId

) implements BaseInsuranceEvent {

    /**
     * Реализует контракт {@link BaseInsuranceEvent#aggregateType()}.
     * <p>
     * Возвращает строковый идентификатор, который однозначно
     * определяет тип агрегата, к которому относится это DTO-событие.
     * </p>
     *
     * @return "InsuranceApplication"
     */
    @Override
    public String aggregateType() {

        return "InsuranceApplication";
    }
}
