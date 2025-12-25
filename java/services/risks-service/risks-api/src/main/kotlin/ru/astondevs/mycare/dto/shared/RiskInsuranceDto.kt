package ru.astondevs.mycare.dto.shared

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank
import ru.astondevs.mycare.dto.validate.enums.ValidEnum
import ru.astondevs.mycare.model.enums.PaymentFrequency
import ru.astondevs.mycare.model.enums.ProgramType
import java.math.BigDecimal
import java.time.LocalDate

data class RiskInsuranceDto(
    @Schema(description = "Дата начала действия полиса", example = "01-09-2023")
    @field:NotBlank(message = "Дата начала действия полиса не может быть пустой")
    val startDate: LocalDate,

    @Schema(description = "Дата окончания действия полиса", example = "31-08-2023")
    @field:NotBlank(message = "Дата окончания действия полиса не может быть пустой")
    val endDate: LocalDate,

    @Schema(description = "Стоимость полиса", example = "100000")
    @field:NotBlank(message = "Стоимость полиса не может быть пустой")
    val cost: BigDecimal,

    @Schema(description = "Страховая сумма", example = "10000000")
    @field:NotBlank(message = "Страховая сумма не может быть пустой")
    val sumInsured: BigDecimal,

    @Schema(description = "Периодичность платежей", example = "ONCE_IN_TWELVE_MONTHS")
    @field:ValidEnum(
        enumClass = PaymentFrequency::class,
        message = "Недопустимое значение для PaymentFrequency"
    )
    val paymentFrequency: PaymentFrequency,

    @Schema(description = "Сумма платежа", example = "100000")
    @field:NotBlank(message = "Сумма платежа не может быть пустой")
    val paymentSum: BigDecimal,

    @Schema(description = "Тип груза", example = "CARGO")
    @field:ValidEnum(
        enumClass = ProgramType::class,
        message = "Недопустимое значение для ProgramType"
    )
    val programType: ProgramType,
)
