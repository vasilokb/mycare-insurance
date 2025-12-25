package ru.astondevs.mycare.service;

import java.util.UUID;
import org.springframework.http.ResponseEntity;
import ru.astondevs.mycare.dto.id.IndividualIdDto;
import ru.astondevs.mycare.dto.individual.IndividualDto;
import ru.astondevs.mycare.model.entity.Individual;

/**
 * Сервис для работы с информацией о {@linkplain Individual физ.лицах}
 *
 * @author Filipp Stavcev
 */
public interface IndividualService {

    /**
     * Найти физ.лицо по его id
     *
     * @param id id физ.лица
     * @return Найденное физ.лицо
     */
    Individual findById(UUID id);

    /**
     * Возвращает информацию о физ.лице по его id
     *
     * @param id id физ.лица
     * @return Объект IndividualDTO, представляющий компанию, в случае успешного поиска
     */
    IndividualDto get(UUID id);

    /**
     * Добавить новое физ.лицо
     *
     * @param {@link IndividualDto} Объект физ.лица для добавления
     */
    IndividualIdDto add(IndividualDto dto);

    /**
     * Добавить новое физ.лицо
     *
     * @param {@link IndividualDto} Объект физ.лица для добавления
     */
    IndividualIdDto create(IndividualDto dto);
}
