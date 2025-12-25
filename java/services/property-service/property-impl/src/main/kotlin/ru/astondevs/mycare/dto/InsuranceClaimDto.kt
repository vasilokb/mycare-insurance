package ru.astondevs.mycare.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import ru.astondevs.mycare.model.enums.InsuranceStatus
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.UUID

@Schema(description = "DTO страхового требования")
data class InsuranceClaimDto(
    @field:NotNull(message = "Поле claimId не может быть пустым")
    @Schema(description = "Уникальный идентификатор требования")
    var claimId: UUID? = null,

    @field:NotNull(message = "Идентификатор страхового договора не может быть null")
    @Schema(
        description = "Идентификатор страхового договора",
        example = "3857c1b5-17f8-4721-9156-3bd5f523155f"
    )
    var propertyAgreementId: UUID?  = null,

    @field:NotNull(message = "Поле claimAmount не может быть пустым")
    @Schema(description = "Сумма требования")
    var claimAmount: BigDecimal?  = null,

    @field:NotBlank(message = "Поле descriptionOfDamage не может быть пустым")
    @Schema(description = "Описание повреждений, связанных с требованием")
    var descriptionOfDamage: String?  = null,

    @field:NotNull(message = "Поле dateOfIncident не может быть пустым")
    @Schema(description = "Дата инцидента, по которому сделано требование")
    var dateOfIncident: LocalDate?  = null,

    @field:NotNull(message = "Поле dateOfClaim не может быть пустым")
    @Schema(description = "Дата создания требования")
    var dateOfClaim: LocalDateTime?  = null,

    @field:NotNull(message = "Поле claimStatus не может быть пустым")
    @Schema(description = "Статус требования")
    var claimStatus: InsuranceStatus?  = null,

    @Schema(description = "Причина отклонения требования")
    var reasonForRejection: String?  = null
)
