package ru.astondevs.mycare.repository;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import ru.astondevs.mycare.model.entity.TravelAgreement;
import ru.astondevs.mycare.model.entity.TravelClaim;
import ru.astondevs.mycare.util.ConstantUtil;

public class TravelClaimRepositoryTest extends IntegrationTest {

    @Autowired
    private TravelAgreementRepository agreementRepository;

    @Autowired
    private TravelClaimRepository claimRepository;

    @Test
    @DisplayName("При сохранении TravelClaim с некорректной датой инцидента должно возникать исключение")
    void saveTravelClaim_whenInvalidDateOfIncident_shouldThrowException() {
        TravelAgreement agreement = agreementRepository.findById(ConstantUtil.AGREEMENT_ID).orElse(null);

        assertNotNull(agreement);

        TravelClaim travelClaim = new TravelClaim(
            ConstantUtil.TRAVEL_CLAIM_ID,
            agreement,
            ConstantUtil.CLAIM_AMOUNT,
            ConstantUtil.CLAIM_DESCRIPTION_OF_DAMAGE,
            ConstantUtil.CLAIM_INVALID_DATE_OF_INCIDENT,
            ConstantUtil.CLAIM_DATE,
            ConstantUtil.INSURANCE_STATUS,
            ConstantUtil.CLAIM_REASON_FOR_REJECTION,
            new ArrayList<>()
        );

        assertThrows(DataIntegrityViolationException.class,
            () -> claimRepository.saveAndFlush(travelClaim));
    }
}
