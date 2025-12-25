package ru.astondevs.mycare.dto.request.house

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotNull
import java.math.BigDecimal
import java.time.LocalDate

data class IndividualHousePropertyRequest(
    @field:Schema(description = "Стоимость страховки")
    @field:NotNull(message = "Стоимость страховки не может быть пустой")
    val cost: BigDecimal?,

    @field:Schema(description = "Дата начала действия полиса")
    @field:NotNull(message = "Дата начала действия полиса не может быть пустой")
    val startDate: LocalDate?,

    @field:Schema(description = "Дата окончания действия полиса")
    @field:NotNull(message = "Дата окончания действия полиса не может быть пустой")
    val endDate: LocalDate?,

    @field:Schema(description = "Страховая сумма")
    val sumInsured: BigDecimal?,

    @field:Schema(description = "Сумма платежа")
    @field:NotNull(message = "Поле paymentSum не может быть пустым")
    val paymentSum: BigDecimal?
) 