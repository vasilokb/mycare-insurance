package ru.astondevs.mycare.service.chain.address.impl.add;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.repository.AddressRepository;
import ru.astondevs.mycare.service.chain.address.AddressCreateChainPart;
import ru.astondevs.mycare.service.chain.dto.AddressCreateProcessDto;

/**
 * Третья часть {@linkplain AddressCreateChainPart цепочки} процессов
 *
 * @author Filipp Stavcev
 */
@Component
@Slf4j
@Order(3)
@RequiredArgsConstructor
public class SaveAddressCreateEntityChainPart implements AddressCreateChainPart {

    private final AddressRepository repository;

    /**
     * Обрабатывает предыдущие данные, получая объект Address и сохраняя его в репозитории
     *
     * @param previousData объект AddressCreateProcessDto, содержащий предыдущие данные
     * @return объект AddressCreateProcessDto с обновленными данными
     */
    @Override
    public AddressCreateProcessDto process(AddressCreateProcessDto previousData) {
        Address address = getAddress(previousData);

        repository.save(address);

        return previousData;
    }

    /**
     * Получает объект Address из предыдущих данных и устанавливает в него
     * объект Individual.
     *
     * @param previousData объект AddressCreateProcessDto, содержащий предыдущие данные
     * @return объект Address с установленным объектом Individual
     */
    private Address getAddress(AddressCreateProcessDto previousData) {
        Address address = previousData.getAddress();
        address.setIndividual(previousData.getIndividual());

        return address;
    }
}
