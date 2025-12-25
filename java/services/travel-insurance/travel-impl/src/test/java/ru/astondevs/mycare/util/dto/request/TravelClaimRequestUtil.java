package ru.astondevs.mycare.util.dto.request;

import java.util.Collections;
import java.util.List;
import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.request.TravelClaimDocumentRequest;
import ru.astondevs.mycare.dto.request.TravelClaimRequest;
import ru.astondevs.mycare.util.ConstantUtil;

/**
 * Утильный класс для создания DTO {@linkplain TravelClaimRequest} в тестах
 *
 * @author Evgeniy Rusakov
 */
@UtilityClass
public class TravelClaimRequestUtil {

    public TravelClaimRequest getValidDto() {

        return TravelClaimRequest.builder()
            .travelAgreementId(ConstantUtil.AGREEMENT_ID)
            .claimAmount(ConstantUtil.CLAIM_AMOUNT)
            .descriptionOfDamage(ConstantUtil.CLAIM_DESCRIPTION_OF_DAMAGE)
            .dateOfIncident(ConstantUtil.CLAIM_VALID_DATE_OF_INCIDENT)
            .documents(List.of(TravelClaimDocumentRequest.builder()
                .documentType(ConstantUtil.DOCUMENT_TYPE_PHOTOGRAPH)
                .documentName(ConstantUtil.DOCUMENT_NAME)
                .documentUrl(ConstantUtil.DOCUMENT_URL)
                .build()))
            .build();
    }

    public TravelClaimRequest getNotValidDto() {

        return TravelClaimRequest.builder()
            .travelAgreementId(ConstantUtil.AGREEMENT_ID)
            .claimAmount(ConstantUtil.CLAIM_AMOUNT)
            .descriptionOfDamage(ConstantUtil.CLAIM_DESCRIPTION_OF_DAMAGE)
            .dateOfIncident(ConstantUtil.CLAIM_INVALID_DATE_OF_INCIDENT)
            .documents(Collections.emptyList())
            .build();
    }
}