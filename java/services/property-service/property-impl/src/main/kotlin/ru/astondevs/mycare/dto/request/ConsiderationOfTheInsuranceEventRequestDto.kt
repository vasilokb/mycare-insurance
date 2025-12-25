package ru.astondevs.mycare.dto.request

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import ru.astondevs.mycare.model.enums.DocumentType
import ru.astondevs.mycare.model.enums.InsuranceStatus
import java.math.BigDecimal
import java.time.LocalDate
import java.util.*

/**
 * "Рассмотрение сотрудником СК заявки на выплату страхового возмещения отношении квартиры
 * Страница документации: PrSr 4 - (Ф/л) Рассмотрение страхового случая сотрудником компании
 *
 * @author Ruslan Radevich
 */
data class ConsiderationOfTheInsuranceEventRequestDto(
    @field:Schema(
        description = "Идентификатор страхового договора",
        example = "3857c1b5-17f8-4721-9156-3bd5f523155f"
    ) 
    @field:NotNull(message = "Идентификатор страхового договора не может быть null")
    val propertyAgreementId: UUID?,

    @field:Schema(
        description = "Идентификатор страхового договора",
        example = "3857c1b5-17f8-4721-9156-3bd5f523155f"
    ) 
    @field:NotNull(message = "Идентификатор требования не может быть null")
    val claimId: UUID?,

    @field:Schema(
        description = "Сумма выплаты по заявлению",
        example = "150000.00"
    ) 
    @field:NotBlank(message = "Не может быть null, не пустая и не содержит только пробелы")
    val claimAmount: BigDecimal?,

    @field:Schema(
        description = "Описание повреждений",
        example = "Повреждение крыши из-за града, выбитые окна и т.д."
    ) 
    @field:NotBlank(message = "Не может быть null, не пустая и не содержит только пробелы")
    val descriptionOfDamage: String?,

    @field:Schema(
        description = "Дата инцидента",
        example = "2024-07-15"
    ) 
    @field:NotBlank(message = "Не может быть null, не пустая и не содержит только пробелы")
    val dateOfIncident: LocalDate?,

    @field:Schema(
        description = "Статус заявки",
        example = "APPROVED"
    ) 
    @field:NotBlank(message = "Не может быть null, не пустая и не содержит только пробелы")
    val claimStatus: InsuranceStatus?,

    @field:Schema(description = "Письмо с причинами отказа") @param:Schema(
        description = "Письмо с причинами отказа"
    ) 
    val reasonForRejection: String?,

    @field:Schema(
        description = "Тип документа",
        example = "PHOTOGRAPH"
    ) 
    @field:NotBlank(message = "Не может быть null, не пустая и не содержит только пробелы")
    val documentType: DocumentType?,

    @field:Schema(
        description = "Url документа",
        example = "https://example.com/documents/inspection_report.pdf"
    )
    @field:NotBlank(message = "Не может быть null, не пустая и не содержит только пробелы")
    val documentUrl: String?,

    @field:Schema(
        description = "Название документа",
        example = "photo1.jpg"
    )
    @field:NotBlank(message = "Не может быть null, не пустая и не содержит только пробелы")
    val documentName: String?
)
