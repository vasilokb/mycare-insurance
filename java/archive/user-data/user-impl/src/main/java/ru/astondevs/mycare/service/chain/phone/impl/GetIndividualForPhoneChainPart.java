package ru.astondevs.mycare.service.chain.phone.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.service.IndividualService;
import ru.astondevs.mycare.service.chain.dto.PhoneProcessDto;
import ru.astondevs.mycare.service.chain.phone.PhoneChainPart;

/**
 * Первая часть {@linkplain PhoneChainPart цепочки} процессов
 *
 * @author Filipp Stavcev
 */
@Component
@Slf4j
@Order(1)
@RequiredArgsConstructor
public class GetIndividualForPhoneChainPart implements PhoneChainPart {

    private final IndividualService service;

    /**
     * Выполняет поиск {@link Individual физ.лица} по заданному id
     *
     * @param previousData Предыдущие данные для обработки
     * @return PhoneProcessDto с информацией о найденном индивидуальном пользователе
     */
    @Override
    public PhoneProcessDto process(PhoneProcessDto previousData) {
        Individual individual = service.findById(previousData.getIndividualID());
        previousData.setIndividual(individual);

        return previousData;
    }
}
