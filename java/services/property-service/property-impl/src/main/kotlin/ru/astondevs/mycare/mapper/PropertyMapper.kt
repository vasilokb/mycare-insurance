package ru.astondevs.mycare.mapper

import org.mapstruct.Mapper
import org.mapstruct.Mapping
import ru.astondevs.mycare.dto.ApartmentPropertyDto
import ru.astondevs.mycare.dto.BuildingPropertyDto
import ru.astondevs.mycare.dto.CommercialPropertyDto
import ru.astondevs.mycare.model.entity.Property
import ru.astondevs.mycare.service.impl.dto.BuildingInsuranceProcessDto
import ru.astondevs.mycare.service.impl.dto.CommercialInsuranceProcessDto

/**
 * Маппер для преобразования [Property] и [BuildingPropertyDto]
 *
 * @author Azimov Ruslan
 */
@Mapper(componentModel = "spring")
interface PropertyMapper {
    /**
     * Преобразует [Property] в [BuildingPropertyDto]
     *
     * @param buildingProperty сущность, которую необходимо преобразовать
     * @return Дто [BuildingPropertyDto]
     */
    fun mapToDto(buildingProperty: Property): BuildingPropertyDto

    fun mapProcessDtoToEntity(requestBody: BuildingInsuranceProcessDto): Property

    /**
     * Преобразует [Property] в [ApartmentPropertyDto]
     *
     * @param apartmentProperty сущность, которую необходимо преобразовать
     * @return [ApartmentPropertyDto]
     */
    @Mapping(target = "apartmentPropertyId", source = "propertyId")
    fun mapToApartmentDto(apartmentProperty: Property): ApartmentPropertyDto

    /**
     * Преобразует объект [ApartmentPropertyDto] в сущность [Property]
     *
     *
     * @param apartmentPropertyDto DTO, содержащий данные о квартире
     * @return объект [Property], созданный на основе данных из DTO
     */
    fun mapToEntity(apartmentPropertyDto: ApartmentPropertyDto): Property

    /**
     * Преобразует [Property] в [CommercialPropertyDto]
     *
     * @param commercialProperty сущность, которую необходимо преобразовать
     * @return Дто [CommercialPropertyDto]
     */
    fun mapToCommercialDto(commercialProperty: Property): CommercialPropertyDto

    fun mapProcessCommercialDtoToEntity(requestBody: CommercialInsuranceProcessDto): Property
}
