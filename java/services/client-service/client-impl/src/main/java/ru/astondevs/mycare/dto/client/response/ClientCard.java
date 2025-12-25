package ru.astondevs.mycare.dto.client.response;

import java.time.LocalDateTime;
import lombok.Builder;
import ru.astondevs.mycare.model.enums.ClientStatus;

/**
 * DTO для пользователя типа "физическое лицо"
 *
 * @author Aleksandr Zuev
 */
@Builder
public record ClientCard(
    LocalDateTime createdAt,
    String clientName,
    String phone,
    ClientStatus status
) {

}
