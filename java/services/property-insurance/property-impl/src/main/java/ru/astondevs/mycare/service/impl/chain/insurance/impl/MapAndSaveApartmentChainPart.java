package ru.astondevs.mycare.service.impl.chain.insurance.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.mapper.PropertyMapper;
import ru.astondevs.mycare.model.entity.Property;
import ru.astondevs.mycare.repository.PropertyRepository;
import ru.astondevs.mycare.service.impl.chain.insurance.PropertyInsuranceCreateChainPart;
import ru.astondevs.mycare.service.impl.dto.ApartmentInsuranceProcessDto;

/**
 * Реализация {@link PropertyInsuranceCreateChainPart}, ответственная за отображение и сохранение сущностей {@link Property}.
 *
 * <p>Этот компонент обрабатывает процесс преобразования DTO {@link Property} в сущность и её сохранение в базу данных</p>
 *
 */
@Order(2)
@Component
@RequiredArgsConstructor
public class MapAndSaveApartmentChainPart implements PropertyInsuranceCreateChainPart {

    private final PropertyRepository repository;
    private final PropertyMapper propertyMapper;

    /**
     * Обрабатывает переданный {@link ApartmentInsuranceProcessDto}, чтобы отобразить и сохранить сущность {@link Property}
     *
     * @param previousData DTO, содержащий информацию о квартире для обработки
     * @return обновленный {@link ApartmentInsuranceProcessDto} с сохраненным объектом квартиры
     */
    @Override
    public ApartmentInsuranceProcessDto process(ApartmentInsuranceProcessDto previousData) {
        Property property = propertyMapper.mapToEntity(previousData.getApartmentParameters());

        repository.save(property);

        previousData.setApartmentParameters(propertyMapper.mapToApartmentDto(property));

        return previousData;
    }
}
