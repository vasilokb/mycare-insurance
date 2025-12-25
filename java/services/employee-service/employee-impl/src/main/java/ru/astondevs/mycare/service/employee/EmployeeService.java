package ru.astondevs.mycare.service.employee;

import ru.astondevs.mycare.dto.address.request.UpdateAddressesForEmployeeRequestDto;
import ru.astondevs.mycare.dto.address.response.UpdateAddressesForEmployeeResponseDto;
import ru.astondevs.mycare.dto.auth.request.RegisterEmployeeRequestDto;
import ru.astondevs.mycare.dto.auth.response.EmployeeInfoResponseDto;
import ru.astondevs.mycare.dto.employee.request.update.EmployeeProfileFullUpdateRequestDto;
import ru.astondevs.mycare.dto.employee.response.*;
import ru.astondevs.mycare.dto.passport.request.PassportRequestDto;
import ru.astondevs.mycare.dto.passport.request.PassportUpdateRequestDto;
import ru.astondevs.mycare.dto.passport.response.PassportResponseDto;
import ru.astondevs.mycare.model.entity.Employee;

import java.util.List;
import java.util.UUID;

/**
 * Сервис для работы с базовой сущностью {@linkplain Employee}
 * <p>
 * Позволяет создавать, обновлять, удалять сотрудников, а также управлять их паспортными данными и
 * адресами.
 *
 * @author Pavel Bakanov
 */
public interface EmployeeService {

    /**
     * Получает данные сотрудника по его идентификатору Keycloak.
     *
     * @param keycloakId идентификатор сотрудника в Keycloak
     * @return данные сотрудника
     */
    EmployeeDto getIdByKeycloakId(UUID keycloakId);

    /**
     * Метод для получения списка всех сотрудников, зарегистрированных в системе.
     *
     * @return список сотрудников
     */
    List<BaseEmployeeDto> getAllEmployees();

    /**
     * Метод для получения сотрудника по его Id.
     *
     * @param id идентификатор сотрудника
     * @return данные сотрудника
     */
    BaseEmployeeDto getById(UUID id);

    /**
     * Метод для получения сотрудника по номеру телефона.
     *
     * @param phoneNumber номер телефона сотрудника
     * @return найденный сотрудник
     */
    BaseEmployeeDto getByPhone(String phoneNumber);

    /**
     * Метод создания сотрудника в базе данных.
     *
     * @param requestDto регистрационные данные сотрудника
     * @return идентификатор созданного сотрудника
     */
    Employee createEmployee(RegisterEmployeeRequestDto requestDto);

    /**
     * Метод для создания сотрудника в базе данных, если такого сотрудника еще нет.
     *
     * @param employeeInfoResponseDto данные сотрудника
     * @return идентификатор или объект найденного/созданного сотрудника
     */
    BaseEmployeeDto createEmployeeIfNotExists(EmployeeInfoResponseDto employeeInfoResponseDto);

    /**
     * Метод для проверки наличия сотрудника с указанным телефоном.
     *
     * @param phoneNumber номер телефона сотрудника
     * @return true, если сотрудник существует, иначе false
     */
    boolean isEmployeeWithPhoneExists(String phoneNumber);

    /**
     * Метод для проверки наличия сотрудника с указанной почтой.
     *
     * @param email почта сотрудника
     * @return true, если сотрудник существует, иначе false
     */
    boolean isEmployeeExistsByEmail(String email);

    /**
     * Получает сотрудника по идентификатору Keycloak.
     *
     * @param keycloakId идентификатор Keycloak
     * @return данные сотрудника
     */
    BaseEmployeeDto getByKeycloakId(UUID keycloakId);

    /**
     * Метод удаления сотрудника по его идентификатору.
     *
     * @param id идентификатор сотрудника
     */
    void deleteEmployee(UUID id);

    /**
     * Добавляет паспорт сотруднику.
     *
     * @param employeeId идентификатор сотрудника
     * @param request    данные паспорта
     * @return объект паспорта после добавления
     */
    PassportResponseDto addPassportToEmployee(UUID employeeId, PassportRequestDto request);

    /**
     * Добавляет адрес сотруднику.
     *
     * @param employeeId идентификатор сотрудника
     * @param request    данные адреса
     * @return объект с информацией об обновленных адресах
     */
    UpdateAddressesForEmployeeResponseDto addAddressToEmployee(UUID employeeId,
        UpdateAddressesForEmployeeRequestDto request);

    /**
     * Обновляет паспорт сотрудника на основе переданных данных.
     *
     * @param requestDto объект, содержащий данные для обновления паспорта и идентификатор
     *                   сотрудника
     * @return обновленный объект паспорта
     */
    PassportResponseDto updateEmployeesPassport(PassportUpdateRequestDto requestDto);

    /**
     * Возвращает краткую информацию о текущем сотруднике.
     * <p>
     * Включает имя, фамилию, должность и статус.
     *
     * @return объект с личными данными сотрудника
     */
    PersonalInformationBlockDto getAllPersonalInformation();

    /**
     * Получение данных профиля сотрудника
     *
     * @return данные профиля сотрудника
     */
    EmployeeProfileDto getEmployeeProfile();

    /**
     * Обновление данных профиля сотрудника
     *
     * @param request Дто с профилем сотрудника для обновления
     * @return данные профиля сотрудника
     */
    EmployeeProfileFullResponseDto updateEmployeeProfile(EmployeeProfileFullUpdateRequestDto request);

    /**
     * Получение краткой информации о сотруднике
     *
     * @return краткая информация о сотруднике
     */
    EmployeeBriefInfoDto getEmployeeBriefInfo();
}

