package ru.astondevs.mycare.service.chain.address.impl.update;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.repository.AddressRepository;
import ru.astondevs.mycare.service.chain.address.AddressUpdateChainPart;
import ru.astondevs.mycare.service.chain.dto.AddressUpdateProcessDto;

/**
 * Третья часть {@linkplain AddressUpdateChainPart цепочки} процессов.
 *
 * @author Filipp Stavcev
 */
@Component
@Slf4j
@Order(3)
@RequiredArgsConstructor
public class SaveAddressEntityUpdateChainPart implements AddressUpdateChainPart {

    private final AddressRepository repository;

    /**
     * Сохраняет {@link Address} в репозиторий
     *
     * @param previousData Предыдущие данные для обработки
     * @return {@link AddressUpdateProcessDto} с обновленной информацией об адресе
     */
    @Override
    public AddressUpdateProcessDto process(AddressUpdateProcessDto previousData) {
        repository.save(previousData.getAddress());
        
        return previousData;
    }
}
