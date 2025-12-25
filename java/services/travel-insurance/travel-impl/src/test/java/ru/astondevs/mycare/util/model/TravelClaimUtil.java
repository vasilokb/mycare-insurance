package ru.astondevs.mycare.util.model;

import java.util.List;
import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.model.entity.TravelAgreement;
import ru.astondevs.mycare.model.entity.TravelClaim;
import ru.astondevs.mycare.model.entity.TravelClaimDocument;
import ru.astondevs.mycare.util.ConstantUtil;

/**
 * Утильный класс для создания entity {@linkplain TravelClaim} в тестах
 *
 * @author Evgeniy Rusakov
 */
@UtilityClass
public class TravelClaimUtil {

    public TravelClaim getValid() {
        return TravelClaim.builder()
            .travelClaimId(ConstantUtil.TRAVEL_CLAIM_ID)
            .travelAgreement(new TravelAgreement())
            .claimAmount(ConstantUtil.CLAIM_AMOUNT)
            .descriptionOfDamage(ConstantUtil.CLAIM_DESCRIPTION_OF_DAMAGE)
            .dateOfIncident(ConstantUtil.CLAIM_INVALID_DATE_OF_INCIDENT)
            .documents(List.of(TravelClaimDocument.builder()
                .documentType(ConstantUtil.DOCUMENT_TYPE_PHOTOGRAPH)
                .documentName(ConstantUtil.DOCUMENT_NAME)
                .documentName(ConstantUtil.DOCUMENT_URL)
                .build()))
            .build();
    }
}
