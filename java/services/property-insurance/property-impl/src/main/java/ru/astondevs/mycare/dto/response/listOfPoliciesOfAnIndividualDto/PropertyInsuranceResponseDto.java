package ru.astondevs.mycare.dto.response.listOfPoliciesOfAnIndividualDto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;
import lombok.Builder;

/**
 * DTO для
 * {@linkplain PropertyAgreementResponseDto PropertyInsuranceResponseDto представляет иформацию
 * об датах начала и окончания действия полисов}
 *
 * @author Ruslan Radevich
 */
@Builder
public record PropertyInsuranceResponseDto(

    @Schema(description = "Дата начала действия полиса", example = "2024-01-19")
    LocalDate startDate,

    @Schema(description = "Дата окончания действия полиса", example = "2025-01-19")
    LocalDate endDate

) {

}
