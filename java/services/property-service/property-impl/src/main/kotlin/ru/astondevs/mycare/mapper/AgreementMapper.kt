package ru.astondevs.mycare.mapper

import org.mapstruct.Mapper
import org.mapstruct.Mapping
import ru.astondevs.mycare.dto.AgreementDto
import ru.astondevs.mycare.dto.response.listOfPoliciesOfAnIndividualDto.PropertyAgreementResponseDto
import ru.astondevs.mycare.model.entity.Agreement
import ru.astondevs.mycare.model.entity.Address
import ru.astondevs.mycare.model.entity.PropertyInsurance
import ru.astondevs.mycare.model.entity.Property

/**
 * Маппер для преобразования [Agreement] и [AgreementDto]
 *
 * @author Filipp Stavcev
 */
@Mapper(componentModel = "spring")
interface AgreementMapper {
    /**
     * Преобразует [Agreement] в [AgreementDto]
     *
     * @param agreement сущность полиса, которую необходимо преобразовать
     * @return [AgreementDto]
     */
    @Mapping(source = "active", target = "active")
    fun mapToDto(agreement: Agreement): AgreementDto

    /**
     * Преобразует [AgreementDto] в [Agreement]
     *
     * @param agreement дто полиса, которую необходимо преобразовать
     * @return [Agreement]
     */
    fun mapToEntity(agreement: AgreementDto): Agreement

    /**
     * Преобразует [Agreement] в [PropertyAgreementResponseDto] с вложенными
     * сущностями [Address], [PropertyInsurance], [Property]
     *
     * @param agreement который и содержит все влоенные поля
     * @return Dto для ответа на запрос
     */
    @Mapping(source = "propertyInsuranceId.propertyInsuranceId", target = "propertyInsuranceId")
    @Mapping(source = "propertyInsuranceId.address.city", target = "addressResponseDto.city")
    @Mapping(source = "propertyInsuranceId.address.street", target = "addressResponseDto.street")
    @Mapping(
        source = "propertyInsuranceId.address.houseNumber",
        target = "addressResponseDto.houseNumber"
    )
    @Mapping(
        source = "propertyInsuranceId.startDate",
        target = "propertyInsuranceResponseDto.startDate"
    )
    @Mapping(
        source = "propertyInsuranceId.endDate",
        target = "propertyInsuranceResponseDto.endDate"
    )
    @Mapping(
        source = "propertyInsuranceId.propertyId.propertyType",
        target = "propertyResponseDto.propertyType"
    )
    fun toIndividualIdResponse(agreement: Agreement): PropertyAgreementResponseDto
}