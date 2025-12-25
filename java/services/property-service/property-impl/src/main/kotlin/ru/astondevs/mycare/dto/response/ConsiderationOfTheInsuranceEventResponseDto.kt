package ru.astondevs.mycare.dto.response

import io.swagger.v3.oas.annotations.media.Schema
import ru.astondevs.mycare.model.enums.InsuranceStatus
import java.util.*

/**
 * "Результат рассмотрения сотрудником СК заявки на выплату страхового возмещения отношении квартиры
 * Страница документации: PrSr 4 - (Ф/л) Рассмотрение страхового случая сотрудником компании
 *
 * @author Ruslan Radevich
 */
data class ConsiderationOfTheInsuranceEventResponseDto(
    @field:Schema(
        description = "Статус заявки",
        example = "APPROVED или REJECTED"
    )
    val claimStatus: InsuranceStatus?,

    @field:Schema(description = "Дата рассмотрения заявки")
    val reviewDate: String?,

    @field:Schema(
        description = "Идентификатор страхового договора",
        example = "3857c1b5-17f8-4721-9156-3bd5f523155f"
    )
    val claimId: UUID?
)
