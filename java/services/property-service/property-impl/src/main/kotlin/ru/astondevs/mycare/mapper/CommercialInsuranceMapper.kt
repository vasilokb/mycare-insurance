package ru.astondevs.mycare.mapper

import org.mapstruct.Mapper
import org.mapstruct.Mapping
import org.mapstruct.Named
import ru.astondevs.mycare.dto.request.commercial.CommercialInsuranceRequestBody
import ru.astondevs.mycare.model.entity.Property
import ru.astondevs.mycare.service.impl.dto.CommercialInsuranceProcessDto
import java.util.*

/**
 * Маппер для преобразования между [CommercialInsuranceProcessDto] и [ ].
 */
@Mapper(componentModel = "spring")
abstract class CommercialInsuranceMapper {
    @Mapping(target = "propertyId", source = "propertyId", qualifiedByName = ["propertyToUuid"])
    abstract fun mapToDto(requestBody: CommercialInsuranceRequestBody): CommercialInsuranceProcessDto

    @Named("propertyToUuid")
    fun propertyToUuid(property: Property?): UUID? {
        if (property == null) {
            return null
        }
        return property.propertyId // Возвращаем UUID из объекта Property
    }
}
