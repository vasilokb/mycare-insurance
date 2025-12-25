package ru.astondevs.mycare.service.impl.chain.insurance.impl

import org.springframework.core.annotation.Order
import org.springframework.stereotype.Component
import ru.astondevs.mycare.mapper.PropertyInsuranceMapper
import ru.astondevs.mycare.model.entity.PropertyInsurance
import ru.astondevs.mycare.repository.PropertyInsuranceRepository
import ru.astondevs.mycare.service.impl.chain.insurance.PropertyInsuranceCreateChainPart
import ru.astondevs.mycare.service.impl.dto.ApartmentInsuranceProcessDto

/**
 * Реализация [PropertyInsuranceCreateChainPart], ответственная за отображение и сохранение
 * сущностей [PropertyInsurance]
 *
 *
 * Этот компонент обрабатывает процесс преобразования DTO [PropertyInsurance] в сущность и
 * её сохранение в базу данных.
 */
@Order(3)
@Component
class MapAndSavePropertyInsuranceChainPart(
    private val propertyInsuranceMapper: PropertyInsuranceMapper,
    private val repository: PropertyInsuranceRepository
) : PropertyInsuranceCreateChainPart {

    /**
     * Обрабатывает переданный [ApartmentInsuranceProcessDto], чтобы отобразить и сохранить
     * сущность [PropertyInsurance]
     *
     * @param previousData DTO, содержащий информацию о страховании имущества для обработки
     * @return обновленный [ApartmentInsuranceProcessDto] с сохраненным объектом страхования
     */
    override fun process(previousData: ApartmentInsuranceProcessDto): ApartmentInsuranceProcessDto {
        val propertyInsurance: PropertyInsurance = propertyInsuranceMapper.mapToEntity(previousData)
        propertyInsurance.individualId = previousData.individualId
        repository.save(propertyInsurance)

        previousData.propertyInsurance = propertyInsuranceMapper.mapToDto(propertyInsurance)

        return previousData
    }
}
