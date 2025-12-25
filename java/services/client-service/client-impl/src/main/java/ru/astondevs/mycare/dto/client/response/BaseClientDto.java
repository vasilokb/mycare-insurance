package ru.astondevs.mycare.dto.client.response;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import ru.astondevs.mycare.dto.document.response.DocumentResponseDto;
import ru.astondevs.mycare.model.enums.ClientStatus;
import ru.astondevs.mycare.model.enums.ClientType;
import ru.astondevs.mycare.model.enums.Gender;

/**
 * Базовый класс для создания DTO всех типов пользователей
 *
 * @author Mikhail Snikhovskii
 */
@Builder
@AllArgsConstructor
@Getter
public class BaseClientDto {
    private final UUID id;
    private final UUID keycloakId;
    private final String email;
    private final String phone;
    private final String snils;
    private final ClientType clientType;
    private final String firstName;
    private final String lastName;
    private final String middleName;
    private final Gender gender;
    private final LocalDate birthDate;
    private final ClientStatus status;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;
    private final List<DocumentResponseDto> documents;
}
