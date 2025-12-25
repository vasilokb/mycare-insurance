package ru.astondevs.mycare.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.astondevs.mycare.dto.IndividualHouseProcedureDto;
import ru.astondevs.mycare.dto.request.house.IndividualHouseInsuranceRequestBody;

@Mapper(componentModel = "spring")
public interface IndividualHouseMapper {

    @Mapping(target = "country", source = "body.address.country")
    @Mapping(target = "region", source = "body.address.region")
    @Mapping(target = "district", source = "body.address.district")
    @Mapping(target = "city", source = "body.address.city")
    @Mapping(target = "street", source = "body.address.street")
    @Mapping(target = "houseNumber", source = "body.address.houseNumber")
    @Mapping(target = "buildNumber", source = "body.address.buildNumber")
    @Mapping(target = "cost", source = "body.houseProperty.cost")
    @Mapping(target = "startDate", source = "body.houseProperty.startDate")
    @Mapping(target = "endDate", source = "body.houseProperty.endDate")
    @Mapping(target = "sumInsured", source = "body.houseProperty.sumInsured")
    @Mapping(target = "paymentSum", source = "body.houseProperty.paymentSum")
    @Mapping(target = "yearBuildHouse", source = "body.propertyInsurance.yearBuildHouse")
    @Mapping(target = "geography", source = "body.propertyInsurance.geography")
    @Mapping(target = "program", source = "body.propertyInsurance.program")
    IndividualHouseProcedureDto requestBodyToProcedureDto(IndividualHouseInsuranceRequestBody body);
}

