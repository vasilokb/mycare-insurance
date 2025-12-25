package ru.astondevs.mycare.service;

import java.util.UUID;
import ru.astondevs.mycare.dto.authority.AuthorityUpdateDto;
import ru.astondevs.mycare.model.entity.Authority;

/**
 * Сервис для работы с {@linkplain Authority документом-основанием}
 *
 * @author Azimov Ruslan
 */
public interface AuthorityService {

    /**
     * Обновляет документ-основания
     *
     * @param companyId id компании чей документа-основания мы меняем
     * @param dto данные для обновления документа-состояния
     */
    void updateAuthority(UUID companyId, AuthorityUpdateDto dto);
}
