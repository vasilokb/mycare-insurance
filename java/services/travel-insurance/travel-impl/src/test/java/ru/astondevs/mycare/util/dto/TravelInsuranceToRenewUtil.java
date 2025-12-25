package ru.astondevs.mycare.util.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.request.TravelInsuranceToRenewDto;
import ru.astondevs.mycare.model.entity.AviationProgram;
import ru.astondevs.mycare.model.entity.TravelInsurance;
import ru.astondevs.mycare.model.entity.TravelProgram;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.util.ConstantUtil;

@UtilityClass
public class TravelInsuranceToRenewUtil {

    public TravelInsurance createInsurance(){
        return new TravelInsurance(
            ConstantUtil.INDIVIDUAL_ID,
            ConstantUtil.INSURANCE_ID,
            ConstantUtil.INSURANCE_CREATION_DATE,
            InsuranceStatus.PENDING,
            null,
            ConstantUtil.INSURANCE_START_DATE,
            ConstantUtil.INSURANCE_END_DATE,
            false,
            ConstantUtil.INSURANCE_SUM_INSURED,
            new TravelProgram(),
            ConstantUtil.INSURANCE_COST,
            ConstantUtil.INSTALMENT,
            new AviationProgram()
        );
    }

    public TravelInsuranceToRenewDto createInsuranceDto() {
        return new TravelInsuranceToRenewDto(
            LocalDate.parse("2025-02-12"),
            LocalDate.parse("2025-03-12"),
            new BigDecimal(10000),
            new BigDecimal(200)
        );
    }
}
