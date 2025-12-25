package ru.astondevs.mycare.dto.insuranceclaim

import io.swagger.v3.oas.annotations.media.Schema
import java.time.LocalDateTime
import java.util.UUID

data class ConstructionInstallationResponse(
    @Schema(description = "Уникальный идентификатор созданного заявления.")
    val claimId: UUID,

    @Schema(description = "Дата и время, когда заявление было подано в формате " +
            "\"YYYY-MM-DDTHH:MM:SSZ\".")
    var submissionDate: LocalDateTime,

    @Schema(description = "Сообщение, которое отображается пользователю после успешного " +
            "отправления заявления.")
    var message: String,
)