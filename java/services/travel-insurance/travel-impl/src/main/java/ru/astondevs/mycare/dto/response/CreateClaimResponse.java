package ru.astondevs.mycare.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.UUID;
import lombok.Builder;
import ru.astondevs.mycare.model.entity.TravelInsurance;

/**
 * DTO для
 * {@linkplain TravelInsurance TrSr 3 - Отправить заявление на получение страховой выплаты (Путешествия)}
 *
 * @author Nazar Darvesh
 */
@Builder
public record CreateClaimResponse(
    @Schema(description = "UUID заявки страхования")
    UUID travelClaimId
) {

}
