package ru.astondevs.mycare.dto.insuranceclaim

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.Valid
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotEmpty
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive
import ru.astondevs.mycare.model.enums.DocumentType
import java.math.BigDecimal
import java.time.LocalDate
import java.util.UUID

/**
 * DTO для создания заявления на получение страховой выплаты (Грузов)
 *
 * @author Artyom Karpuk
 */
data class InsuranceClaimCargoCreationRequest (

    @field:NotNull(message = "Поле riskAgreementId не может быть пустым")
    @Schema(description = "Id договора", example = "RSK-123090001")
    val riskAgreementId: UUID?,

    @field:NotNull(message = "Поле claimAmount не может быть пустым")
    @field:Positive(message = "Поле claimAmount должно быть положительным")
    @Schema(description = "Сумма страховой выплаты", example = "1500000")
    val claimAmount: BigDecimal?,

    @field:NotBlank(message = "Поле descriptionOfDamage не может быть пустым")
    @field:Schema(description = "Описание повреждений", example = "Порча груза в результате наводнения в регионе и т д.")
    val descriptionOfDamage: String?,

    @field:NotNull(message = "Поле dateOfIncident не может быть пустым")
    @Schema(description = "Дата инцидента, приведшего к страховой выплате", example = "2024-06-15")
    val dateOfIncident: LocalDate?,

    @field:Valid
    @field:NotEmpty(message = "Список документов не может быть пустым")
    @Schema(description = "Документы, подтверждающие инцидент")
    var documents: List<ClaimDocumentRequest>?,
){
    data class ClaimDocumentRequest (

        @NotNull(message = "Поле documentType не может быть пустым")
        @field:Schema(description = "Тип документа", example = "PHOTOGRAPH")
        val documentType: DocumentType?,

        @field:NotBlank(message = "Поле documentName не может быть пустым")
        @Schema(description = "Название документа", example = "damage_photo.jpg")
        val documentName: String?,

        @field:NotBlank(message = "Поле documentUrl не может быть пустым")
        @Schema(description = "URL документа", example = "https://example.com/documents/damage_photo.jpg")
        var documentUrl: String?
    )
}
