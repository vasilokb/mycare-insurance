package ru.astondevs.mycare.service.impl;

import static ru.astondevs.mycare.util.TextConstants.INDIVIDUAL_NOT_FOUND;

import jakarta.persistence.EntityNotFoundException;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.dto.id.IndividualIdDto;
import ru.astondevs.mycare.dto.individual.IndividualDto;
import ru.astondevs.mycare.exception.NotFoundException;
import ru.astondevs.mycare.mapper.individual.IndividualMapper;
import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.repository.IndividualRepository;
import ru.astondevs.mycare.service.IndividualService;

/**
 * Реализация сервиса для работы с {@linkplain Individual}
 *
 * @author Filipp Stavcev
 */
@Service
@RequiredArgsConstructor
public class IndividualServiceImpl implements IndividualService {

    private final IndividualRepository repository;
    private final IndividualMapper mapper;

    /**
     * Найти {@link Individual физ.лицо} по id
     *
     * @param id id физ.лица
     * @return Найденное физ.лицо
     * @throws EntityNotFoundException если физ.лицо не найдено
     */
    @Override
    public Individual findById(UUID id) {
        return repository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException
                (String.format(INDIVIDUAL_NOT_FOUND.get(),
                id)));
    }

    /**
     * Добавить новое {@link Individual физ.лицо}
     *
     * @param dto {@link IndividualDto} Объект физ.лица для добавления
     */
    @Override
    public IndividualIdDto add(IndividualDto dto) {
        Individual individual = mapper.toEntity(dto);
        individual.setRegistrationDate(LocalDateTime.now());
        individual.setFeedbackAllowed(true);

        return IndividualIdDto
            .builder()
            .individualId(repository.save(individual).getIndividualId())
            .build();
    }

    /**
     * Регистрация {@link Individual}
     *
     * @param dto {@link IndividualDto} Объект физ.лица для регистрации
     */
    @Override
    public IndividualIdDto create(IndividualDto dto) {
        Individual individual = mapper.toEntity(dto);
        individual.setRegistrationDate(LocalDateTime.now());
        individual.setFeedbackAllowed(true);

        return IndividualIdDto
            .builder()
            .individualId(repository.save(individual).getIndividualId())
            .build();
    }

    /**
     * Поиск данных о {@link Individual физ.лице} по id
     *
     * @param individualId id в формате UUID
     * @return Объект IndividualDTO, представляющий компанию
     * @throws NotFoundException Если физ.лицо с указанным id не найдено
     */
    @Override
    public IndividualDto get(UUID individualId) {
        return repository.findById(individualId)
            .map(mapper::toIndividualDto)
            .orElseThrow(() -> new NotFoundException(INDIVIDUAL_NOT_FOUND.get()));
    }
}
