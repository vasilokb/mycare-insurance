package ru.astondevs.mycare.dto.insuranceclaim

import io.swagger.v3.oas.annotations.media.Schema
import java.util.UUID

/**
 * DTO для отправки id созданного заявления на получение страховой выплаты (Грузов)
 *
 * @author Artyom Karpuk
 */
data class InsuranceClaimCargoCreationResponse (

    @Schema(description = "id заявления на выплату")
    var claimId: UUID?
)
