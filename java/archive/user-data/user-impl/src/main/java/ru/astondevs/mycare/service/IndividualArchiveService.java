package ru.astondevs.mycare.service;

import java.util.UUID;
import ru.astondevs.mycare.dto.individual.archive.IndividualArchiveDto;
import ru.astondevs.mycare.model.entity.IndividualArchive;

/**
 * Сервис для работы с {@linkplain IndividualArchive архивом паспортных данных физ.лиц}
 *
 * @author Egor Chagorov
 */
public interface IndividualArchiveService {

    /**
     * Метод для обновления данных физ.лица в архиве
     *
     * @param individualId          id физ.лица
     * @param individualArchiveDto  данные архива физ.лица
     */
    void updateIndividualData(UUID individualId, IndividualArchiveDto individualArchiveDto);

}
