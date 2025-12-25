package ru.astondevs.mycare.service.impl.chain.build.impl

import org.springframework.core.annotation.Order
import org.springframework.stereotype.Component
import ru.astondevs.mycare.mapper.PropertyMapper
import ru.astondevs.mycare.repository.PropertyRepository
import ru.astondevs.mycare.service.impl.chain.build.BuildingPropertyInsuranceCreateChainPart
import ru.astondevs.mycare.service.impl.dto.BuildingInsuranceProcessDto

/**
 * Первая часть [цепочки][BuildingPropertyInsuranceCreateChainPart] процессов
 *
 * @author Georgiy Panarin
 */
@Order(1)
@Component
class MapAndSaveBuildingPropertyChainPath(
    private val repository: PropertyRepository,
    private val mapper: PropertyMapper
) : BuildingPropertyInsuranceCreateChainPart {

    override fun process(previousData: BuildingInsuranceProcessDto): BuildingInsuranceProcessDto {
        val buildingProperty = mapper.mapProcessDtoToEntity(previousData)

        val savedBuildingProperty = repository.save(buildingProperty)

        previousData.propertyId = savedBuildingProperty.propertyId

        return previousData
    }
}
