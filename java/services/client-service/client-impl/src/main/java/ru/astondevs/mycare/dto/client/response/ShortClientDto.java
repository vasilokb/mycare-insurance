package ru.astondevs.mycare.dto.client.response;

import lombok.Data;
import ru.astondevs.mycare.model.enums.ClientStatus;
import ru.astondevs.mycare.model.enums.ClientType;
import ru.astondevs.mycare.model.enums.Gender;

import java.time.LocalDate;
import java.util.UUID;

/**
 * Класс для создания DTO всех типов пользователей с краткой информацией о них
 *
 * @author Mikhail Ermakov
 */
@Data
public class ShortClientDto {

    private final UUID id;
    private final ClientType clientType;
    private final String firstName;
    private final String lastName;
    private final String middleName;
    private final LocalDate birthDate;
    private final Gender gender;
    private final ClientStatus status;
}
