package ru.astondevs.mycare.service.chain.address.impl.add;

import static ru.astondevs.mycare.util.TextConstants.INDIVIDUAL_NOT_FOUND;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.exception.NotFoundException;
import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.repository.IndividualRepository;
import ru.astondevs.mycare.service.chain.address.AddressCreateChainPart;
import ru.astondevs.mycare.service.chain.dto.AddressCreateProcessDto;

/**
 * Первая часть {@linkplain AddressCreateChainPart цепочки} процессов
 *
 * @author Filipp Stavcev
 */
@Component
@Slf4j
@Order(1)
@RequiredArgsConstructor
public class GetIndividualForAddressCreateChainPart implements AddressCreateChainPart {

    private final IndividualRepository repository;

    /**
     * Устанавливает объект {@link Individual} в объекте AddressCreateProcessDto
     *
     * @param previousData объект AddressCreateProcessDto, содержащий предыдущие данные
     * @return объект AddressCreateProcessDto с установленным объектом Individual
     * @throws NotFoundException если физ.лицо с заданным addressId не найден
     */
    @Override
    public AddressCreateProcessDto process(AddressCreateProcessDto previousData) {
        previousData.setIndividual(repository
            .findById(previousData.getAddressId())
            .orElseThrow(() -> new NotFoundException(INDIVIDUAL_NOT_FOUND.get())));

        return previousData;
    }
}
