package ru.astondevs.mycare.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.UUID;
import lombok.Builder;
import ru.astondevs.mycare.model.enums.InsuranceStatus;


/**
 * "Результат рассмотрения сотрудником СК заявки на выплату страхового возмещения отношении квартиры
 * Страница документации: PrSr 4 - (Ф/л) Рассмотрение страхового случая сотрудником компании
 *
 * @author Ruslan Radevich
 */
@Builder
public record ConsiderationOfTheInsuranceEventResponseDto(

    @Schema(description = "Статус заявки", example = "APPROVED или REJECTED")
    InsuranceStatus claimStatus,

    @Schema(description = "Дата рассмотрения заявки")
    String reviewDate,

    @Schema(description = "Идентификатор страхового договора",
        example = "3857c1b5-17f8-4721-9156-3bd5f523155f")
    UUID claimId

) {

}
