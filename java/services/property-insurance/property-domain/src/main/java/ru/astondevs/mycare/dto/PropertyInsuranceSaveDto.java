package ru.astondevs.mycare.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;
import ru.astondevs.mycare.dto.validate.insurancestatus.PendingInsuranceStatus;
import ru.astondevs.mycare.model.entity.PropertyInsurance;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.model.enums.PaymentFrequency;

/**
 * DTO для сохранения {@linkplain PropertyInsurance}
 *
 * @author Aleksandr Bratchin
 */
public record PropertyInsuranceSaveDto(

    /**
     * Идентификатор типа страхуемого имущества.
     */
    @NotNull
    UUID propertyTypeId,

    /**
     * Идентификатор страхуемого имущества.
     */
    @NotNull
    UUID propertyId,

    /**
     * Идентификатор владельца страхуемой недвижимости.
     */
    @NotNull
    UUID individualId,

    /**
     * Идентификатор адреса страхуемой недвижимости.
     */
    @NotNull
    UUID adressId,

    /**
     * Идентификатор родительской страховки (если есть).
     */
    @NotNull
    UUID parentInsuranceId,

    /**
     * Стоимость страховки.
     */
    @NotNull(message = "Стоимость страховки не может быть пустой")
    BigDecimal cost,

    /**
     * Дата начала действия полиса.
     */
    @NotNull(message = "Дата начала действия полиса не может быть пустой")
    LocalDate startDate,

    /**
     * Дата окончания действия полиса.
     */
    @NotNull(message = "Дата окончания действия полиса не может быть пустой")
    LocalDate endDate,

    /**
     * Страховая сумма (выплата при наступлении страхового случая).
     */
    @NotNull
    BigDecimal sumInsured,

    /**
     * Сумма платежа за страховой полис.
     */
    @NotNull(message = "Поле paymentSum не может быть пустым")
    BigDecimal paymentSum,

    /**
     * Документы (URL или путь к документу, загруженному пользователем).
     */
    @NotBlank
    String documents,

    /**
     * Статус страхового полиса.
     */
    @PendingInsuranceStatus
    InsuranceStatus insuranceStatus,

    /**
     * Периодичность платежей.
     */
    @NotNull(message = "Поле paymentFrequency не может быть пустым")
    PaymentFrequency paymentFrequency
) {

}
