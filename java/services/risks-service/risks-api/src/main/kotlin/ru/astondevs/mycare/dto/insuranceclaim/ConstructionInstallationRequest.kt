package ru.astondevs.mycare.dto.insuranceclaim

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.Valid
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive
import ru.astondevs.mycare.dto.shared.ClaimDocumentDto
import java.math.BigDecimal
import java.time.LocalDate
import java.util.UUID

/**
 * Данные для отправки заявления на получение страховой выплаты по страхованию строительно-монтажных работ
 *
 * @author Valerii Remizov
 */
data class ConstructionInstallationRequest (
    @Schema(
        description = "Уникальный идентификатор договора страхования," +
                "генерируемый по правилам формирования номера договора",
        type = "string",
        format = "uuid",
        example = "b878eb6f-22f2-4666-a058-753e9d5ce4d8")
    @field:NotNull(message = "Поле 'riskAgreementId' не может быть пустым")
    val riskAgreementId: UUID,

    @Schema(description = "Сумма, которую заявитель запрашивает в качестве страховой выплаты.",
            example = "420.69",
            maxLength = 15)
    @field:Positive(message = "Сумма выплаты должна быть больше нуля")
    @field:NotNull(message = "Поле 'claimAmount' не может быть пустым")
    val claimAmount: BigDecimal,

    @Schema(
        description = "Подробное описание повреждений, полученных в результате инцидента.",
        example = "В регионе прорвало дамбу вследствие этого затопило объект строительства," +
                "что повлекло за собой порчу объекта и строительной техники и т д.",
        maxLength = 2000
    )
    @field:NotBlank(message = "Поле 'descriptionOfDamage' не может быть пустым")
    val descriptionOfDamage: String,

    @Schema(
        description = "Дата инцидента в формате YYYY-MM-DD.",
        example = "2025-03-26",
        type = "string",
        format = "YYYY-MM-DD"
    )
    @field:NotNull(message = "Поле 'dateOfIncident' не может быть пустым")
    val dateOfIncident: LocalDate,

    @Schema(
        description = "Массив документов, прикрепленных к заявлению. Каждый объект документа должен содержать тип," +
                "название и содержимое."
    )
    @field:NotNull(message = "Поле 'documents' не может быть пустым")
    @Valid
    val documents: List<ClaimDocumentDto>,
    )