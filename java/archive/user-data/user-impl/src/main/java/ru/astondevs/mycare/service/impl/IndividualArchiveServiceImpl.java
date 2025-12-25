package ru.astondevs.mycare.service.impl;

import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.dto.individual.archive.IndividualArchiveDto;
import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.service.IndividualArchiveService;
import ru.astondevs.mycare.service.chain.archive.IndividualChainPart;
import ru.astondevs.mycare.service.chain.dto.PassportProcessDto;

/**
 * Реализация сервиса для обновления данных {@linkplain Individual} и сохранения старых данных
 * пользователя в архив
 */
@Service
@RequiredArgsConstructor
public class IndividualArchiveServiceImpl implements IndividualArchiveService {

    private final List<IndividualChainPart> chain;

    /**
     * Метод для обновления данных {@link Individual физ.лица} и сохранения старых данных в архив
     *
     * @param individualId         id пользователя
     * @param individualArchiveDto данные пользователя для обновления
     */
    @Override
    public void updateIndividualData(UUID individualId, IndividualArchiveDto individualArchiveDto) {
        PassportProcessDto dtoForProcess = PassportProcessDto.builder()
            .individualId(individualId)
            .individualArchiveDto(individualArchiveDto)
            .build();

        for (var chainPart : chain) {
            chainPart.process(dtoForProcess);
        }
    }
}
