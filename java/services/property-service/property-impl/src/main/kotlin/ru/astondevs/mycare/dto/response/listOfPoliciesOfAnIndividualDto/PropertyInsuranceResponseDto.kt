package ru.astondevs.mycare.dto.response.listOfPoliciesOfAnIndividualDto

import io.swagger.v3.oas.annotations.media.Schema
import java.time.LocalDate

/**
 * DTO для
 * [PropertyInsuranceResponseDto представляет иформацию][PropertyAgreementResponseDto]
 *
 * @author Ruslan Radevich
 */
data class PropertyInsuranceResponseDto(
    @field:Schema(
        description = "Дата начала действия полиса",
        example = "2024-01-19"
    )
    val startDate: LocalDate?,

    @field:Schema(
        description = "Дата окончания действия полиса",
        example = "2025-01-19"
    )
    val endDate: LocalDate?

)
