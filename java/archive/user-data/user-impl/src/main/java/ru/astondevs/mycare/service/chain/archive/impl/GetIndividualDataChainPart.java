package ru.astondevs.mycare.service.chain.archive.impl;

import static ru.astondevs.mycare.util.TextConstants.INDIVIDUAL_NOT_FOUND;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.repository.IndividualRepository;
import ru.astondevs.mycare.service.chain.archive.IndividualChainPart;
import ru.astondevs.mycare.service.chain.dto.PassportProcessDto;

/**
 * Первая часть {@linkplain IndividualChainPart цепочки} процессов
 *
 * @author Egor Chagorov
 */
@Component
@Slf4j
@Order(1)
@RequiredArgsConstructor
public class GetIndividualDataChainPart implements IndividualChainPart {

    private final IndividualRepository repository;

    /**
     * Выполняет поиск {@link Individual физ.лица} по заданному id
     *
     * @param result Данные для обработки
     * @return {@link PassportProcessDto} с информацией о физ.лице
     */
    @Override
    public PassportProcessDto process(PassportProcessDto result) {
        Individual individual = repository.findById(result.getIndividualId())
            .orElseThrow(() -> new EntityNotFoundException
                (INDIVIDUAL_NOT_FOUND.get()
                    .concat(String.valueOf(result.getIndividualId()))));
        result.setIndividual(individual);

        return result;
    }
}
