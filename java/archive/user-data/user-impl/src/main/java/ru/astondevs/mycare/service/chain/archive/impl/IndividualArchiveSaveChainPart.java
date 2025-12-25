package ru.astondevs.mycare.service.chain.archive.impl;

import java.time.Instant;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.mapper.individual.IndividualMapper;
import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.model.entity.IndividualArchive;
import ru.astondevs.mycare.repository.IndividualArchiveRepository;
import ru.astondevs.mycare.service.chain.archive.IndividualChainPart;
import ru.astondevs.mycare.service.chain.dto.PassportProcessDto;

/**
 * Вторая часть {@linkplain IndividualChainPart цепочки} процессов
 *
 * @author Egor Chagorov
 */
@Component
@Slf4j
@Order(2)
@RequiredArgsConstructor
public class IndividualArchiveSaveChainPart implements IndividualChainPart {

    private final IndividualMapper mapper;
    private final IndividualArchiveRepository repository;

    /**
     * Сохраняет данные {@link Individual физ.лица} в архиве на основе данных
     * {@link PassportProcessDto}
     *
     * @param result объект {@link PassportProcessDto}, содержащий данные физ.лица
     * @return объект {@link PassportProcessDto} с сохраненными данными в архиве
     */
    @Override
    public PassportProcessDto process(PassportProcessDto result) {
        IndividualArchive archive = mapper
            .toIndividualArchive(result.getIndividual())
            .setIndividual(result.getIndividual())
            .setDeactivationDate(Instant.now());
        repository.save(archive);

        return result;
    }
}
