package ru.astondevs.mycare.service.impl;

import static ru.astondevs.mycare.util.TextConstants.PERSON_FOR_CONTACT_NOT_FOUND;

import jakarta.persistence.EntityNotFoundException;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.dto.person.PersonForContactUpdateDto;
import ru.astondevs.mycare.model.entity.PersonForContact;
import ru.astondevs.mycare.repository.PersonForContactRepository;

/**
 * Реализация сервиса для работы с {@linkplain PersonForContact}
 *
 * @author Egor Chagorov
 */
@Service
@RequiredArgsConstructor
public class PersonForContactService {

    private static final int UPDATE_FAILED = 0;

    private final PersonForContactRepository repository;

    /**
     * Обновляет PersonForContact
     *
     * @param companyId идентификатор компании
     * @param dto       объект с информацией о представителе компании
     */
    public void updatePersonForContact(UUID companyId, PersonForContactUpdateDto dto) {
        if (repository.updatePersonForContact(companyId, dto) == UPDATE_FAILED) {
            throw new EntityNotFoundException(PERSON_FOR_CONTACT_NOT_FOUND.get());
        }
    }

    public void create(UUID companyId, PersonForContactUpdateDto dto) {
        repository.createPersonForContact(companyId, dto);
    }
}
