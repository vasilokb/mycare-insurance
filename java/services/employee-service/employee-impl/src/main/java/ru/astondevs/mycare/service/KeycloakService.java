package ru.astondevs.mycare.service;

import java.util.UUID;
import org.keycloak.representations.AccessTokenResponse;
import org.keycloak.representations.idm.UserRepresentation;
import ru.astondevs.mycare.dto.auth.request.Submit2faRequestDto;
import ru.astondevs.mycare.dto.auth.request.Verify2faRequestDto;
import ru.astondevs.mycare.dto.auth.response.AuthorizeResponseDto;
import ru.astondevs.mycare.dto.auth.response.EmployeeInfoResponseDto;
import ru.astondevs.mycare.dto.auth.response.QrResponseDto;
import ru.astondevs.mycare.dto.auth.response.Submit2faResponseDto;
import ru.astondevs.mycare.dto.auth.response.Verify2faResponseDto;
import ru.astondevs.mycare.dto.security.response.ChangePasswordResponseDto;
import ru.astondevs.mycare.dto.security.response.RefreshTokenResponseDto;
import ru.astondevs.mycare.exception.general.EmployeeNotFoundException;

public interface KeycloakService {

    /**
     * Метод создания пользователя в keycloak
     *
     * @param user Данные пользователя в обертке Keycloak
     * @return ID пользователя из Keycloak
     */
    UUID createKeycloakUser(UserRepresentation user, UUID employee);

    /**
     * Метод добавления роли в токен в keycloak
     *
     * @param roleName Id пользователя в обертке Keycloak
     */
    void assignRoleToUser(String keycloakUserId, String roleName);

    /**
     * Метод для авторизации
     *
     * @param password Пароль
     * @param user     Данные пользователя
     * @return Данные об авторизированном пользователе
     */
    AuthorizeResponseDto authorize(String password,
        UserRepresentation user);

    /**
     * Метод обмена токена Google на JWT токен из Keycloak
     *
     * @param code код Google
     * @return Данные о токене из Keycloak
     */
    AccessTokenResponse exchangeToken(String code);

    /**
     * Метод поиска пользователя в Keycloak по логину
     *
     * @param username логин пользователя
     * @return Данные пользователя в обертке keycloak
     */
    UserRepresentation findUserByUsername(String username);

    /**
     * Метод поиска пользователя в Keycloak по ID из KeycloakId
     *
     * @param keycloakId id пользователя
     * @return Данные пользователя в обертке keycloak
     */
    UserRepresentation findUserById(String keycloakId);

    /**
     * Получает данные пользователя по токену
     *
     * @param accessToken JWT токен
     * @return Данные пользователя
     */
    EmployeeInfoResponseDto findUserInfoByToken(String accessToken);

    /**
     * Метод верификации пользователя. Отправляет письмо с подтверждением почты.
     *
     * @param id ID пользователя Keycloak
     */
    void verifyEmail(String id);

    /**
     * Метод отправки письма восстановления на почту.
     *
     * @param email Email пользователя для восстановления
     * @return Id пользователя в БД
     */
    UUID sendRestorePassword(String email);

    /**
     * Метод определение наличия пользователя по логину
     *
     * @param username Логин пользователя
     * @return True если пользователь есть, иначе False
     */
    boolean isUserExists(String username);

    /**
     * Метод удаления пользователя из Keycloak по Id
     *
     * @param keycloakId Id пользователя Keycloak
     */
    void deleteKeycloakUser(String keycloakId);

    /**
     * Метод, который проверяет авторизацию пользователя для смены пароля
     *
     * @return True если пользователь авторизован, иначе False
     */
    boolean verifyPassword(String username, String password);

    /**
     * Метод смены пароля пользователя.
     *
     * @param oldPassword пользователя для смены
     * @return newPassword
     */
    ChangePasswordResponseDto changeUserPassword(String oldPassword, String newPassword,
        UserRepresentation user);

    /**
     * Метод блокировки пользователя в Keycloak
     *
     * @param user Данные пользователя
     */
    void blockKeycloakUser(UserRepresentation user);

    /**
     * Метод обновления токена пользователя.
     *
     * @param refreshToken пользователя
     * @return newRefreshToken
     */
    RefreshTokenResponseDto refreshToken(String refreshToken);


    /**
     * Метод завершения сеанса работы пользователя.
     *
     * @param refreshToken пользователя
     */
    void logout(String refreshToken);

    /**
     * Обновляет профиль пользователя в Keycloak.
     *
     * @param updatedUser объект {@link UserRepresentation} с ID пользователя и полями для
     *                    обновления. Поля firstName, lastName, email и attributes будут обновлены,
     *                    если заданы.
     * @throws IllegalArgumentException  если updatedUser равен null или его ID пустой
     * @throws EmployeeNotFoundException если пользователь с указанным ID не найден
     */
    void updateKeycloakUser(UserRepresentation updatedUser);

    /**
     * Метод для проверки подключения 2fa у пользователя.
     *
     * @param keycloakUserId пользователя
     * @return true, false
     */
    boolean is2FaEnable(String keycloakUserId);

    /**
     * Метод для получения qr кода для подключения 2fa у пользователя.
     *
     * @param keycloakUserId пользователя
     * @param accessToken    JWT токен
     * @return объект {@link QrResponseDto} с qr кодом, закодированным секретным кодом, JWT токеном
     * и id пользователя в кейклоке
     */
    QrResponseDto getQrRequest(String keycloakUserId, String accessToken);

    /**
     * Метод для подтверждения 2fa у пользователя.
     *
     * @param submit2faRequestDto содержит данные для подтверждения активации 2fa пользователя
     * @param authHeader          JWT токен
     * @return объект {@link Submit2faResponseDto} с флагом указывающим, что 2fa активна
     */
    Submit2faResponseDto submit2fa(Submit2faRequestDto submit2faRequestDto, String authHeader);

    /**
     * Метод для получения токенов по otp коду из google authenticator.
     *
     * @param verify2faRequestDto содержит otp код из google authenticator
     * @param email               email пользователя
     * @param password            пароль пользователя
     * @return объект {@link Verify2faResponseDto} содержит access, refresh токены и время жизни
     */
    Verify2faResponseDto verify2fa(Verify2faRequestDto verify2faRequestDto, String email,
        String password);
}
