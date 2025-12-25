package ru.astondevs.mycare.dto.request

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import java.math.BigDecimal
import java.time.LocalDate
import java.util.*

/**
 * Форма заявки для получения страховой выплаты по страховке дома или квартиры
 * Страница документации: PrSr 3 - Отправить заявление на получение страховой выплаты (Дом и Квартира)
 *
 * @author Pavel Zhykhar
 */
data class InsuranceClaimRequest (
    @Schema(
        description = "Идентификатор страхового договора",
        example = "3857c1b5-17f8-4721-9156-3bd5f523155f"
    )
    @field:NotNull(message = "Идентификатор страхового договора не может быть null")
    var propertyAgreementId: UUID? = null,

    @Schema(description = "Сумма требования", example = "550.5")
    @field:NotNull(message = "Поле claimAmount не может быть пустым")
    var claimAmount: BigDecimal? = null,

    @Schema(
        description = "Описание повреждений, связанных с требованием",
        example = "Затопили соседи сверху"
    )
    @field:NotBlank(message = "Поле descriptionOfDamage не может быть пустым")
    var descriptionOfDamage: String? = null,

    @Schema(description = "Дата инцидента, по которому сделано требование")
    @field:NotNull(message = "Поле dateOfIncident не может быть пустым")
    var dateOfIncident: LocalDate? = null,

    @Schema(description = "Список документов физ. лица")
    @field:NotNull(message = "Поле documents не может быть пустым")
    var documents: ClaimDocumentRequest? = null,
)
