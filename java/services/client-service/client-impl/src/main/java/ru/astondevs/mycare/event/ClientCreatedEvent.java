package ru.astondevs.mycare.event;

import lombok.Builder;
import lombok.extern.jackson.Jacksonized;
import ru.astondevs.mycare.model.enums.ClientType;
import ru.astondevs.mycare.model.enums.Gender;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Событие о создании нового клиента.
 *
 * @param eventId     идентификатор события
 * @param occurredOn  время возникновения события
 * @param clientId    идентификатор созданного клиента
 * @param keycloakId  идентификатор пользователя в Keycloak
 * @param email       email клиента
 * @param firstName   имя клиента
 * @param lastName    фамилия клиента
 * @param middleName  отчество клиента
 * @param birthDate   дата рождения клиента
 * @param gender      пол клиента
 * @param clientType  тип клиента
 */
@Builder
@Jacksonized
public record ClientCreatedEvent(
        UUID eventId,
        Instant occurredOn,
        UUID clientId,
        UUID keycloakId,
        String email,
        String firstName,
        String lastName,
        String middleName,
        LocalDate birthDate,
        Gender gender,
        ClientType clientType
) implements DomainEvent {
}
