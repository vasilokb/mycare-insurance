package ru.astondevs.mycare.dto.response

import io.swagger.v3.oas.annotations.media.Schema
import ru.astondevs.mycare.dto.AddressDto
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.UUID
import ru.astondevs.mycare.model.entity.InsuranceClaim

/**
 * DTO для
 * [PrSr 6 - Посмотреть подробную информацию по заявке на выплату][InsuranceClaim]
 *
 * @author Nazar Darvesh
 */
data class ClaimDetailsResponseDTO(
    @field:Schema(
        description = "Уникальный идентификатор заявления на выплату",
        example = "123e4567-e89b-12d3-a456-426614174430"
    )
    val claimId: UUID?,

    @field:Schema(
        description = "Тип недвижимости, который может быть \"Здание\" или" +
                " \"Коммерческая недвижимость\" для юр. лица.", example = "COMMERCIAL_PROPERTY"
    )
    val propertyTypeDescription: String?,

    @field:Schema(
        description = "Объект, содержащий адрес недвижимости, связанный с заявкой",
        example = ""
    )
    val address: AddressDto?,

    @field:Schema(
        description = "Сумма выплаты по заявлению",
        example = "150000.00"
    )
    val claimAmount: BigDecimal?,

    @field:Schema(
        description = "Номер полиса.",
        example = "PRP-424010001"
    )
    val propertyInsuranceId: UUID?,

    @field:Schema(
        description = "Идентификатор страхового договора",
        example = "3857c1b5-17f8-4721-9156-3bd5f523155f"
    )
    val propertyAgreementId: UUID?,

    @field:Schema(
        description = "Дата инцидента",
        example = ""
    )
    val dateOfIncident: LocalDate?,

    @field:Schema(
        description = "Дата и время подачи заявки",
        example = ""
    )
    val dateOfClaim: LocalDateTime?,

    @field:Schema(
        description = "Статус заявки",
        example = "APPROVED"
    )
    val claimStatus: String?,

    @field:Schema(
        description = "Причина отклонения, если заявка отклонена",
        example = "Недостаточно доказательств повреждений"
    )
    val reasonForRejection: String?,

    @field:Schema(
        description = "Описание повреждений",
        example = "Повреждение крыши из-за града, выбитые окна и т.д."
    )
    val descriptionOfDamage: String?,

    @field:Schema(
        description = "Список документов, связанных с заявлением.",
        example = ""
    )
    val documents: MutableList<DocumentResponse?>?
)
