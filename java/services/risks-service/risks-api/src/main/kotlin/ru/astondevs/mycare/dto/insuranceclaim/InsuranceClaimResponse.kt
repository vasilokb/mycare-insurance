package ru.astondevs.mycare.dto.insuranceclaim

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.Positive
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.UUID
import ru.astondevs.mycare.dto.claimdocument.ClaimDocumentResponse
import ru.astondevs.mycare.model.enums.ClaimStatusType

/**
 * Dto для предоставления информации о заявлении на страховую выплату
 *
 * @author Aleksandr Bratchin
 */
data class InsuranceClaimResponse(

    @Schema(description = "Id заявления")
    val claimId: UUID,

    @Schema(description = "Id договора страхования, по которому подано заявление")
    val riskAgreementId: UUID,

    @Schema(description = "Сумма выплаты")
    @field:Positive(message = "Сумма выплаты должна быть положительным числом")
    val claimAmount: BigDecimal,

    @Schema(description = "Описание повреждений")
    val descriptionOfDamage: String,

    @Schema(description = "Дата инцидента")
    val dateOfIncident: LocalDate,

    @Schema(description = "Дата и время подачи заявки на страховую выплату")
    val dateOfClaim: LocalDateTime,

    @Schema(description = "Статус заявки")
    val claimStatus: ClaimStatusType,

    @Schema(description = "Причина отклонения (если статус заявки = REJECTED)")
    val reasonForRejection: String?,

    @Schema(description = "Документы, подтверждающие инцидент")
    val documents: List<ClaimDocumentResponse> = emptyList(),
)
