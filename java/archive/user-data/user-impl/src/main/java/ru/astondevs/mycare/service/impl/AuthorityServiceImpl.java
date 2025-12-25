package ru.astondevs.mycare.service.impl;

import static ru.astondevs.mycare.util.TextConstants.AUTHORITY_NOT_UPDATED;

import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.dto.authority.AuthorityUpdateDto;
import ru.astondevs.mycare.exception.NotUpdatedException;
import ru.astondevs.mycare.repository.AuthorityRepository;
import ru.astondevs.mycare.service.AuthorityService;

/**
 * Реализация сервиса для работы с документом-основанием
 *
 * @author Azimov Ruslan
 */
@Service
@RequiredArgsConstructor
public class AuthorityServiceImpl implements AuthorityService {

    private static final int UPDATE_FAILED = 0;

    private final AuthorityRepository repository;

    /**
     * Обновляет документ-основание
     *
     * @param companyId id компании чей документа-основания мы меняем
     * @param dto       данные для обновления документа-состояния
     */
    @Override
    public void updateAuthority(UUID companyId, AuthorityUpdateDto dto) {
        if (repository.updateAuthority(companyId, dto) == UPDATE_FAILED) {
            throw new NotUpdatedException(AUTHORITY_NOT_UPDATED.get());
        }
    }
}
