package ru.astondevs.mycare.dto.shared

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank
import ru.astondevs.mycare.dto.validate.enums.ValidEnum
import ru.astondevs.mycare.model.enums.PaymentStatus
import java.time.LocalDate

data class RiskAgreementDto(
    @Schema(description = "Номер полиса", example = "RSK-223090003")
    @field:NotBlank(message = "Номер полиса не может быть пустым")
    val agreementNumber: String,

    @Schema(description = "Дата полиса", example = "01-09-2023")
    @field:NotBlank(message = "Дата полиса не может быть пустой")
    val date : LocalDate,

    @Schema(description = "Статус договора (является ли полис действующим)", example = "true")
    @field:NotBlank(message = "Статус договора не может быть пустым")
    val isActive: Boolean,

    @Schema(description = "Статус оплаты полиса", example = "PAID")
    @field:ValidEnum(
        enumClass =  PaymentStatus::class,
        message = "Недопустимое значение для PaymentStatus"
    )
    val paymentStatus: PaymentStatus,
)
