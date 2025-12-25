package ru.astondevs.mycare.util.dto.request;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.request.AgreementRenewingRequestDto;
import ru.astondevs.mycare.util.ConstantUtil;

@UtilityClass
public class AgreementRenewingRequestDtoUtil {

    public AgreementRenewingRequestDto getValidDto() {
        return AgreementRenewingRequestDto.builder()
            .cost(ConstantUtil.INSURANCE_COST_RENEWAL)
            .startDate(ConstantUtil.INSURANCE_START_DATE_RENEWAL)
            .endDate(ConstantUtil.INSURANCE_END_DATE_RENEWAL)
            .paymentFrequency(ConstantUtil.INSURANCE_PAYMENT_FREQUENCY_RENEWAL)
            .paymentSum(ConstantUtil.INSURANCE_PAYMENT_SUM_RENEWAL)
            .build();
    }
}
