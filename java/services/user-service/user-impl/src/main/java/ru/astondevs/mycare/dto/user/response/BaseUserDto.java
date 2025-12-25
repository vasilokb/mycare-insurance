package ru.astondevs.mycare.dto.user.response;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import lombok.Getter;
import lombok.experimental.SuperBuilder;
import ru.astondevs.mycare.dto.document.response.DocumentResponseDto;
import ru.astondevs.mycare.dto.passport.response.PassportResponseDto;
import ru.astondevs.mycare.model.enums.Gender;
import ru.astondevs.mycare.model.enums.UserType;

/**
 * Базовый класс для создания DTO всех типов пользователей
 *
 * @author Mikhail Snikhovskii
 */
@SuperBuilder
@Getter
public abstract class BaseUserDto {
    private final UUID id;
    private final String email;
    private final String phone;
    private final String firstName;
    private final String lastName;
    private final String middleName;
    private final LocalDate birthDate;
    private final Gender gender;
    private final UserType userType;
    private final LocalDateTime creationTime;
    private final LocalDateTime updateTime;
    private final LocalDateTime blockTime;
    private final UUID keycloakId;
    private final String fcmToken;
    private final PassportResponseDto passport;
    private final List<DocumentResponseDto> documents;
}
