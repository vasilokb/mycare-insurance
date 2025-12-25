package ru.astondevs.mycare.service.impl.chain.commercial.impl

import org.springframework.core.annotation.Order
import org.springframework.stereotype.Component
import ru.astondevs.mycare.mapper.PropertyMapper
import ru.astondevs.mycare.repository.PropertyRepository
import ru.astondevs.mycare.service.impl.chain.commercial.CommercialInsuranceCreateChainPart
import ru.astondevs.mycare.service.impl.dto.CommercialInsuranceProcessDto

/**
 * Первая часть [цепочки][CommercialInsuranceCreateChainPart] процессов
 *
 * @author Georgiy Panarin
 */
@Order(1)
@Component
class MapAndSaveCommercialPropertyChainPath(
    private val repository: PropertyRepository,
    private val mapper: PropertyMapper
) : CommercialInsuranceCreateChainPart {

    override fun process(previousData: CommercialInsuranceProcessDto): CommercialInsuranceProcessDto {
        val commercialProperty = mapper.mapProcessCommercialDtoToEntity(previousData)

        val savedCommercialProperty = repository.save(commercialProperty)

        previousData.propertyId = savedCommercialProperty.propertyId

        return previousData
    }
}