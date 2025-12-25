package ru.astondevs.mycare.mapper

import org.mapstruct.Mapper
import org.mapstruct.Mapping
import org.mapstruct.Named
import ru.astondevs.mycare.dto.request.building.BuildingInsuranceRequestBody
import ru.astondevs.mycare.model.entity.Property
import ru.astondevs.mycare.service.impl.dto.BuildingInsuranceProcessDto
import java.util.*

/**
 * Маппер для преобразования между [BuildingInsuranceProcessDto] и
 * [BuildingInsuranceRequestBody].
 */
@Mapper(componentModel = "spring")
abstract class BuildingInsuranceMapper {
    @Mapping(target = "propertyId", source = "propertyId", qualifiedByName = ["propertyToUuid"])
    abstract fun mapToDto(requestBody: BuildingInsuranceRequestBody): BuildingInsuranceProcessDto

    // Метод для преобразования Property в UUID
    @Named("propertyToUuid")
    fun propertyToUuid(property: Property?): UUID? {
        if (property == null) {
            return null
        }
        return property.propertyId // Возвращаем UUID из объекта Property
    }
}
