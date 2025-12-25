package ru.astondevs.mycare.mapper;

import java.util.UUID;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import ru.astondevs.mycare.dto.request.commercial.CommercialInsuranceRequestBody;
import ru.astondevs.mycare.model.entity.Property;
import ru.astondevs.mycare.service.impl.dto.CommercialInsuranceProcessDto;

/**
 * Маппер для преобразования между {@link CommercialInsuranceProcessDto} и
 * {@link CommercialInsuranceRequestBody}.
 */
@Mapper(componentModel = "spring")
public interface CommercialInsuranceMapper {

    @Mapping(target = "propertyId", source = "propertyId", qualifiedByName = "propertyToUuid")
    CommercialInsuranceProcessDto mapToDto(CommercialInsuranceRequestBody requestBody);

    @Named("propertyToUuid")
    default UUID propertyToUuid(Property property) {
        if (property == null) {
            return null;
        }
        return property.getPropertyId(); // Возвращаем UUID из объекта Property
    }
}
