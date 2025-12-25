package ru.astondevs.mycare.util.dto.chain;

import java.util.List;
import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.service.chain.claim.creation.dto.AutoClaimCreationChainDto;
import ru.astondevs.mycare.util.dto.request.AutoClaimCreationRequestDtoUtil;
import ru.astondevs.mycare.util.model.AutoAgreementUtil;
import ru.astondevs.mycare.util.model.AutoClaimDocumentUtil;
import ru.astondevs.mycare.util.model.AutoInsuranceClaimUtil;

@UtilityClass
public class AutoClaimCreationProcessDtoUtil {

    public AutoClaimCreationChainDto getEmpty() {
        return AutoClaimCreationChainDto.builder()
            .requestDto(AutoClaimCreationRequestDtoUtil.getEmptyDto())
            .build();
    }

    public AutoClaimCreationChainDto getWithRequestDto() {
        return AutoClaimCreationChainDto.builder()
            .requestDto(AutoClaimCreationRequestDtoUtil.getValidDto())
            .build();
    }

    public AutoClaimCreationChainDto getWithRequestAndAgreement() {
        return AutoClaimCreationChainDto.builder()
            .requestDto(AutoClaimCreationRequestDtoUtil.getValidDto())
            .agreement(AutoAgreementUtil.getAgreement())
            .build();
    }

    public AutoClaimCreationChainDto getWithoutDocuments() {
        return AutoClaimCreationChainDto.builder()
            .requestDto(AutoClaimCreationRequestDtoUtil.getValidDto())
            .agreement(AutoAgreementUtil.getAgreement())
            .claim(AutoInsuranceClaimUtil.getWithoutId())
            .build();
    }

    public AutoClaimCreationChainDto getFullValid() {
        return AutoClaimCreationChainDto.builder()
            .requestDto(AutoClaimCreationRequestDtoUtil.getValidDto())
            .agreement(AutoAgreementUtil.getAgreement())
            .claim(AutoInsuranceClaimUtil.getWithoutId())
            .claimDocumentList(List.of(AutoClaimDocumentUtil.getEmpty()))
            .build();
    }
}
