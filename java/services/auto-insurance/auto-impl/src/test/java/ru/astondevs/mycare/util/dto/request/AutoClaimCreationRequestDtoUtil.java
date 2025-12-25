package ru.astondevs.mycare.util.dto.request;

import java.util.List;
import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.request.AutoClaimCreationRequestDto;
import ru.astondevs.mycare.dto.request.AutoClaimCreationRequestDto.ClaimDocumentCreationRequestDto;
import ru.astondevs.mycare.util.ConstantUtil;

@UtilityClass
public class AutoClaimCreationRequestDtoUtil {

    public AutoClaimCreationRequestDto getValidDto() {
        return AutoClaimCreationRequestDto.builder()
            .autoAgreementId(ConstantUtil.AGREEMENT_ID)
            .claimAmount(ConstantUtil.CLAIM_AMOUNT)
            .descriptionOfDamage(ConstantUtil.DAMAGE_DESCRIPTION)
            .dataOfAccident(ConstantUtil.DATE_OF_ACCIDENT)
            .documentList(List.of(ClaimDocumentCreationRequestDto.builder()
                .documentType(ConstantUtil.DOCUMENT_TYPE)
                .documentName(ConstantUtil.DOCUMENT_NAME)
                .build()))
            .build();
    }

    public AutoClaimCreationRequestDto getEmptyDto() {
        return AutoClaimCreationRequestDto.builder().build();
    }
}
