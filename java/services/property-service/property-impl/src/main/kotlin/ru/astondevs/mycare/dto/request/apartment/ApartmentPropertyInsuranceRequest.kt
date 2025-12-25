package ru.astondevs.mycare.dto.request.apartment

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import ru.astondevs.mycare.model.enums.InsuranceStatus
import ru.astondevs.mycare.model.enums.PaymentFrequency
import java.math.BigDecimal
import java.time.LocalDate

data class ApartmentPropertyInsuranceRequest(
    @field:Schema(
        description = "Стоимость страховки",
        example = "30000"
    )
    @field:NotNull(message = "Стоимость страховки не может быть пустой")
    val cost: BigDecimal?,

    @field:Schema(
        description = "Дата начала действия полиса",
        example = "30-03-2025"
    )
    @field:NotNull(message = "Дата начала действия полиса не может быть пустой")
    val startDate: LocalDate?,

    @field:Schema(
        description = "Дата окончания действия полиса",
        example = "20-06-2024"
    )
    @field:NotNull(message = "Дата окончания действия полиса не может быть пустой")
    val endDate: LocalDate?,

    @field:Schema(
        description = "Страховая сумма",
        example = "1500000"
    )
    val sumInsured: BigDecimal?,

    @field:Schema(
        description = "Сумма платежа",
        example = "15000"
    )
    @field:NotNull(message = "Поле paymentSum не может быть пустым")
    val paymentSum: BigDecimal?,

    @field:Schema(
        description = "Статус страховки",
        example = "PENDING"
    )
    @field:NotNull(message = "Поле InsuranceStatus не может быть пустым")
    val insuranceStatus: InsuranceStatus?,

    @field:Schema(
        description = "Периодичность платежей по полису",
        example = "ONCE_IN_MONTH"
    )
    @field:NotNull(message = "Поле paymentFrequency не может быть пустым")
    val paymentFrequency: PaymentFrequency?,

    @field:Schema(
        description = "Страховка ли от кражи",
        example = "true"
    )
    @field:NotNull(message = "Поле risksTheft не может быть пустым")
    val risksTheft: Boolean,

    @field:Schema(
        description = "Страховка ли от пожара",
        example = "false"
    )
    @field:NotNull(message = "Поле risksFire не может быть пустым")
    val risksFire: Boolean,

    @field:Schema(
        description = "Страховка ли от затопления",
        example = "false"
    )
    @field:NotNull(message = "Поле risksFlooding не может быть пустым")
    val risksFlooding: Boolean,

    @field:Schema(
        description = "Страховка ли от стихийных бедствий",
        example = "true"
    )
    @field:NotNull(message = "Поле risksDisasters не может быть пустым")
    val risksDisasters: Boolean,

    @field:Schema(
        description = "URL документа или путь к документу, который был загружен пользователем.",
        example = "https://example.com/document.jpg"
    )
    @field:NotBlank(message = "Поле documents не может быть пустым")
    val documents: String?
)
