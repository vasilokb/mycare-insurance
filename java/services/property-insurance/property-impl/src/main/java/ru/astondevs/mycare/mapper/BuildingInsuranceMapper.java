package ru.astondevs.mycare.mapper;

import java.util.UUID;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import ru.astondevs.mycare.dto.request.building.BuildingInsuranceRequestBody;
import ru.astondevs.mycare.model.entity.Property;
import ru.astondevs.mycare.service.impl.dto.BuildingInsuranceProcessDto;

/**
 * Маппер для преобразования между {@link BuildingInsuranceProcessDto} и
 * {@link BuildingInsuranceRequestBody}.
 */
@Mapper(componentModel = "spring")
public interface BuildingInsuranceMapper {

    @Mapping(target = "propertyId", source = "propertyId", qualifiedByName = "propertyToUuid")
    BuildingInsuranceProcessDto mapToDto(BuildingInsuranceRequestBody requestBody);

    // Метод для преобразования Property в UUID
    @Named("propertyToUuid")
    default UUID propertyToUuid(Property property) {
        if (property == null) {
            return null;
        }
        return property.getPropertyId(); // Возвращаем UUID из объекта Property
    }

}
