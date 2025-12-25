package ru.astondevs.mycare.service.impl.chain.build.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.mapper.PropertyMapper;
import ru.astondevs.mycare.model.entity.Property;
import ru.astondevs.mycare.repository.PropertyRepository;
import ru.astondevs.mycare.service.impl.chain.build.BuildingPropertyInsuranceCreateChainPart;
import ru.astondevs.mycare.service.impl.dto.BuildingInsuranceProcessDto;

/**
 * Первая часть {@linkplain BuildingPropertyInsuranceCreateChainPart цепочки} процессов
 *
 * @author Georgiy Panarin
 */
@Order(1)
@Slf4j
@Component
@RequiredArgsConstructor
public class MapAndSaveBuildingPropertyChainPath implements
    BuildingPropertyInsuranceCreateChainPart {

    private final PropertyRepository repository;
    private final PropertyMapper mapper;

    @Override
    public BuildingInsuranceProcessDto process(BuildingInsuranceProcessDto previousData) {
        Property buildingProperty = mapper.mapProcessDtoToEntity(previousData);

        Property savedBuildingProperty = repository.save(buildingProperty);

        previousData.setPropertyId(savedBuildingProperty.getPropertyId());

        return previousData;
    }
}
