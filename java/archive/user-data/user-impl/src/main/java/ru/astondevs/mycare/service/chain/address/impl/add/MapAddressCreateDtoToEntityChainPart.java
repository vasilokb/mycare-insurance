package ru.astondevs.mycare.service.chain.address.impl.add;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.mapper.address.AddressMapper;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.service.chain.address.AddressCreateChainPart;
import ru.astondevs.mycare.service.chain.dto.AddressCreateProcessDto;

/**
 * Вторая часть {@linkplain AddressCreateChainPart цепочки} процессов
 *
 * @author Filipp Stavcev
 */
@Component
@Slf4j
@Order(2)
@RequiredArgsConstructor
public class MapAddressCreateDtoToEntityChainPart implements AddressCreateChainPart {

    private final AddressMapper mapper;

    /**
     * Устанавливает объект {@link Address} в {@link AddressCreateProcessDto}
     *
     * @param previousData объект AddressCreateProcessDto, содержащий предыдущие данные
     * @return объект AddressCreateProcessDto с установленным объектом Address
     */
    @Override
    public AddressCreateProcessDto process(AddressCreateProcessDto previousData) {
        previousData.setAddress(mapper.mapToCreateEntity(previousData.getAddressToCreateDto()));

        return previousData;
    }
}
