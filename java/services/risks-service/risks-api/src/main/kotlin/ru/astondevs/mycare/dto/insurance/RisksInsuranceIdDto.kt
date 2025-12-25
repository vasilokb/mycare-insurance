package ru.astondevs.mycare.dto.insurance

import io.swagger.v3.oas.annotations.media.Schema
import java.util.UUID

/**
 * Дто, которое возвращает Id успешно добавленной или обновлённой заявки
 *
 * @author Azimov Ruslan
 */
@Schema(description = "Дто которое возвращает Id успешно добавленной или обновлённой заявки")
class RisksInsuranceIdDto(

    @Schema(description = "Id созданной или обновленной заявки", example = "022eb06b-fbb3-4512-bc76-7fb49fda9eab")
    val riskInsuranceId: UUID
)
