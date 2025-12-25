package ru.astondevs.mycare.dto.insurance

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotNull
import ru.astondevs.mycare.model.enums.InsuranceStatus

/**
 * Dto для изменения заявки на оформление полиса страхования грузов (отклонение/одобрение)
 *
 * @author Evgeniy Rusakov
 */
@Schema(description = "Dto для изменения заявки на оформление полиса страхования грузов (отклонение/одобрение)")
class RiskInsuranceUpdateStatusDto(

    @NotNull(message = "Статус заявки не может быть null")
    @Schema(description = "Статус заявки", example = "PENDING")
    val insuranceStatus: InsuranceStatus,

    @Schema(description = "Описание причин отказа", example = "Стоимость груза слишком мала")
    val rejectionReport: String
)
