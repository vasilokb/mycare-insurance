package ru.astondevs.mycare.service.chain.address.impl.update;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.dto.address.AddressUpdateDto;
import ru.astondevs.mycare.mapper.address.AddressMapper;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.service.chain.address.AddressUpdateChainPart;
import ru.astondevs.mycare.service.chain.dto.AddressUpdateProcessDto;

/**
 * Вторая часть {@linkplain AddressUpdateChainPart цепочки} процессов
 *
 * @author Filipp Stavcev
 */
@Component
@Slf4j
@Order(2)
@RequiredArgsConstructor
public class MapAddressDtoToEntityUpdateChainPart implements AddressUpdateChainPart {

    private final AddressMapper mapper;

    /**
     * Преобразует данные из {@link AddressUpdateDto} в {@link Address} и устанавливает связь с {@link Individual физ.лицом}
     *
     * @param previousData Предыдущие данные для обработки, содержащие AddressDto и индивидуальное лицо
     * @return {@link AddressUpdateProcessDto} обновленной информацией об адресе
     */
    @Override
    public AddressUpdateProcessDto process(AddressUpdateProcessDto previousData) {
        Address address = getAddress(previousData);

        previousData.setAddress(address);

        return previousData;
    }

    /**
     * Преобразует данные из DTO в сущность Address и устанавливает в неё {@link Individual}
     *
     * @param previousData объект AddressUpdateProcessDto, содержащий данные для обновления
     * @return объект Address с установленным объектом Individual
     */
    private Address getAddress(AddressUpdateProcessDto previousData) {
        Address address = mapper.mapToUpdateEntity(previousData.getAddressUpdateDto());
        address.setIndividual(previousData.getIndividual());

        return address;
    }
}
