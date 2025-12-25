package ru.astondevs.mycare.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.dto.AddressDto;
import ru.astondevs.mycare.model.entity.InsuranceClaim;

/**
 * DTO для
 * {@linkplain InsuranceClaim PrSr 5 - Посмотреть отправленные заявления на получение страховой
 * выплаты (Недвижимость физ. лица)}
 *
 * @author Nazar Darvesh
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InsuranceClaimResponse {

    private UUID claimId;

    private String propertyTypeDescription;

    private AddressDto address;

    private BigDecimal claimAmount;

    private UUID propertyInsuranceId;

    private UUID propertyAgreementId;

    private LocalDate dateOfIncident;

    private LocalDateTime dateOfClaim;

    private String claimStatus;

    private String reasonForRejection;
}
