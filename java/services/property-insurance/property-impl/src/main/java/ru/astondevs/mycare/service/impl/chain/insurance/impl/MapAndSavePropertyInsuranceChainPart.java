package ru.astondevs.mycare.service.impl.chain.insurance.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.mapper.PropertyInsuranceMapper;
import ru.astondevs.mycare.model.entity.PropertyInsurance;
import ru.astondevs.mycare.repository.PropertyInsuranceRepository;
import ru.astondevs.mycare.service.impl.chain.insurance.PropertyInsuranceCreateChainPart;
import ru.astondevs.mycare.service.impl.dto.ApartmentInsuranceProcessDto;

/**
 * Реализация {@link PropertyInsuranceCreateChainPart}, ответственная за отображение и сохранение
 * сущностей {@link PropertyInsurance}
 *
 * <p>Этот компонент обрабатывает процесс преобразования DTO {@link PropertyInsurance} в сущность и
 * её сохранение в базу данных.</p>
 */
@Order(3)
@Component
@RequiredArgsConstructor
public class MapAndSavePropertyInsuranceChainPart implements PropertyInsuranceCreateChainPart {

    private final PropertyInsuranceRepository repository;
    private final PropertyInsuranceMapper propertyInsuranceMapper;

    /**
     * Обрабатывает переданный {@link ApartmentInsuranceProcessDto}, чтобы отобразить и сохранить
     * сущность {@link PropertyInsurance}
     *
     * @param previousData DTO, содержащий информацию о страховании имущества для обработки
     * @return обновленный {@link ApartmentInsuranceProcessDto} с сохраненным объектом страхования
     */
    @Override
    public ApartmentInsuranceProcessDto process(ApartmentInsuranceProcessDto previousData) {
        PropertyInsurance propertyInsurance = propertyInsuranceMapper.mapToEntity(previousData);
        propertyInsurance.setIndividualId(previousData.getIndividualId());
        repository.save(propertyInsurance);

        previousData.setPropertyInsurance(propertyInsuranceMapper.mapToDto(propertyInsurance));

        return previousData;
    }
}
