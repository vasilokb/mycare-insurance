package ru.astondevs.mycare.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.UUID;
import lombok.Builder;
import ru.astondevs.mycare.model.entity.TravelInsurance;

/**
 * DTO для
 * {@linkplain TravelInsurance TrSr 2 - Создание договора туристического страхования}
 *
 * @author Nazar Darvesh
 */
@Builder
public record CreateAgreementResponse(
    @Schema(description = "UUID заявки страхования")
    UUID travelAgreementId
) {

}
