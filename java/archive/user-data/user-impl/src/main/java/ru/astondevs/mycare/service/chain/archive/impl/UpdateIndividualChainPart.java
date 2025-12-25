package ru.astondevs.mycare.service.chain.archive.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.mapper.individual.IndividualMapper;
import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.repository.IndividualRepository;
import ru.astondevs.mycare.service.chain.archive.IndividualChainPart;
import ru.astondevs.mycare.service.chain.dto.PassportProcessDto;

/**
 * Третья часть {@linkplain IndividualChainPart цепочки} процессов
 *
 * @author Egor Chagorov
 */
@Component
@Slf4j
@Order(3)
@RequiredArgsConstructor
public class UpdateIndividualChainPart implements IndividualChainPart {

    private final IndividualMapper mapper;
    private final IndividualRepository repository;

    /**
     * Выполняет обновление данных {@link Individual Физ.лица} на основе данных {@link PassportProcessDto}
     *
     * @param result объект {@link PassportProcessDto}, содержащий данные для обновления
     *                     физ.лица
     * @return объект {@link PassportProcessDto} с обновленными данными физ.лица
     */
    @Override
    public PassportProcessDto process(PassportProcessDto result) {
        mapper.updateIndividualFromArchiveDto(result.getIndividualArchiveDto(),
                result.getIndividual());

        repository.save(result.getIndividual());

        return result;
    }
}
