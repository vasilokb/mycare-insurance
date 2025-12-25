package ru.astondevs.mycare.util.dto.response;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.response.InsuranceByIndividualIdResponseDto;
import ru.astondevs.mycare.util.ConstantUtil;
import ru.astondevs.mycare.util.model.AutoProgramUtil;
import ru.astondevs.mycare.util.model.AutoUtil;
import java.util.List;

@UtilityClass
public class InsuranceByIndividualIdResponseDtoUtil{

    public List<InsuranceByIndividualIdResponseDto> getValidList(){
        return List.of(InsuranceByIndividualIdResponseDto.builder()
                .creationDate(ConstantUtil.INSURANCE_CREATION_DATE)
                .insuranceStatus(ConstantUtil.INSURANCE_STATUS)
                .rejectionReport(ConstantUtil.INSURANCE_REJECTION_REPORT)
                .isDeleted(false)
                .sumInsured(ConstantUtil.INSURANCE_SUM_INSURED)
                .cost(ConstantUtil.INSURANCE_COST)
                .insuranceType(ConstantUtil.INSURANCE_TYPE)
                .startDate(ConstantUtil.INSURANCE_START_DATE)
                .endDate(ConstantUtil.INSURANCE_END_DATE)
                .paymentFrequency(ConstantUtil.INSURANCE_PAYMENT_FREQUENCY)
                .paymentSum(ConstantUtil.INSURANCE_PAYMENT_SUM)
                .autoProgram(AutoProgramUtil.getValid())
                .auto(AutoUtil.getValid())
                .build());
    }
}
