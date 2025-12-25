package ru.astondevs.mycare.service.chain.address.impl.update;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.service.IndividualService;
import ru.astondevs.mycare.service.chain.address.AddressUpdateChainPart;
import ru.astondevs.mycare.service.chain.dto.AddressUpdateProcessDto;

/**
 * Первая часть {@linkplain AddressUpdateChainPart цепочки} процессов
 *
 * @author Filipp Stavcev
 */
@Component
@Slf4j
@Order(1)
@RequiredArgsConstructor
public class GetIndividualForAddressUpdateChainPart implements AddressUpdateChainPart {

    private final IndividualService service;

    /**
     * Выполняет поиск {@link Individual физ.лица} по заданному id
     *
     * @param previousData Предыдущие данные для обработки
     * @return {@link AddressUpdateProcessDto}
     */
    @Override
    public AddressUpdateProcessDto process(AddressUpdateProcessDto previousData) {
        Individual individual = getIndividual(previousData);

        previousData.setIndividual(individual);

        return previousData;
    }

    private Individual getIndividual(AddressUpdateProcessDto previousData) {
        return service.findById(previousData.getIndividualID());
    }
}
