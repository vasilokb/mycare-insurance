package ru.astondevs.mycare.event.client;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;
import ru.astondevs.mycare.model.enums.ClientStatus;
import ru.astondevs.mycare.model.enums.ClientType;
import ru.astondevs.mycare.model.enums.Gender;

/**
 * DTO-контракт для события создания клиента.
 * <p>
 * Фиксирует факт создания записи о новом клиенте. Содержит основные данные, необходимые для
 * использования в данном микросервисе, включая валидацию полей. Реализует интерфейс
 * {@link BaseClientEvent} и игнорирует неизвестные поля при десериализации JSON.
 * </p>
 *
 * @author Aleksandr Zuev
 * @since 1.0.0
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record ClientCreateEvent(

    @NotNull(message = "Event ID cannot be null")
    UUID eventId,

    @NotNull(message = "Client ID cannot be null")
    UUID clientId,

    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Email should be valid")
    String email,

    @NotBlank(message = "Phone cannot be blank")
    @Pattern(
        regexp = "^\\+?[1-9]\\d{1,14}$",
        message = "Phone should follow format (e.g., +79991234567)"
    )
    String phone,

    @NotNull(message = "Client type cannot be null")
    ClientType clientType,

    @NotBlank(message = "First name cannot be blank")
    String firstName,

    @NotBlank(message = "Last name cannot be blank")
    String lastName,

    String middleName,

    @NotNull(message = "Gender cannot be null")
    Gender gender,

    @NotNull(message = "Birth date cannot be null")
    LocalDate birthDate,

    @NotNull(message = "Created at cannot be null")
    Instant createdAt,

    @NotNull(message = "Updated at cannot be null")
    Instant updatedAt,

    @NotNull(message = "Status cannot be null")
    ClientStatus status

) implements BaseClientEvent {

    /**
     * Возвращает тип события. Для данного события всегда возвращает "ClientCreateEvent".
     *
     * @return строковое представление типа события.
     */
    @Override
    public String eventType() {
        return "ClientCreateEvent";
    }
}
