package ru.astondevs.mycare.service.impl.chain.build.impl

import org.springframework.core.annotation.Order
import org.springframework.stereotype.Component
import ru.astondevs.mycare.mapper.PropertyInsuranceMapper
import ru.astondevs.mycare.model.entity.PropertyInsurance
import ru.astondevs.mycare.repository.PropertyInsuranceRepository
import ru.astondevs.mycare.service.AddressService
import ru.astondevs.mycare.service.impl.chain.build.BuildingPropertyInsuranceCreateChainPart
import ru.astondevs.mycare.service.impl.dto.BuildingInsuranceProcessDto
import java.time.LocalDateTime

/**
 * Вторая часть [цепочки][BuildingPropertyInsuranceCreateChainPart] процессов
 *
 * @author Georgiy Panarin
 */
@Order(2)
@Component
class MapAndSaveBuildingPropertyInsuranceChainPart(
    private val addressService: AddressService,
    private val repository: PropertyInsuranceRepository,
    private val mapper: PropertyInsuranceMapper
) : BuildingPropertyInsuranceCreateChainPart {


    override fun process(previousData: BuildingInsuranceProcessDto): BuildingInsuranceProcessDto {
        val propertyInsurance: PropertyInsurance =
            mapper.mapBuildingProcessDtoToEntity(previousData)

        val address = addressService.findAddressById(previousData.addressId!!)

        propertyInsurance.address = address
        propertyInsurance.creationDate = LocalDateTime.now()
        val savedPropertyInsurance: PropertyInsurance =
            repository.save<PropertyInsurance>(propertyInsurance)

        return mapper.mapToBuildingProcessDto(savedPropertyInsurance)
    }
}
