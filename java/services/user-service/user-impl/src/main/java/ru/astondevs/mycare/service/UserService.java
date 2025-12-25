package ru.astondevs.mycare.service;

import java.util.List;
import java.util.UUID;
import ru.astondevs.mycare.dto.BlockContext;
import ru.astondevs.mycare.dto.address.request.UpdateAddressesForIndividualRequestDto;
import ru.astondevs.mycare.dto.address.request.UpdatePostAddressForIndividualRequestDto;
import ru.astondevs.mycare.dto.address.request.UpdateRegistrationAddressForIndividualRequestDto;
import ru.astondevs.mycare.dto.address.response.UpdateAddressesForIndividualResponseDto;
import ru.astondevs.mycare.dto.address.response.UpdatePostAddressForIndividualResponseDto;
import ru.astondevs.mycare.dto.address.response.UpdateRegistrationAddressForIndividualResponseDto;
import ru.astondevs.mycare.dto.auth.request.RegisterCompanyUserRequestDto;
import ru.astondevs.mycare.dto.auth.request.RegisterEmployeeRequestDto;
import ru.astondevs.mycare.dto.auth.request.RegisterIndividualUserRequestDto;
import ru.astondevs.mycare.dto.auth.response.UserInfoResponseDto;
import ru.astondevs.mycare.dto.passport.request.PassportRequestDto;
import ru.astondevs.mycare.dto.passport.request.PassportUpdateRequestDto;
import ru.astondevs.mycare.dto.passport.response.PassportResponseDto;
import ru.astondevs.mycare.dto.user.request.ChangeProfileRequestDto;
import ru.astondevs.mycare.dto.user.response.BaseUserDto;
import ru.astondevs.mycare.model.entity.User;
import ru.astondevs.mycare.model.enums.BlockStatus;
import ru.astondevs.mycare.model.enums.BlockingPeriod;
import ru.astondevs.mycare.starterexceptionhandler.exception.ApplicationException;
import ru.astondevs.mycare.service.blockStrategy.BlockStrategyFactory;

/**
 * Сервис для работы с базовой сущностью {@linkplain User}
 *
 * @author Mikhail Snikhovskii
 */
public interface UserService {

    /**
     * Метод для получения списка всех пользователей, зарегистрированных в системе
     *
     * @return список пользователей
     */
    List<BaseUserDto> getAllUsers();

    /**
     * Метод для получения пользователя по Id, зарегистрированных в системе
     *
     * @return Данные пользователя
     */
    BaseUserDto getById(UUID id);

    /**
     * Метод для получения пользователя по телефону
     *
     * @return Найденный пользователь
     */
    BaseUserDto getByPhone(String phone);

    /**
     * Метод создания физ.лица в базе данных
     *
     * @param requestDto Регистрационные данные физ.лица
     * @param keycloakId Id из Keycloak для связи
     * @return Id созданного пользователя
     */
    UUID createIndividualUser(RegisterIndividualUserRequestDto requestDto, UUID keycloakId);

    /**
     * Метод создания юр.лица в базе данных
     *
     * @param requestDto Регистрационные данные юр.лица
     * @param keycloakId Id из Keycloak для связи
     * @return Id созданного пользователя
     */
    UUID createCompanyUser(RegisterCompanyUserRequestDto requestDto, UUID keycloakId);

    /**
     * Метод создания сотрудника в базе данных
     *
     * @param requestDto Регистрационные данные сотрудника
     * @param keycloakId Id из Keycloak для связи
     * @return Id созданного сотрудника
     */
    UUID createEmployeeUser(RegisterEmployeeRequestDto requestDto, UUID keycloakId);

    /**
     * Метод для создания пользователя в Базе данных, если такого пользователя еще нет
     *
     * @return Id созданного или найденного в базе данных пользователя
     */
    BaseUserDto createUserIfNotExists(UserInfoResponseDto userInfoResponseDto);

    /**
     * Метод для определения наличия пользователя по телефону
     *
     * @return True, если пользователь есть, иначе False
     */
    boolean isUserWithPhoneExists(String phone);

    BaseUserDto getByKeycloakId(String id);

    /**
     * Метод для установления времени блокировки пользователя
     */
    void blockUser(String id, boolean sendMessage);

    /**
     * Метод удаления пользователя по его id
     */
    void deleteUser(UUID id);

    /**
     * Обновляет паспорт пользователя на основе переданных данных.
     *
     * @param requestDto объект, содержащий данные для обновления паспорта и идентификатор
     *                   пользователя
     * @return обновленный объект паспорта
     * @throws ApplicationException если пользователь с указанным идентификатором не найден
     */
    PassportResponseDto updateIndividualsPassport(PassportUpdateRequestDto requestDto);

    BaseUserDto updateUserProfile(UUID userId, ChangeProfileRequestDto request);

    PassportResponseDto addPassportToUser(UUID userId, PassportRequestDto request);

    UpdateAddressesForIndividualResponseDto addAddressToIndividual(UUID userId,
        UpdateAddressesForIndividualRequestDto request);

    UpdateRegistrationAddressForIndividualResponseDto updateRegistrationAddressForIndividual(
        UUID userId,
        UUID addressId, UpdateRegistrationAddressForIndividualRequestDto request);

    UpdatePostAddressForIndividualResponseDto updatePostAddressForIndividual(UUID userId,
        UUID addressId, UpdatePostAddressForIndividualRequestDto request);

    /**
     * Обрабатывает изменение статуса блокировки пользователя по его идентификатору.
     * <p>
     * Создаёт {@link BlockContext}, содержащий информацию о пользователе, периоде блокировки и
     * статусе, и делегирует выполнение соответствующей стратегии через
     * {@link BlockStrategyFactory}.
     * </p>
     *
     * <p><b>Поддерживаемые статусы:</b></p>
     * <ul>
     *   <li>{@code BLOCK} — установка блокировки</li>
     *   <li>{@code UNBLOCK} — ручная разблокировка</li>
     *   <li>{@code AUTO_UNBLOCK} — автоматическая разблокировка по истечению срока</li>
     *
     * @param id     идентификатор пользователя
     * @param status новый статус блокировки
     * @param period период блокировки (может быть {@code null} для UNBLOCK)
     * @param user   сущность пользователя, над которой выполняется операция
     */

    void handleBlockStatusChangeByUserId(UUID id, BlockStatus status, BlockingPeriod period,
        User user);
}
