package ru.astondevs.mycare.service.impl.chain.insurance.impl

import org.springframework.core.annotation.Order
import org.springframework.stereotype.Component
import ru.astondevs.mycare.mapper.PropertyMapper
import ru.astondevs.mycare.model.entity.Property
import ru.astondevs.mycare.repository.PropertyRepository
import ru.astondevs.mycare.service.impl.chain.insurance.PropertyInsuranceCreateChainPart
import ru.astondevs.mycare.service.impl.dto.ApartmentInsuranceProcessDto

/**
 * Реализация [PropertyInsuranceCreateChainPart], ответственная за отображение и сохранение сущностей [Property].
 *
 *
 * Этот компонент обрабатывает процесс преобразования DTO [Property] в сущность и её сохранение в базу данных
 *
 */
@Order(2)
@Component
class MapAndSaveApartmentChainPart(
    private val repository: PropertyRepository,
    private val propertyMapper: PropertyMapper
) : PropertyInsuranceCreateChainPart {

    /**
     * Обрабатывает переданный [ApartmentInsuranceProcessDto], чтобы отобразить и сохранить сущность [Property]
     *
     * @param previousData DTO, содержащий информацию о квартире для обработки
     * @return обновленный [ApartmentInsuranceProcessDto] с сохраненным объектом квартиры
     */
    override fun process(previousData: ApartmentInsuranceProcessDto): ApartmentInsuranceProcessDto {
        val property = propertyMapper.mapToEntity(previousData.apartmentParameters!!)

        repository.save(property)

        previousData.apartmentParameters = propertyMapper.mapToApartmentDto(property)

        return previousData
    }
}
