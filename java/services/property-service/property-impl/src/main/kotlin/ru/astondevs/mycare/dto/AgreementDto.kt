package ru.astondevs.mycare.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import ru.astondevs.mycare.model.enums.PaymentStatus
import ru.astondevs.mycare.model.entity.Agreement
import java.time.LocalDate
import java.util.UUID

/**
 * DTO для [Agreement]
 *
 * @author Vladislav Averin
 */
@Schema(description = "Сущность полиса страхования")
data class AgreementDto(
    @Schema(description = "id полиса страхования")
    @field:NotNull(message = "UUID agreementId не может быть пустым")
    var propertyAgreementId: UUID? = null,

    @Schema(description = "номер страхования")
    @field:NotBlank(message = "Номер полиса не может быть пустым")
    var agreementNumber: String? = null,

    @Schema(description = "Дата полиса страхования")
    @field:NotNull(message = "Дата полиса не может быть пустой")
    var date: LocalDate? = null,

    @Schema(description = "Является ли договор действующим")
    var isActive: Boolean = false,

    @Schema(description = "Статус оплаты полиса")
    @field:NotNull(message = "Поле paymentStatus не может быть пустым")
    var paymentStatus: PaymentStatus? = null,
)
