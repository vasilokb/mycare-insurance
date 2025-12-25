package ru.astondevs.mycare.dto.riskagreement

import io.swagger.v3.oas.annotations.media.Schema
import java.util.UUID

/**
 * Dto для ответа на создание договора
 *
 * @author Artyom Karpuk
 */
data class RiskAgreementResponseDto(

    @Schema(description = "Id договора")
    val riskAgreementId: UUID?,
)
