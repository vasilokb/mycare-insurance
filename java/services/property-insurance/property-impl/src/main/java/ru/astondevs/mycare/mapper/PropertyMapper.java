package ru.astondevs.mycare.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.astondevs.mycare.dto.ApartmentPropertyDto;
import ru.astondevs.mycare.dto.BuildingPropertyDto;
import ru.astondevs.mycare.dto.CommercialPropertyDto;
import ru.astondevs.mycare.model.entity.Property;
import ru.astondevs.mycare.service.impl.dto.BuildingInsuranceProcessDto;
import ru.astondevs.mycare.service.impl.dto.CommercialInsuranceProcessDto;

/**
 * Маппер для преобразования {@linkplain Property} и {@linkplain BuildingPropertyDto}
 *
 * @author Azimov Ruslan
 */
@Mapper(componentModel = "spring")
public interface PropertyMapper {

    /**
     * Преобразует {@link Property} в {@link BuildingPropertyDto}
     *
     * @param buildingProperty сущность, которую необходимо преобразовать
     * @return Дто {@link BuildingPropertyDto}
     */
    BuildingPropertyDto mapToDto(Property buildingProperty);

    Property mapProcessDtoToEntity(BuildingInsuranceProcessDto requestBody);

    /**
     * Преобразует {@link Property} в {@link ApartmentPropertyDto}
     *
     * @param apartmentProperty сущность, которую необходимо преобразовать
     * @return {@link ApartmentPropertyDto}
     */

    @Mapping(target = "apartmentPropertyId", source = "propertyId")
    ApartmentPropertyDto mapToApartmentDto(Property apartmentProperty);

    /**
     * Преобразует объект {@link ApartmentPropertyDto} в сущность {@link Property}
     *
     * @param apartmentPropertyDto DTO, содержащий данные о квартире
     * @return объект {@link Property}, созданный на основе данных из DTO
     */
    Property mapToEntity(ApartmentPropertyDto apartmentPropertyDto);

    /**
     * Преобразует {@link Property} в {@link CommercialPropertyDto}
     *
     * @param commercialProperty сущность, которую необходимо преобразовать
     * @return Дто {@link CommercialPropertyDto}
     */
    CommercialPropertyDto mapToСommercialDto(Property commercialProperty);

    Property mapProcessCommercialDtoToEntity(CommercialInsuranceProcessDto requestBody);

}
