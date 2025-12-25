package ru.astondevs.mycare.mapper;

import java.util.List;
import java.util.UUID;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import ru.astondevs.mycare.dto.PropertyInsuranceDto;
import ru.astondevs.mycare.dto.PropertyInsuranceFilterDto;
import ru.astondevs.mycare.dto.request.building.BuildingInsuranceRenewRequestBody;
import ru.astondevs.mycare.dto.request.commercial.CommercialInsuranceRenewRequestBody;
import ru.astondevs.mycare.dto.response.PropertyTypeInsuranceDto;
import ru.astondevs.mycare.dto.response.PropertyInsuranceByIndividualIdResponseDto;
import ru.astondevs.mycare.model.entity.Property;
import ru.astondevs.mycare.model.entity.PropertyInsurance;
import ru.astondevs.mycare.service.impl.dto.ApartmentInsuranceProcessDto;
import ru.astondevs.mycare.service.impl.dto.BuildingInsuranceProcessDto;
import ru.astondevs.mycare.service.impl.dto.CommercialInsuranceProcessDto;

/**
 * Маппер для преобразования {@linkplain PropertyInsurance} и {@linkplain PropertyInsuranceDto}
 *
 * @author Filipp Stavcev
 */
@Mapper(componentModel = "spring")
public interface PropertyInsuranceMapper {

    PropertyInsuranceDto mapToDto(PropertyInsurance propertyInsurance);

    /**
     * Преобразует объект {@link PropertyInsuranceDto} в сущность {@link PropertyInsurance}.
     *
     * @param propertyInsuranceDto DTO, содержащий данные о страховании имущества
     * @return объект {@link PropertyInsurance}, созданный на основе данных из DTO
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
    PropertyInsurance mapToEntity(ApartmentInsuranceProcessDto propertyInsuranceDto);

    /**
     * Преобразует объект {@link BuildingInsuranceRenewRequestBody} в сущность {@link
     * PropertyInsurance}.
     *
     * @param renewRequestBody DTO, содержащий данные о страховании имущества
     * @return объект {@link PropertyInsurance}, созданный на основе данных из DTO
     */
    PropertyInsurance mapBuildingInsuranceRenewRequestBodyToEntity(
        BuildingInsuranceRenewRequestBody renewRequestBody);

    /**
     * Преобразует объект {@link BuildingInsuranceProcessDto} в сущность {@link PropertyInsurance}.
     *
     * @param processDto DTO, содержащий данные о страховании имущества
     * @return объект {@link PropertyInsurance}, созданный на основе данных из DTO
     */
    @Mapping(target = "propertyId", source = "propertyId", qualifiedByName = "uuidToProperty")  // Используем метод преобразования

    PropertyInsurance mapBuildingProcessDtoToEntity(BuildingInsuranceProcessDto processDto);

    // Метод для маппинга UUID в Property
    @Named("uuidToProperty")
    default Property uuidToProperty(UUID propertyId) {
        if (propertyId == null) {
            return null;
        }
        Property property = new Property();
        property.setPropertyId(propertyId);
        return property;
    }

    /**
     * Преобразует объект {@link PropertyInsurance} в сущность {@link BuildingInsuranceProcessDto}.
     *
     * @param entity созданный на основе данных из DTO
     * @return {@link BuildingInsuranceProcessDto} DTO, содержащий данные о страховании имущества
     */
    @Mapping(target = "propertyId", source = "propertyId", qualifiedByName = "propertyToUuid") // Используем метод для преобразования
    BuildingInsuranceProcessDto mapToBuildingProcessDto(PropertyInsurance entity);

    // Метод для преобразования Property в UUID
    @Named("propertyToUuid")
    default UUID propertyToUuid(Property property) {
        if (property == null) {
            return null;
        }
        return property.getPropertyId(); // Возвращаем UUID из объекта Property
    }

    /**
     * Преобразует объект {@link CommercialInsuranceProcessDto} в сущность {@link
     * PropertyInsurance}.
     *
     * @param processDto DTO, содержащий данные о страховании имущества
     * @return объект {@link PropertyInsurance}, созданный на основе данных из DTO
     */
    @Mapping(target = "propertyId", source = "propertyId", qualifiedByName = "uuidToProperty")
    PropertyInsurance mapCommercialProcessDtoToEntity(CommercialInsuranceProcessDto processDto);

    /**
     * Преобразует объект {@link PropertyInsurance} в сущность {@link CommercialInsuranceProcessDto}.
     *
     * @param entity созданный на основе данных из DTO
     * @return {@link CommercialInsuranceProcessDto} DTO, содержащий данные о страховании имущества
     */
    @Mapping(target = "propertyId", source = "propertyId", qualifiedByName = "propertyToUuid")
    CommercialInsuranceProcessDto mapToCommercialProcessDto(PropertyInsurance entity);

    /**
     * Преобразует объект {@link CommercialInsuranceRenewRequestBody} в сущность {@link
     * PropertyInsurance}.
     *
     * @param renewRequestBody DTO, содержащий данные о страховании имущества
     * @return объект {@link PropertyInsurance}, созданный на основе данных из DTO
     */
    PropertyInsurance mapCommercialInsuranceRenewRequestBodyToEntity(
        CommercialInsuranceRenewRequestBody renewRequestBody);

    /**
     * Преобразует {@link PropertyInsurance} в {@link PropertyInsuranceDto}
     *
     * @param propertyInsurance сущность, которую необходимо преобразовать
     * @return {@link PropertyInsuranceDto}
     */
    PropertyInsuranceFilterDto mapToFilterDto(PropertyInsurance propertyInsurance);


    /**
     * Преобразует {@linkplain PropertyInsurance} в
     * {@linkplain PropertyInsuranceByIndividualIdResponseDto} с
     *
     * @param insurance который и содержит все влоенные поля
     * @return Dto для ответа на запрос
     */
    @Mapping(source = "address.addressId", target = "addressId")
    PropertyInsuranceByIndividualIdResponseDto toIndividualIdResponseToDto(
        PropertyInsurance insurance);



    /**
     * Преобразует {@link PropertyInsurance} в {@link PropertyTypeInsuranceDto}
     *
     * @param propertyInsurance entity страховки для недвижимости
     * @return {@link PropertyTypeInsuranceDto}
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
    PropertyTypeInsuranceDto mapToPropertyTypeInsuranceDto(PropertyInsurance propertyInsurance);

    /**
     * Преобразует {@link List<PropertyInsurance>} в {@link List<PropertyTypeInsuranceDto>}
     *
     * @param propertyInsurance entity страховки для недвижимости
     * @return {@link PropertyTypeInsuranceDto}
     */
    List<PropertyTypeInsuranceDto> mapToListPropertyTypeInsuranceDto(
        List<PropertyInsurance> propertyInsurance);
}
