package ru.astondevs.mycare.util.model;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.model.entity.AutoInsuranceClaim;
import ru.astondevs.mycare.util.ConstantUtil;

@UtilityClass
public class AutoInsuranceClaimUtil {

    public AutoInsuranceClaim getFullValid() {
        return AutoInsuranceClaim.builder()
            .claimId(ConstantUtil.CLAIM_ID)
            .claimAmount(ConstantUtil.CLAIM_AMOUNT)
            .descriptionOfDamage(ConstantUtil.DAMAGE_DESCRIPTION)
            .dataOfAccident(ConstantUtil.DATE_OF_ACCIDENT)
            .dataOfClaim(ConstantUtil.DATE_OF_CLAIM)
            .claimStatus(ConstantUtil.CLAIM_STATUS)
            .build();
    }

    public AutoInsuranceClaim getWithoutId() {
        AutoInsuranceClaim mappedFromCreationDto = getFullValid();
        mappedFromCreationDto.setClaimId(null);
        return mappedFromCreationDto;
    }

    public AutoInsuranceClaim getEmpty() {
        return AutoInsuranceClaim.builder().build();
    }
}
