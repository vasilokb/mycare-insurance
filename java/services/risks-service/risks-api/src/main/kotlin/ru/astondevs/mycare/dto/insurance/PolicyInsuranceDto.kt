package ru.astondevs.mycare.dto.insurance

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive
import ru.astondevs.mycare.model.entity.RiskInsurance
import ru.astondevs.mycare.model.enums.InsuranceStatus
import ru.astondevs.mycare.model.enums.PaymentFrequency
import ru.astondevs.mycare.model.enums.ProgramType
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.UUID

/**
 * Заявка на полис по страхованию рисков
 *
 * @author Aleksandr Vasilev
 */
data class PolicyInsuranceDto (

    @Schema(description = "ID заявления")
    @field:NotNull(message = "Поле 'risk_insurance_id' не может быть пустым")
    val riskInsuranceId: UUID?,

    @Schema(description = "ID компании")
    @field:NotNull(message = "Поле 'companyId' не может быть пустым")
    val companyId: UUID?,

    @Schema(description = "Стоимость полиса\n" +
            "(цена, за которую страхователь приобретает полис)")
    @field:Positive(message = "стоимость полиса должна быть больше нуля ")
    @field:NotNull(message = "Поле 'cost' не может быть пустым")
    val cost: BigDecimal?,

    @Schema(description = "Дата подачи заявления")
    @field:NotNull(message = "Поле 'creationDate' не может быть пустым")
    val creationDate: LocalDateTime?,

    @Schema(description = "Отметка, является ли заявление удаленным пользователем. ")
    @field:NotNull(message = "Поле 'isDeleted' не может быть пустым")
    val isDeleted: Boolean?,

    @Schema(description = "Дата начала действия полиса")
    @field:NotNull(message = "Поле 'startDate' не может быть пустым")
    val startDate: LocalDate?,

    @Schema(description = "Дата окончания действия полиса")
    @field:NotNull(message = "Поле 'endDate' не может быть пустым")
    val endDate: LocalDate?,

    @Schema(description = "ID компании из таблицы company user-service")
    @field:NotNull(message = "Поле 'insuranceStatus' не может быть пустым")
    val insuranceStatus: InsuranceStatus?,

    @Schema(description = "Идентификационный номер продленной заявки")
    val parentInsuranceId: RiskInsurance?,

    @Schema(description = "Описание причин отказа")
    val rejectionReport: String?,

    @Schema(description = "Страховая сумма")
    @field:NotNull(message = "Поле 'sumInsured' не может быть пустым")
    val sumInsured: BigDecimal?,

    @Schema(description = "Периодичность  платежей по полису")
    @field:NotNull(message = "Поле 'paymentFrequency' не может быть пустым")
    val paymentFrequency: PaymentFrequency?,

    @Schema(description = "Сумма платежа")
    @field:NotNull(message = "Поле 'paymentSum' не может быть пустым")
    val paymentSum: BigDecimal?,

    @Schema(description = "Тип программы страхования рисков")
    @field:NotNull(message = "Поле 'programType' не может быть пустым")
    val programType: ProgramType?,
    )