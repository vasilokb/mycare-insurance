package ru.astondevs.mycare.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import ru.astondevs.mycare.dto.TravelInsuranceDto;
import ru.astondevs.mycare.dto.request.AviationInsuranceRequest;
import ru.astondevs.mycare.dto.request.TravelInsuranceRequest;
import ru.astondevs.mycare.dto.response.InsuranceByIndividualIdResponse;
import ru.astondevs.mycare.model.entity.Aircraft;
import ru.astondevs.mycare.model.entity.AviationProgram;
import ru.astondevs.mycare.model.entity.PeopleOnBoard;
import ru.astondevs.mycare.model.entity.TravelInsurance;
import ru.astondevs.mycare.model.entity.TravelProgram;
import ru.astondevs.mycare.model.entity.Options;
import ru.astondevs.mycare.model.enums.Instalment;

/**
 * Маппер для преобразования сущности {@linkplain TravelInsurance}
 *
 * @author Nazar Darvesh
 */
@Mapper(componentModel = "spring")
public interface TravelInsuranceMapper {

    TravelInsurance toTravelInsurance(TravelInsuranceDto dto);

    TravelInsuranceDto toTravelInsuranceDto(TravelInsurance travelInsurance);

    @Mapping(target = "instalment", source = "instalment", qualifiedByName = "instalmentMapping")
    @Mapping(target = "creationDate", expression = "java(java.time.LocalDateTime.now())")
    TravelInsuranceDto toTravelInsuranceDto(TravelInsuranceRequest travelInsuranceRequest);

    /**
     * Преобразует {@linkplain TravelInsurance} в {@linkplain InsuranceByIndividualIdResponse}
     * с вложенными сущностями {@linkplain AviationProgram}, {@linkplain Aircraft},
     * {@linkplain PeopleOnBoard}, {@linkplain TravelProgram} и {@linkplain Options}
     *
     * @param insurance который и содержит все влоенные поля
     * @return Dto для ответа на запрос
     */
    InsuranceByIndividualIdResponse toIndividualIdResponse(TravelInsurance insurance);

    /**
     * Данный метод преобразует {@linkplain AviationInsuranceRequest} в {@linkplain TravelInsurance}
     * с вложенными сущностями {@linkplain AviationProgram}, {@linkplain Aircraft} и {@linkplain PeopleOnBoard}
     *
     * @param dto реквест, содержащий поля {@linkplain TravelInsurance}, {@linkplain AviationProgram},
     *            {@linkplain Aircraft} и {@linkplain PeopleOnBoard}
     * @return {@linkplain TravelInsurance} - сущность заявки на страхование авиации
     */
    @Mapping(target = "travelProgram", ignore = true)
    @Mapping(target = "travelInsuranceId", ignore = true)
    @Mapping(target = "rejectionReport", ignore = true)
    @Mapping(target = "isDeleted", ignore = true)
    @Mapping(target = "individualId", source = "travelInsurance.individualId")
    @Mapping(target = "sumInsured", source = "travelInsurance.sumInsured")
    @Mapping(target = "insuranceStatus", source = "travelInsurance.insuranceStatus")
    @Mapping(target = "endDate", source = "travelInsurance.endDate")
    @Mapping(target = "startDate", source = "travelInsurance.startDate")
    @Mapping(target = "cost", source = "travelInsurance.cost")
    @Mapping(target = "instalment", source = "travelInsurance.instalment")
    @Mapping(target = "creationDate", expression = "java(java.time.LocalDateTime.now())")
    @Mapping(target = "aviationProgram.pilotQualification", source = "aviationProgram.pilotQualification")
    @Mapping(target = "aviationProgram.flightPurpose", source = "aviationProgram.flightPurpose")
    @Mapping(target = "aviationProgram.amountCivilLiability", source = "aviationProgram.amountCivilLiability")
    @Mapping(target = "aviationProgram.aircraftType", source = "aviationProgram.aircraftType")
    @Mapping(target = "aviationProgram.aircraft", source = "aircraft")
    @Mapping(target = "aviationProgram.peopleOnBoard", source = "peopleOnBoard")
    TravelInsurance toEntity(AviationInsuranceRequest dto);

    @Named("instalmentMapping")
    default Instalment mapInstalment(String instalment) {
        return Instalment.getInstalmentByDescription(instalment);
    }
}
