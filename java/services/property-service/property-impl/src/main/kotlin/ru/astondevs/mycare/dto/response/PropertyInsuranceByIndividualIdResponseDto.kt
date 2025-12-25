package ru.astondevs.mycare.dto.response

import io.swagger.v3.oas.annotations.media.Schema
import ru.astondevs.mycare.model.enums.InsuranceStatus
import ru.astondevs.mycare.model.enums.PaymentFrequency
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.*

/**
 * Dto для получения списка заявок на оформление полиса по id пользователя
 *
 * @author Ruslan Radevich
 */
data class PropertyInsuranceByIndividualIdResponseDto(
    @field:Schema(description = "Уникальный id страховки")
    val propertyInsuranceId: UUID?,

    @field:Schema(description = "Уникальный id адреса")
    val addressId: UUID?,

    @field:Schema(description = "Статус страховки")
    val insuranceStatus: InsuranceStatus?,

    @field:Schema(description = "Уникальный id пользователя")
    val individualId: UUID?,

    @field:Schema(description = "id продленной заявки")
    val parentInsuranceId: UUID?,

    @field:Schema(description = "Стоимость страховки")
    val sumInsured: BigDecimal?,

    @field:Schema(description = "Страховка ли от кражи")
    val risksTheft: Boolean,

    @field:Schema(description = "Страховка ли от пожара")
    val risksFire: Boolean,

    @field:Schema(description = "Страховка ли от затопления")
    val risksFlooding: Boolean,

    @field:Schema(description = "Страховка ли от стихийных бедствий")
    val risksDisasters: Boolean,

    @field:Schema(description = "Дата и время подачи заявления")
    val creationDate: LocalDateTime?,

    @field:Schema(description = "Дата начала действия полиса")
    val startDate: LocalDate?,

    @field:Schema(description = "Дата окончания действия полиса")
    val endDate: LocalDate?,

    @field:Schema(description = "Периодичность платежей по полису")
    val paymentFrequency: PaymentFrequency?,

    @field:Schema(description = "Стоимость страховки")
    val cost: BigDecimal?,

    @field:Schema(description = "Сумма платежа")
    val paymentSum: BigDecimal?,

    @field:Schema(description = "Письмо с причинами отказа")
    val rejectionReport: String?

)
