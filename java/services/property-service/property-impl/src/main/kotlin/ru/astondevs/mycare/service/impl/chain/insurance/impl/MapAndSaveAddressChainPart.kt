package ru.astondevs.mycare.service.impl.chain.insurance.impl

import org.springframework.core.annotation.Order
import org.springframework.stereotype.Component
import ru.astondevs.mycare.mapper.AddressMapper
import ru.astondevs.mycare.model.entity.Address
import ru.astondevs.mycare.repository.AddressRepository
import ru.astondevs.mycare.service.impl.chain.insurance.PropertyInsuranceCreateChainPart
import ru.astondevs.mycare.service.impl.dto.ApartmentInsuranceProcessDto

/**
 * Реализация [PropertyInsuranceCreateChainPart], ответственная за отображение и сохранение сущностей [Address]
 *
 *
 * Этот компонент обрабатывает процесс преобразования DTO [Address] в сущность и её сохранение в базу данных
 *
 */
@Order(1)
@Component
class MapAndSaveAddressChainPart(
    private val repository: AddressRepository,
    private val addressMapper: AddressMapper
) : PropertyInsuranceCreateChainPart {

    /**
     * Обрабатывает переданный [ApartmentInsuranceProcessDto], чтобы отобразить и сохранить сущность [Address]
     *
     * @param previousData DTO, содержащий информацию об адресе для обработки
     * @return обновленный [ApartmentInsuranceProcessDto] с сохраненным адресом
     */
    override fun process(previousData: ApartmentInsuranceProcessDto): ApartmentInsuranceProcessDto {
        var address = addressMapper.mapToEntity(previousData.address!!)

        address = repository.save(address)

        previousData.address = addressMapper.mapToDto(address)

        return previousData
    }
}
