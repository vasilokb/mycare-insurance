package ru.astondevs.mycare.service.chain.individual.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.dto.individual.IndividualAddressPhoneDto;
import ru.astondevs.mycare.mapper.individual.IndividualMapper;
import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.repository.IndividualRepository;
import ru.astondevs.mycare.service.chain.dto.IndividualProcessDto;
import ru.astondevs.mycare.service.chain.individual.IndividualChainPart;

/**
 * Первая часть {@linkplain IndividualChainPart цепочки} процессов
 *
 * @author Dmitrii Baltashov
 */
@Component
@Slf4j
@Order(1)
@RequiredArgsConstructor
public class MapAndSaveIndividualChainPart implements IndividualChainPart {

    private final IndividualMapper mapper;
    private final IndividualRepository repository;

    /**
     * Метод для обработки данных {@link Individual} и сохранения их в базе данных
     *
     * @param previous DTO, содержащий данные физ.лица для обработки
     * @return {@link IndividualProcessDto} с обновленными данными физ.лица
     */
    @Override
    public IndividualProcessDto process(IndividualProcessDto previous) {
        Individual individual = getIndividual(previous);

        previous.setIndividual(individual);

        return previous;
    }

    /**
     * Преобразует объект {@link IndividualAddressPhoneDto} в {@link Individual}, сохраняет его
     * и возвращает сохраненный объект
     *
     * @param previous объект {@link IndividualProcessDto}, содержащий данные для преобразования
     * @return сохраненный объект {@link Individual}
     */
    private Individual getIndividual(IndividualProcessDto previous) {
        Individual individual = mapper.mapToEntity(previous.getIndividualAddressPhoneDto());
        individual = repository.save(individual);

        return individual;
    }
}
