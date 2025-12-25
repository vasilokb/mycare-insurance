package ru.astondevs.mycare.service.impl.chain.сommercial.impl;

import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.mapper.PropertyInsuranceMapper;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.model.entity.PropertyInsurance;
import ru.astondevs.mycare.repository.PropertyInsuranceRepository;
import ru.astondevs.mycare.service.AddressService;
import ru.astondevs.mycare.service.impl.chain.сommercial.CommercialInsuranceCreateChainPart;
import ru.astondevs.mycare.service.impl.dto.CommercialInsuranceProcessDto;

/**
 * Вторая часть {@linkplain CommercialInsuranceCreateChainPart цепочки} процессов
 *
 * @author Georgiy Panarin
 */
@Order(2)
@Slf4j
@Component
@RequiredArgsConstructor
public class MapAndSaveCommercialPropertyInsuranceChainPart implements
    CommercialInsuranceCreateChainPart {

    private final AddressService addressService;

    private final PropertyInsuranceRepository repository;
    private final PropertyInsuranceMapper mapper;

    @Override
    public CommercialInsuranceProcessDto process(CommercialInsuranceProcessDto previousData) {
        PropertyInsurance propertyInsurance = mapper.mapCommercialProcessDtoToEntity(previousData);

        Address address = addressService.findAddressById(previousData.getAddressId());
        propertyInsurance.setAddress(address);
        propertyInsurance.setCreationDate(LocalDateTime.now());
        PropertyInsurance savedPropertyInsurance = repository.save(propertyInsurance);

        return mapper.mapToCommercialProcessDto(savedPropertyInsurance);
    }

}
