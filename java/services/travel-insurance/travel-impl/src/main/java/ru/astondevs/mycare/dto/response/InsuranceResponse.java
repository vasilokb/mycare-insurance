package ru.astondevs.mycare.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.UUID;
import lombok.Builder;
import ru.astondevs.mycare.model.entity.TravelInsurance;

/**
 * DTO для
 * {@linkplain TravelInsurance} обозначающая создания заявки
 *
 * @author Nazar Darvesh
 */
@Builder
public record InsuranceResponse(
    @Schema(description = "UUID заявки страхования",
    example = "789e4567-e89b-12d3-a456-426614174000")
    UUID travelInsuranceId
) {

}
