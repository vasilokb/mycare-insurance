package ru.astondevs.mycare.util;

import java.time.LocalDateTime;
import ru.astondevs.mycare.dto.InsuranceClaimDto;
import ru.astondevs.mycare.dto.request.ClaimDocumentRequest;
import ru.astondevs.mycare.dto.request.InsuranceClaimRequest;

public class InsuranceClaimTestUtil {

    public static ClaimDocumentRequest getClaimDocumentRequest() {
        return ClaimDocumentRequest.builder()
            .documentType(ConstUtil.TEST_DOCUMENT_TYPE)
            .documentName(ConstUtil.TEST_DOCUMENT_NAME)
            .documentUrl(ConstUtil.TEST_DOCUMENT_URL)
            .build();
    }

    public static InsuranceClaimRequest getInsuranceClaimRequest() {
        return InsuranceClaimRequest.builder()
            .propertyAgreementId(ConstUtil.TEST_PROPERTY_AGREEMENT_ID)
            .claimAmount(ConstUtil.TEST_CLAIM_AMOUNT)
            .descriptionOfDamage(ConstUtil.TEST_DESCRIPTION_OF_DAMAGE)
            .dateOfIncident(ConstUtil.TEST_DATE_OF_INCIDENT)
            .documents(getClaimDocumentRequest())
            .build();
    }

    public static InsuranceClaimDto getInsuranceClaimDto() {
        return InsuranceClaimDto.builder()
            .claimId(ConstUtil.TEST_CLAIM_ID)
            .propertyAgreementId(ConstUtil.TEST_PROPERTY_AGREEMENT_ID)
            .claimAmount(ConstUtil.TEST_CLAIM_AMOUNT)
            .descriptionOfDamage(ConstUtil.TEST_DESCRIPTION_OF_DAMAGE)
            .dateOfIncident(ConstUtil.TEST_DATE_OF_INCIDENT)
            .dateOfClaim(LocalDateTime.now())
            .claimStatus(ConstUtil.TEST_CLAIM_STATUS)
            .build();
    }

    public static InsuranceClaimRequest getInvalidInsuranceClaimRequest() {
        return InsuranceClaimRequest.builder()
            .propertyAgreementId(null)
            .claimAmount(null)
            .descriptionOfDamage(null)
            .dateOfIncident(null)
            .documents(null)
            .build();
    }
}
