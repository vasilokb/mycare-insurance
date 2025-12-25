package ru.astondevs.mycare.dto.employee.response;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * DTO-ответ с полным профилем сотрудника.
 *
 * @param id           UUID идентификатор сотрудника
 * @param personalData Персональная информация сотрудника
 * @param passportData Паспортная информация сотрудника
 * @param addresses    Адресная информация сотрудника
 * @param contacts     Контактная информация сотрудника
 * @param office       Информация об офисе сотрудника
 * @param updatedAt    Дата и время последнего обновления профиля
 */
public record EmployeeProfileFullResponseDto(
    UUID id,
    PersonalDataDto personalData,
    PassportDataDto passportData,
    AddressesDto addresses,
    ContactsDto contacts,
    OfficeDto office,
    LocalDateTime updatedAt
) {

}
