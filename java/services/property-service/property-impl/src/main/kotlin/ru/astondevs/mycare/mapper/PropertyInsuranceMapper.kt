package ru.astondevs.mycare.mapper

import org.mapstruct.Mapper
import org.mapstruct.Mapping
import org.mapstruct.Named
import ru.astondevs.mycare.dto.PropertyInsuranceDto
import ru.astondevs.mycare.dto.PropertyInsuranceFilterDto
import ru.astondevs.mycare.dto.request.building.BuildingInsuranceRenewRequestBody
import ru.astondevs.mycare.dto.request.commercial.CommercialInsuranceRenewRequestBody
import ru.astondevs.mycare.dto.response.PropertyInsuranceByIndividualIdResponseDto
import ru.astondevs.mycare.dto.response.PropertyTypeInsuranceDto
import ru.astondevs.mycare.model.entity.Property
import ru.astondevs.mycare.model.entity.PropertyInsurance
import ru.astondevs.mycare.service.impl.dto.ApartmentInsuranceProcessDto
import ru.astondevs.mycare.service.impl.dto.BuildingInsuranceProcessDto
import ru.astondevs.mycare.service.impl.dto.CommercialInsuranceProcessDto
import java.util.*

/**
 * Маппер для преобразования [PropertyInsurance] и [PropertyInsuranceDto]
 *
 * @author Filipp Stavcev
 */
@Mapper(componentModel = "spring")
abstract class PropertyInsuranceMapper {
    abstract fun mapToDto(propertyInsurance: PropertyInsurance): PropertyInsuranceDto

    /**
     * Преобразует объект [PropertyInsuranceDto] в сущность [PropertyInsurance].
     *
     * @param propertyInsuranceDto DTO, содержащий данные о страховании имущества
     * @return объект [PropertyInsurance], созданный на основе данных из DTO
     */
    @Mapping(target = "cost", source = "propertyInsurance.cost")
    @Mapping(target = "startDate", source = "propertyInsurance.startDate")
    @Mapping(target = "endDate", source = "propertyInsurance.endDate")
    @Mapping(target = "insuranceStatus", source = "propertyInsurance.insuranceStatus")
    @Mapping(target = "parentInsuranceId", source = "individualId")
    @Mapping(target = "rejectionReport", ignore = true)
    @Mapping(target = "rejectionDate", ignore = true)
    @Mapping(target = "sumInsured", source = "propertyInsurance.sumInsured")
    @Mapping(target = "risksTheft", source = "propertyInsurance.risksTheft")
    @Mapping(target = "risksFire", source = "propertyInsurance.risksFire")
    @Mapping(target = "risksFlooding", source = "propertyInsurance.risksFlooding")
    @Mapping(target = "risksDisasters", source = "propertyInsurance.risksDisasters")
    @Mapping(target = "documents", source = "propertyInsurance.documents")
    @Mapping(target = "paymentFrequency", source = "propertyInsurance.paymentFrequency")
    @Mapping(target = "paymentSum", source = "propertyInsurance.paymentSum")
    @Mapping(target = "companyId", ignore = true)
    @Mapping(target = "propertyId.propertyId", source = "apartmentParameters.apartmentPropertyId")
    @Mapping(target = "propertyId", source = "apartmentParameters")
    abstract fun mapToEntity(propertyInsuranceDto: ApartmentInsuranceProcessDto): PropertyInsurance

    /**
     * Преобразует объект [BuildingInsuranceRenewRequestBody] в сущность [ ].
     *
     * @param renewRequestBody DTO, содержащий данные о страховании имущества
     * @return объект [PropertyInsurance], созданный на основе данных из DTO
     */
    abstract fun mapBuildingInsuranceRenewRequestBodyToEntity(
        renewRequestBody: BuildingInsuranceRenewRequestBody
    ): PropertyInsurance

    /**
     * Преобразует объект [BuildingInsuranceProcessDto] в сущность [PropertyInsurance].
     *
     * @param processDto DTO, содержащий данные о страховании имущества
     * @return объект [PropertyInsurance], созданный на основе данных из DTO
     */
    @Mapping(target = "propertyId", source = "propertyId", qualifiedByName = ["uuidToProperty"])
    abstract fun mapBuildingProcessDtoToEntity(processDto: BuildingInsuranceProcessDto): PropertyInsurance

    // Метод для маппинга UUID в Property
    @Named("uuidToProperty")
    fun uuidToProperty(propertyId: UUID?): Property? {
        if (propertyId == null) {
            return null
        }
        val property = Property()
        property.propertyId = propertyId
        return property
    }

