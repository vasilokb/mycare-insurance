package ru.astondevs.mycare.util.dto.response;

import java.util.List;
import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.response.AutoClaimInfoResponseDto;
import ru.astondevs.mycare.dto.response.AutoClaimInfoResponseDto.ClaimInfoResponseDocumentDto;
import ru.astondevs.mycare.util.ConstantUtil;

@UtilityClass
public class AutoClaimInfoResponseDtoUtil {

    public AutoClaimInfoResponseDto getValid(){
        return AutoClaimInfoResponseDto.builder()
            .claimAmount(ConstantUtil.CLAIM_AMOUNT)
            .autoAgreementNumber(ConstantUtil.AGREEMENT_NUMBER)
            .dataOfAccident(ConstantUtil.DATE_OF_ACCIDENT)
            .dataOfClaim(ConstantUtil.DATE_OF_CLAIM)
            .claimStatus(ConstantUtil.CLAIM_STATUS)
            .reasonForRejection(null)
            .descriptionOfDamage(ConstantUtil.DAMAGE_DESCRIPTION)
            .documents(List.of(ClaimInfoResponseDocumentDto.builder()
                    .documentType(ConstantUtil.DOCUMENT_TYPE)
                    .documentName(ConstantUtil.DOCUMENT_NAME)
                    .uploadDate(ConstantUtil.DOCUMENT_UPLOAD_DATE)
                    .documentId(ConstantUtil.DOCUMENT_ID)
                .build()))
            .build();
    }
}
