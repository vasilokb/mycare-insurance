package ru.astondevs.mycare.service;

import java.util.UUID;
import org.keycloak.representations.AccessTokenResponse;
import org.keycloak.representations.idm.UserRepresentation;
import ru.astondevs.mycare.dto.auth.response.AuthorizeResponseDto;
import ru.astondevs.mycare.dto.auth.response.ClientInfoResponseDto;
import ru.astondevs.mycare.dto.security.response.ChangePasswordResponseDto;
import ru.astondevs.mycare.dto.security.response.RefreshTokenResponseDto;

public interface KeycloakService {

    /**
     * Метод создания пользователя в keycloak
     *
     * @param user     Данные пользователя в обертке Keycloak
     * @param clientId UUID клинета, требуемый для записи в Keycloak
     * @return ID пользователя из Keycloak
     */
    UUID createKeycloakUser(UserRepresentation user, UUID clientId);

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
    ClientInfoResponseDto findUserInfoByToken(String accessToken);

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
     * Метод добавления роли в токен в keycloak
     *
     * @param roleName Id пользователя в обертке Keycloak
     */
    void assignRoleToUser(String keycloakUserId, String roleName);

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
     * Метод который проверяет авторизацию пользователя для смены пароля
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
    public RefreshTokenResponseDto refreshToken(String refreshToken);


    /**
     * Метод завершения сеанса работы пользователя.
     *
     * @param refreshToken пользователя
     */
    public void logout(String refreshToken);

}
