package ru.astondevs.mycare.service.chain.address.impl.search;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ru.astondevs.mycare.service.chain.dto.AddressCreateProcessForSearchDto;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.repository.AddressRepository;
import ru.astondevs.mycare.service.chain.address.AddressSearchChainPart;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import java.util.List;

/**
 * Первая часть {@linkplain AddressSearchChainPart цепочки} процессов
 *
 * @author Pavel Zhykhar
 */
@RequiredArgsConstructor
@Slf4j
@Component
@Order(1)
public class GetAddressByIndividualIdForResponseChainPart implements AddressSearchChainPart {

    private final AddressRepository repository;

    /**
     * Находит адреса по id физ. лица и обновляет {@link AddressCreateProcessForSearchDto} с найденными адресами
     *
     * @param previousData объект {@link AddressCreateProcessForSearchDto} содержащий id физ. лица. и адреса
     * @return обновленный объект {@link AddressCreateProcessForSearchDto} с добавленным списком адресов и id физ. лица.
     */
    @Override
    public AddressCreateProcessForSearchDto process(AddressCreateProcessForSearchDto previousData) {
       log.info("Starting process in GetAddressByIndividualIdForResponseChainPart");
        List<Address> addresses = repository
            .findAddressByIndividualId(previousData.getIndividualId());

        previousData.setAddresses(addresses);
        log.info("Finished process in GetAddressByIndividualIdForResponseChainPart");

        return previousData;
    }
}

