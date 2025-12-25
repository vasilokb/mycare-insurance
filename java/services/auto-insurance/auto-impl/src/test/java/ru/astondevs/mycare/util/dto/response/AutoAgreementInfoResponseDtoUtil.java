package ru.astondevs.mycare.util.dto.response;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.response.AutoAgreementInfoResponseDto;
import ru.astondevs.mycare.util.ConstantUtil;

@UtilityClass
public class AutoAgreementInfoResponseDtoUtil {

    public AutoAgreementInfoResponseDto getValid() {
        return AutoAgreementInfoResponseDto.builder()
            .isActive(ConstantUtil.AGREEMENT_IS_ACTIVE)
            .paymentStatus(ConstantUtil.PAYMENT_STATUS)
            .agreementNumber(ConstantUtil.AGREEMENT_NUMBER)
            .date(ConstantUtil.LOCAL_OF_AGREEMENT)
            .autoInsuranceDto(AutoAgreementInfoResponseDto
                .AutoInsuranceDto.builder()
                .autoInsuranceId(ConstantUtil.INSURANCE_ID)
                .build()
            ).build();
    }
}
