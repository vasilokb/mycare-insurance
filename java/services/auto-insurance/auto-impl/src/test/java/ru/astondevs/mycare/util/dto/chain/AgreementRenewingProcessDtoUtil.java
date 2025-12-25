package ru.astondevs.mycare.util.dto.chain;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.service.chain.agreement.renewing.dto.AgreementRenewingProcessDto;
import ru.astondevs.mycare.util.ConstantUtil;
import ru.astondevs.mycare.util.dto.request.AgreementRenewingRequestDtoUtil;
import ru.astondevs.mycare.util.model.AutoInsuranceUtil;

@UtilityClass
public class AgreementRenewingProcessDtoUtil {

    public static AgreementRenewingProcessDto getInitialDto() {
        return AgreementRenewingProcessDto.builder()
            .agreementId(ConstantUtil.AGREEMENT_ID)
            .requestDto(AgreementRenewingRequestDtoUtil.getValidDto())
            .build();
    }

    public static AgreementRenewingProcessDto getDtoAfterFirstStep() {
        AgreementRenewingProcessDto processDto = getInitialDto();
        processDto.setOriginalInsurance(AutoInsuranceUtil.getAutoInsurance());
        return processDto;
    }

    public static AgreementRenewingProcessDto getDtoAfterSecondStep() {
        AgreementRenewingProcessDto processDto = getDtoAfterFirstStep();
        processDto.setRenewalInsurance(AutoInsuranceUtil.getRenewalBeforeSaving());
        return processDto;
    }

    public AgreementRenewingProcessDto getCompletedDto() {
        AgreementRenewingProcessDto processDto = getDtoAfterSecondStep();
        processDto.setRenewalInsurance(AutoInsuranceUtil.getRenewalAfterSaving());
        return processDto;
    }
}
