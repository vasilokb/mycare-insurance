package ru.astondevs.mycare.service.impl.chain.insurance.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.mapper.AddressMapper;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.repository.AddressRepository;
import ru.astondevs.mycare.service.impl.chain.insurance.PropertyInsuranceCreateChainPart;
import ru.astondevs.mycare.service.impl.dto.ApartmentInsuranceProcessDto;

/**
 * Реализация {@link PropertyInsuranceCreateChainPart}, ответственная за отображение и сохранение сущностей {@link Address}
 *
 * <p>Этот компонент обрабатывает процесс преобразования DTO {@link Address} в сущность и её сохранение в базу данных</p>
 *
 */
@Order(1)
@Component
@RequiredArgsConstructor
public class MapAndSaveAddressChainPart implements PropertyInsuranceCreateChainPart {

    private final AddressRepository repository;
    private final AddressMapper addressMapper;

    /**
     * Обрабатывает переданный {@link ApartmentInsuranceProcessDto}, чтобы отобразить и сохранить сущность {@link Address}
     *
     * @param previousData DTO, содержащий информацию об адресе для обработки
     * @return обновленный {@link ApartmentInsuranceProcessDto} с сохраненным адресом
     */
    @Override
    public ApartmentInsuranceProcessDto process(ApartmentInsuranceProcessDto previousData) {
        Address address = addressMapper.mapToEntity(previousData.getAddress());

        address = repository.save(address);

        previousData.setAddress(addressMapper.mapToDto(address));

        return previousData;
    }
}
