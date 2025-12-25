package ru.astondevs.mycare.event.insuranceapplication;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import ru.astondevs.mycare.event.BaseInsuranceEvent;
import ru.astondevs.mycare.model.enums.ClientType;
import ru.astondevs.mycare.model.enums.InsuranceApplicationStatus;
import java.time.Instant;
import java.util.UUID;

/**
 * DTO для события {@code insurance.dms-applications-created-event}.
 * <p>
 * Представляет факт создания нового заявления на полис ДМС.
 * Реализует {@link BaseInsuranceEvent} для полиморфной обработки.
 *
 * @param insuranceApplicationNumber Бизнес-номер заявления (e.g., "APP-2025-00001").
 * @param eventId                Уникальный идентификатор события (из Outbox).
 * @param clientId               ID клиента, связанного с событием.
 * @param eventType              Тип события (e.g., "ApplicationCreated").
 * @param clientType             Тип клиента (INDIVIDUAL, etc.).
 * @param occurredOn             Время события (UTC) в исходном сервисе.
 * @param dmsProgramId           ID связанной программы ДМС.
 * @param initialStatus          Начальный статус (должен быть PENDING).
 * @param aggregateId            ID бизнес-сущности (агрегата), (ID Заявления).
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record InsuranceApplicationCreatedEvent(

    @JsonProperty("insuranceApplicationNumber")
    String insuranceApplicationNumber,

    UUID eventId,
    UUID clientId,
    String eventType,
    ClientType clientType,
    Instant occurredOn,
    UUID dmsProgramId,
    InsuranceApplicationStatus initialStatus,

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
