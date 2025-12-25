package ru.astondevs.mycare.dto.insurance

import com.fasterxml.jackson.annotation.JsonFormat
import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.DecimalMin
import jakarta.validation.constraints.Digits
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import java.math.BigDecimal
import java.time.LocalDate
import ru.astondevs.mycare.dto.validate.enums.ValidEnum
import ru.astondevs.mycare.model.enums.PaymentFrequency

/**
 * Данные для заявления на страхование
 *
 * @author Aleksandr Bratchin
 */
data class RiskInsuranceRequestDto(

    @Schema(
        description = "ID компании из таблицы company user-service",
        example = "779137e5-dd9a-4353-8d68-391559ad92ee"
    )
    @field:NotNull(message = "Поле 'companyId' не может быть пустым")
    val companyId: String?,

    @Schema(description = "Стоимость полиса", example = "5342345.34")
    @field:Digits(
        integer = 13,
        fraction = 2,
        message = "Максимальное кол-во цифр для стоимости полиса: 13 перед точкой, 2 после"
    )
    @field:DecimalMin(
        value = "0.0",
        inclusive = false,
        message = "Стоимость полиса должна быть больше 0"
    )
    @field:NotNull(message = "Поле 'cost' не может быть пустым")
    val cost: BigDecimal?,

    @Schema(
        description = "Дата начала действия полиса",
        type = "string", example = "20-03-2025"
    )
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    @field:NotNull(message = "Поле 'startDate' не может быть пустым")
    val startDate: LocalDate?,

    @Schema(
        description = "Дата окончания действия полиса",
        type = "string", example = "10-10-2025"
    )
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    @field:NotNull(message = "Поле 'endDate' не может быть пустым")
    val endDate: LocalDate?,

    @Schema(description = "Страховая сумма", example = "2342312")
    @field:Digits(
        integer = 14,
        fraction = 2,
        message = "Максимальное кол-во цифр для страховой суммы: 14 перед точкой, 2 после"
    )
    @field:DecimalMin(value = "1", message = "Страховая сумма должна быть больше 0")
    @field:NotNull(message = "Поле 'sumInsured' не может быть пустым")
    var sumInsured: BigDecimal?,

    @Schema(description = "Периодичность платежей по полису", example = "ONCE_IN_MONTH")
    @field:NotBlank(message = "Поле 'paymentFrequency' не может быть пустым")
    @field:ValidEnum(
        enumClass = PaymentFrequency::class,
        message = "Недопустимое значение для PaymentFrequency"
    )
    val paymentFrequency: String?,

    @Schema(description = "Сумма платежа", example = "23424.34")
    @field:Digits(
        integer = 14,
        fraction = 2,
        message = "Максимальное кол-во цифр для суммы платежа: 14 перед точкой, 2 после"
    )
    @field:DecimalMin(value = "1", message = "Сумма платежа должна быть больше 0")
    @field:NotNull(message = "Поле 'paymentSum' не может быть пустым")
    val paymentSum: BigDecimal?,
)
