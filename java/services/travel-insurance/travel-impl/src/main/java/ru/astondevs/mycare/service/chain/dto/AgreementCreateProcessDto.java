package ru.astondevs.mycare.service.chain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.model.entity.TravelAgreement;

/**
 * DTO для TrSr 2 - Создание договора туристического страхования, используется в
 * AgreementCreateChain
 *
 * @author Nazar Darvesh
 */
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AgreementCreateProcessDto {

    @Schema(description = "id заявления")
    private UUID travelInsuranceId;

    @Schema(description = "Договор страхования путешествия")
    private TravelAgreement travelAgreement;

    @Schema(description = "Номер договора")
    private String agreementNumber;
}
