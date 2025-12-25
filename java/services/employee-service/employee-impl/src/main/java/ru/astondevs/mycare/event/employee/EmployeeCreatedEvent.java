package ru.astondevs.mycare.event.employee;


import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;
import lombok.Builder;
import lombok.extern.jackson.Jacksonized;
import ru.astondevs.mycare.event.DomainEvent;
import ru.astondevs.mycare.model.enums.Component;
import ru.astondevs.mycare.model.enums.EmployeeRole;
import ru.astondevs.mycare.model.enums.Gender;
import ru.astondevs.mycare.model.enums.OperatingMode;
import ru.astondevs.mycare.model.enums.Status;

/**
 * DTO-контракт для события создания нового сотрудника
 * <p>
 * Фиксирует факт регистрации нового сотрудника. Реализует общий контракт доменного события
 * {@link DomainEvent}.
 *
 * @param eventId       Уникальный ID события.
 * @param employeeId    Уникальный ID сотрудника.
 * @param employeeRole  Роль сотрудника.
 * @param managerId     Уникальный ID менеджера сотрудника.
 * @param email         Электронная почта сотрудника.
 * @param workEmail     Рабочая электронная почта сотрудника.
 * @param firstName     Имя сотрудника.
 * @param lastName      Фамилия сотрудника.
 * @param middleName    Отчество сотрудника.
 * @param gender        Пол сотрудника.
 * @param birthDate     День рождения сотрудника.
 * @param component     Структура в которой работает сотрудник.
 * @param position      Должность сотрудника.
 * @param departmentId  Уникальный ID отдела сотрудника.
 * @param status        Рабочий статус сотрудника.
 * @param operatingMode Режим работы сотрудника.
 * @param occurredOn    Временная метка создания (из createdAt).
 * @author Ivan Sakharov
 * @since 11/29/2025
 */
@Builder
@Jacksonized
public record EmployeeCreatedEvent(
    UUID eventId,
    UUID employeeId,
    EmployeeRole employeeRole,
    UUID managerId,
    String email,
    String workEmail,
    String firstName,
    String lastName,
    String middleName,
    Gender gender,
    LocalDate birthDate,
    UUID keycloakId,
    Component component,
    String position,
    UUID departmentId,
    Status status,
    OperatingMode operatingMode,
    Instant occurredOn
) implements DomainEvent {

}
