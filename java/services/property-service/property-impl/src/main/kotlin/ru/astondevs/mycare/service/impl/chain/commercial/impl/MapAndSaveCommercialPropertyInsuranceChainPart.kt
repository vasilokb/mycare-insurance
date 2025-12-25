package ru.astondevs.mycare.service.impl.chain.commercial.impl

import org.springframework.core.annotation.Order
import org.springframework.stereotype.Component
import ru.astondevs.mycare.mapper.PropertyInsuranceMapper
import ru.astondevs.mycare.model.entity.PropertyInsurance
import ru.astondevs.mycare.repository.PropertyInsuranceRepository
import ru.astondevs.mycare.service.AddressService
import ru.astondevs.mycare.service.impl.chain.commercial.CommercialInsuranceCreateChainPart
import ru.astondevs.mycare.service.impl.dto.CommercialInsuranceProcessDto
import java.time.LocalDateTime

/**
 * Вторая часть [цепочки][CommercialInsuranceCreateChainPart] процессов
 *
 * @author Georgiy Panarin
 */
@Order(2)
@Component
class MapAndSaveCommercialPropertyInsuranceChainPart(
    private val addressService: AddressService,
    private val repository: PropertyInsuranceRepository,
    private val mapper: PropertyInsuranceMapper
) : CommercialInsuranceCreateChainPart {

    override fun process(previousData: CommercialInsuranceProcessDto): CommercialInsuranceProcessDto {
        val propertyInsurance: PropertyInsurance =
            mapper.mapCommercialProcessDtoToEntity(previousData)

        val address = addressService.findAddressById(previousData.addressId!!)
        propertyInsurance.address = address
        propertyInsurance.creationDate = LocalDateTime.now()
        val savedPropertyInsurance: PropertyInsurance =
            repository.save<PropertyInsurance>(propertyInsurance)

        return mapper.mapToCommercialProcessDto(savedPropertyInsurance)
    }
}
