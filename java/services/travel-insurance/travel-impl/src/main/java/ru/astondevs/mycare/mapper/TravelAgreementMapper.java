package ru.astondevs.mycare.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.astondevs.mycare.dto.TravelAgreementDto;
import ru.astondevs.mycare.dto.response.TravelAgreementByIdDto;
import ru.astondevs.mycare.model.entity.TravelAgreement;

/**
 * Маппер для преобразования сущности {@linkplain TravelAgreement}
 *
 * @author Nazar Darvesh
 */
@Mapper(componentModel = "spring", uses = {TravelProgramMapper.class})
public interface TravelAgreementMapper {

    TravelAgreement toTravelAgreement(TravelAgreementDto dto);

    TravelAgreementDto toTravelAgreementDto(TravelAgreement agreement);

    @Mapping(target = "travelInsuranceId", source = "travelInsurance.travelInsuranceId")
    @Mapping(target = "startDate", source = "travelInsurance.startDate")
    @Mapping(target = "endDate", source = "travelInsurance.endDate")
    @Mapping(target = "travelProgramType", source = "travelInsurance.travelProgram.travelProgramType")
    TravelAgreementByIdDto toDto (TravelAgreement travelAgreement);

}
