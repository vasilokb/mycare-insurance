package ru.astondevs.mycare.dto.riskagreement

import com.fasterxml.jackson.annotation.JsonFormat
import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.Valid
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive
import ru.astondevs.mycare.dto.shared.ClaimDocumentDto
import ru.astondevs.mycare.dto.validate.enums.ValidEnum
import ru.astondevs.mycare.model.enums.ClaimStatusType
import java.math.BigDecimal
import java.time.LocalDate

data class InsuranceClaimReviewRequestDto(
    @Schema(description = "Сумма страховой выплаты", maxLength = 15,  example = "100000.00")
    @field:Positive(message = "Сумма должна быть больше нуля")
    @field:NotNull(message = "Сумма страховой выплаты не может быть пустой")
    val claimAmount: BigDecimal,

    @Schema(
        description = "Подробное описание повреждений, полученных в результате инцидента",
        maxLength = 2000,
        example = "Повреждение объекта строительства в результате ...")
    @field:NotBlank(message = "Описание повреждений не может быть пустым")
    val descriptionOfDamage: String,

    @Schema(description = "Дата инцидента", maxLength = 10, type = "string", example = "15-07-2024")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    @field:NotNull(message = "Дата инцидента не может быть пустой")
    val dateOfIncident: LocalDate,

    @Schema(description = "Дата оформления заявки", maxLength = 23, type = "string", example = "16-07-2024")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    @field:NotNull(message = "Дата оформления заявки не может быть пустой")
    val dateOfClaim: LocalDate,

    @Schema(description = "Статус заявки", example = "APPROVED")
    @field:NotBlank(message = "Поле 'claimStatus' не может быть пустым")
    @field:ValidEnum(
        enumClass = ClaimStatusType::class,
        message = "Недопустимое значение для claimStatus"
    )
    val claimStatus: String,

    @Schema(description = "Мотивированное суждение с причиной отказа", maxLength = 2000, example = "-")
    val reasonForRejection: String?,

    @Valid
    @Schema(description = "Массив документов, прикрепленных к заявке")
    @field:NotNull(message = "Массив документов не может быть пустым")
    val documents: List<ClaimDocumentDto>,
)
