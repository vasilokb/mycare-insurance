package ru.astondevs.mycare.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.astondevs.mycare.dto.AgreementDto;
import ru.astondevs.mycare.dto.response.listOfPoliciesOfAnIndividualDto.PropertyAgreementResponseDto;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.model.entity.Agreement;
import ru.astondevs.mycare.model.entity.Property;
import ru.astondevs.mycare.model.entity.PropertyInsurance;


/**
 * Маппер для преобразования {@linkplain Agreement} и {@linkplain AgreementDto}
 *
 * @author Filipp Stavcev
 */
@Mapper(componentModel = "spring")
public interface AgreementMapper {

    /**
     * Преобразует {@link Agreement} в {@link AgreementDto}
     *
     * @param agreement сущность полиса, которую необходимо преобразовать
     * @return {@link AgreementDto}
     */
    @Mapping(source = "active", target = "isActive")
    AgreementDto mapToDto(Agreement agreement);

    /**
     * Преобразует {@link AgreementDto} в {@link Agreement}
     *
     * @param agreement дто полиса, которую необходимо преобразовать
     * @return {@link Agreement}
     */
    Agreement mapToEntity(AgreementDto agreement);

    /**
     * Преобразует {@linkplain Agreement} в {@linkplain PropertyAgreementResponseDto} с вложенными
     * сущностями {@linkplain Address}, {@linkplain PropertyInsurance}, {@linkplain Property}
     *
     * @param agreement который и содержит все влоенные поля
     * @return Dto для ответа на запрос
     */
    @Mapping(source = "propertyInsuranceId.propertyInsuranceId", target = "propertyInsuranceId")
    @Mapping(source = "propertyInsuranceId.address.city", target = "addressResponseDto.city")
    @Mapping(source = "propertyInsuranceId.address.street", target = "addressResponseDto.street")
    @Mapping(source = "propertyInsuranceId.address.houseNumber", target = "addressResponseDto.houseNumber")
    @Mapping(source = "propertyInsuranceId.startDate", target = "propertyInsuranceResponseDto.startDate")
    @Mapping(source = "propertyInsuranceId.endDate", target = "propertyInsuranceResponseDto.endDate")
    @Mapping(source = "propertyInsuranceId.propertyId.propertyType", target = "propertyResponseDto.propertyType")
    PropertyAgreementResponseDto toIndividualIdResponse(Agreement agreement);


}