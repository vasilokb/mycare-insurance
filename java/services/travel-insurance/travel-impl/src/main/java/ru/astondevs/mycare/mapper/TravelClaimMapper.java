package ru.astondevs.mycare.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.data.domain.Page;
import ru.astondevs.mycare.dto.TravelClaimDto;
import ru.astondevs.mycare.dto.request.TravelClaimRequest;
import ru.astondevs.mycare.dto.response.TravelClaimResponseDto;
import ru.astondevs.mycare.model.entity.TravelClaim;


/**
 * Маппер для преобразования сущности {@linkplain TravelClaim}
 *
 * @author Nazar Darvesh
 */
@Mapper(componentModel = "spring", uses = {TravelAgreementMapper.class,
    TravelClaimDocumentMapper.class, TravelProgramMapper.class})
public interface TravelClaimMapper {

  TravelClaim toTravelClaim(TravelClaimDto dto);

  TravelClaimDto toTravelClaimDto(TravelClaim travelClaim);

  @Mapping(target = "claimStatus", constant = "PENDING")
  @Mapping(target = "dateOfClaim", expression = "java(java.time.LocalDateTime.now())")
  TravelClaim requestToClaim(TravelClaimRequest travelClaimRequest);


  @Mapping(target = "travelAgreementId", source = "travelAgreement.travelAgreementId")
  @Mapping(target = "travelInsuranceId", source = "travelAgreement.travelInsurance.travelInsuranceId")
  @Mapping(target = "date", source = "travelAgreement.date")
  @Mapping(target = "isActive", source = "travelAgreement.isActive")
  @Mapping(target = "paymentStatus", source = "travelAgreement.paymentStatus")
  @Mapping(target = "agreementNumber", source = "travelAgreement.agreementNumber")
  @Mapping(target = "travelProgramType", source = "travelAgreement.travelInsurance.travelProgram.travelProgramType")
  TravelClaimResponseDto toDto(TravelClaim travelClaim);

  default Page<TravelClaimResponseDto> toDtoPage(Page<TravelClaim> page){
    return page.map(this::toDto);
  }
}
