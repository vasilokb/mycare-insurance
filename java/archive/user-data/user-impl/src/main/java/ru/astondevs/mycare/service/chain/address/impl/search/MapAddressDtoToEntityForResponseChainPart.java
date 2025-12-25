package ru.astondevs.mycare.service.chain.address.impl.search;

import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ru.astondevs.mycare.dto.address.AddressCreateDto;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.mapper.address.AddressMapper;
import ru.astondevs.mycare.service.chain.address.AddressSearchChainPart;
import ru.astondevs.mycare.service.chain.dto.AddressCreateProcessForSearchDto;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * Вторая часть {@linkplain AddressSearchChainPart цепочки} процессов
 *
 * @author Pavel Zhykhar
 */
@RequiredArgsConstructor
@Slf4j
@Component
@Order(2)
public class MapAddressDtoToEntityForResponseChainPart implements AddressSearchChainPart {

    private final AddressMapper mapper;

    /**
     * Преобразует список {@link Address} в список {@link AddressCreateDto} и обновляет объект {@link AddressCreateProcessForSearchDto}
     *
     * @param previousData объект {@link AddressCreateProcessForSearchDto} содержащий список адресов. Метод преобразует этот список в DTO и обновляет объект
     * @return объект {@link AddressCreateProcessForSearchDto} с обновленным списком {@link AddressCreateDto}
     */
    @Override
    public AddressCreateProcessForSearchDto process(AddressCreateProcessForSearchDto previousData) {
        log.info("Starting process in MapAddressDtoToEntityForResponseChainPart");
        List<AddressCreateDto> addressDtoList = previousData
            .getAddresses().stream()
            .map(mapper::mapToDto)
            .toList();

        previousData.setAddressDto(addressDtoList);
        log.info("Finished process in MapAddressDtoToEntityForResponseChainPart");

        return previousData;
    }
}