    /**
     * Преобразует объект [PropertyInsurance] в сущность [BuildingInsuranceProcessDto].
     *
     * @param entity созданный на основе данных из DTO
     * @return [BuildingInsuranceProcessDto] DTO, содержащий данные о страховании имущества
     */
    @Mapping(target = "propertyId", source = "propertyId", qualifiedByName = ["propertyToUuid"])
    abstract fun mapToBuildingProcessDto(entity: PropertyInsurance): BuildingInsuranceProcessDto

    // Метод для преобразования Property в UUID
    @Named("propertyToUuid")
    fun propertyToUuid(property: Property?): UUID? {
        if (property == null) {
            return null
        }
        return property.propertyId // Возвращаем UUID из объекта Property
    }

    /**
     * Преобразует объект [CommercialInsuranceProcessDto] в сущность [ ].
     *
     * @param processDto DTO, содержащий данные о страховании имущества
     * @return объект [PropertyInsurance], созданный на основе данных из DTO
     */
    @Mapping(target = "propertyId", source = "propertyId", qualifiedByName = ["uuidToProperty"])
    abstract fun mapCommercialProcessDtoToEntity(processDto: CommercialInsuranceProcessDto): PropertyInsurance

    /**
     * Преобразует объект [PropertyInsurance] в сущность [CommercialInsuranceProcessDto].
     *
     * @param entity созданный на основе данных из DTO
     * @return [CommercialInsuranceProcessDto] DTO, содержащий данные о страховании имущества
     */
    @Mapping(target = "propertyId", source = "propertyId", qualifiedByName = ["propertyToUuid"])
    abstract fun mapToCommercialProcessDto(entity: PropertyInsurance): CommercialInsuranceProcessDto

    /**
     * Преобразует объект [CommercialInsuranceRenewRequestBody] в сущность [ ].
     *
     * @param renewRequestBody DTO, содержащий данные о страховании имущества
     * @return объект [PropertyInsurance], созданный на основе данных из DTO
     */
    abstract fun mapCommercialInsuranceRenewRequestBodyToEntity(
        renewRequestBody: CommercialInsuranceRenewRequestBody
    ): PropertyInsurance

    /**
     * Преобразует [PropertyInsurance] в [PropertyInsuranceDto]
     *
     * @param propertyInsurance сущность, которую необходимо преобразовать
     * @return [PropertyInsuranceDto]
     */
    abstract fun mapToFilterDto(propertyInsurance: PropertyInsurance): PropertyInsuranceFilterDto


    /**
     * Преобразует [PropertyInsurance] в
     * [PropertyInsuranceByIndividualIdResponseDto] с
     *
     * @param insurance который и содержит все влоенные поля
     * @return Dto для ответа на запрос
     */
    @Mapping(source = "address.addressId", target = "addressId")
    abstract fun toIndividualIdResponseToDto(
        insurance: PropertyInsurance
    ): PropertyInsuranceByIndividualIdResponseDto


    /**
     * Преобразует [PropertyInsurance] в [PropertyTypeInsuranceDto]
     *
     * @param propertyInsurance entity страховки для недвижимости
     * @return [PropertyTypeInsuranceDto]
     */
    @Mapping(target = "country", source = "address.country")
    @Mapping(target = "region", source = "address.region")
    @Mapping(target = "district", source = "address.district")
    @Mapping(target = "city", source = "address.city")
    @Mapping(target = "street", source = "address.street")
    @Mapping(target = "houseNumber", source = "address.houseNumber")
    @Mapping(target = "buildNumber", source = "address.buildNumber")
    @Mapping(target = "apartmentNumber", source = "address.apartmentNumber")
    @Mapping(target = "yearBuild", source = "propertyId.yearBuild")
    @Mapping(target = "wallMaterial", source = "propertyId.wallMaterial")
    @Mapping(target = "propertyType", source = "propertyId.propertyType")
    abstract fun mapToPropertyTypeInsuranceDto(propertyInsurance: PropertyInsurance): PropertyTypeInsuranceDto

    /**
     * Преобразует [<] в [<]
     *
     * @param propertyInsurance entity страховки для недвижимости
     * @return [PropertyTypeInsuranceDto]
     */
    abstract fun mapToListPropertyTypeInsuranceDto(
        propertyInsurance: List<PropertyInsurance>
    ): List<PropertyTypeInsuranceDto>
}
