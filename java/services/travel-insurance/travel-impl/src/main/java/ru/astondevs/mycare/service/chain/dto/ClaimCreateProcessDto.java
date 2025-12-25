package ru.astondevs.mycare.service.chain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.dto.request.TravelClaimRequest;
import ru.astondevs.mycare.model.entity.TravelAgreement;
import ru.astondevs.mycare.model.entity.TravelClaim;
import ru.astondevs.mycare.model.entity.TravelClaimDocument;

/**
 * DTO для TrSr 3 - Отправить заявление на получение страховой выплаты (Путешествия), используется в
 * TravelClaimCreateChain
 *
 * @author Nazar Darvesh
 */
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClaimCreateProcessDto {

    @Schema(description = "Входящие данные запроса на сохранение заявления на страховую выплату")
    private TravelClaimRequest travelClaimRequest;

    @Schema(description = "Заявление на страховую выплату")
    private TravelClaim travelClaim;

    @Schema(description = "Документы прикрепленные к заявлению на страховую выплату")
    private TravelClaimDocument travelClaimDocument;

    @Schema(description = "Договор страхования")
    private TravelAgreement agreement;
}
