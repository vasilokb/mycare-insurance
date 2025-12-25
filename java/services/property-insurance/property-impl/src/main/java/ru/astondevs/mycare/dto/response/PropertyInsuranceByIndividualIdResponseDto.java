package ru.astondevs.mycare.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.Builder;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.model.enums.PaymentFrequency;

/**
 * Dto для получения списка заявок на оформление полиса по id пользователя
 *
 * @author Ruslan Radevich
 */
@Builder
public record PropertyInsuranceByIndividualIdResponseDto(

    @Schema(description = "Уникальный id страховки")
    UUID propertyInsuranceId,

    @Schema(description = "Уникальный id адреса")
    UUID addressId,

    @Schema(description = "Статус страховки")
    InsuranceStatus insuranceStatus,

    @Schema(description = "Уникальный id пользователя")
    UUID individualId,

    @Schema(description = "id продленной заявки")
    UUID parentInsuranceId,

    @Schema(description = "Стоимость страховки")
    BigDecimal sumInsured,

    @Schema(description = "Страховка ли от кражи")
    boolean risksTheft,

    @Schema(description = "Страховка ли от пожара")
    boolean risksFire,

    @Schema(description = "Страховка ли от затопления")
    boolean risksFlooding,

    @Schema(description = "Страховка ли от стихийных бедствий")
    boolean risksDisasters,

    @Schema(description = "Дата и время подачи заявления")
    LocalDateTime creationDate,

    @Schema(description = "Дата начала действия полиса")
    LocalDate startDate,

    @Schema(description = "Дата окончания действия полиса")
    LocalDate endDate,

    @Schema(description = "Периодичность платежей по полису")
    PaymentFrequency paymentFrequency,

    @Schema(description = "Стоимость страховки")
    BigDecimal cost,

    @Schema(description = "Сумма платежа")
    BigDecimal paymentSum,

    @Schema(description = "Письмо с причинами отказа")
    String rejectionReport

) {


}
