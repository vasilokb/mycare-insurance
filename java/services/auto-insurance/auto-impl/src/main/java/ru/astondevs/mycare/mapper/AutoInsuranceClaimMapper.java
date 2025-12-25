package ru.astondevs.mycare.mapper;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.astondevs.mycare.dto.request.AutoClaimCreationRequestDto;
import ru.astondevs.mycare.dto.response.AutoClaimInfoResponseDto;
import ru.astondevs.mycare.kafka.dto.NewInsuranceMessage;
import ru.astondevs.mycare.model.entity.AutoInsurance;
import ru.astondevs.mycare.model.entity.AutoInsuranceClaim;
import ru.astondevs.mycare.model.enums.ClaimStatus;

/**
 * Маппер для сущности {@linkplain AutoInsuranceClaim}
 *
 * @author Mikhail Snikhovskii
 */
@Mapper(componentModel = "spring", imports = {ClaimStatus.class})
public interface AutoInsuranceClaimMapper {

    @Mapping(target = "claimStatus", expression = "java(ClaimStatus.PENDING)")
    AutoInsuranceClaim toEntity(AutoClaimCreationRequestDto dto);

    @Mapping(target = "autoAgreementNumber", source = "autoAgreement.agreementNumber")
    AutoClaimInfoResponseDto toDto(AutoInsuranceClaim autoInsuranceClaim);

    List<AutoClaimInfoResponseDto> toDtoList(List<AutoInsuranceClaim> autoInsuranceClaims);

    @Mapping(target = "autoAgreementId", source = "autoAgreement.autoAgreementId")
    NewInsuranceMessage mapToNewInsuranceMessage(AutoInsuranceClaim autoInsuranceClaim);
}
