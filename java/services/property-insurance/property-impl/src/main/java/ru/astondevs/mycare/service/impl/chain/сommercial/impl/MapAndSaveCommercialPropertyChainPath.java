package ru.astondevs.mycare.service.impl.chain.сommercial.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.mapper.PropertyMapper;
import ru.astondevs.mycare.model.entity.Property;
import ru.astondevs.mycare.repository.PropertyRepository;
import ru.astondevs.mycare.service.impl.chain.сommercial.CommercialInsuranceCreateChainPart;
import ru.astondevs.mycare.service.impl.dto.CommercialInsuranceProcessDto;

/**
 * Первая часть {@linkplain CommercialInsuranceCreateChainPart цепочки} процессов
 *
 * @author Georgiy Panarin
 */
@Order(1)
@Slf4j
@Component
@RequiredArgsConstructor
public class MapAndSaveCommercialPropertyChainPath implements CommercialInsuranceCreateChainPart {

    private final PropertyRepository repository;
    private final PropertyMapper mapper;

    @Override
    public CommercialInsuranceProcessDto process(CommercialInsuranceProcessDto previousData) {
        Property commercialProperty = mapper.mapProcessCommercialDtoToEntity(previousData);

        Property savedCommercialProperty = repository.save(commercialProperty);

        previousData.setPropertyId(savedCommercialProperty.getPropertyId());

        return previousData;
    }
}