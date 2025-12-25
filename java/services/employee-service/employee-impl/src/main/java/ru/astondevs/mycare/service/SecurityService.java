package ru.astondevs.mycare.service;

import io.vavr.control.Either;
import ru.astondevs.mycare.dto.auth.request.AuthorizePhoneRequestDto;
import ru.astondevs.mycare.dto.auth.request.AuthorizeRequestDto;
import ru.astondevs.mycare.dto.auth.request.RegisterEmployeeRequestDto;
import ru.astondevs.mycare.dto.auth.request.Submit2faRequestDto;
import ru.astondevs.mycare.dto.auth.request.Verify2faRequestDto;
import ru.astondevs.mycare.dto.auth.response.AuthorizeResponseDto;
import ru.astondevs.mycare.dto.auth.response.QrResponseDto;
import ru.astondevs.mycare.dto.auth.response.Submit2faResponseDto;
import ru.astondevs.mycare.dto.auth.response.Verify2faResponseDto;
import ru.astondevs.mycare.dto.employee.response.MessageUserResponseDto;
import ru.astondevs.mycare.dto.security.request.ChangePasswordRequestDto;
import ru.astondevs.mycare.dto.security.response.ChangePasswordResponseDto;
import ru.astondevs.mycare.dto.security.response.RefreshTokenResponseDto;

public interface SecurityService {

    /**
     * Метод регистрации пользователя по почте
     *
     * @param requestDto регистрационные данные
     * @return Данные пользователя с keycloakId
     */
    MessageUserResponseDto registerEmployeeUser(RegisterEmployeeRequestDto requestDto);


    /**
     * Метод авторизации пользователя по почте
     *
     * @param requestDto Авторизационные данные
     * @return Данные пользователя с JWT токеном
     */
    AuthorizeResponseDto authorizeUser(AuthorizeRequestDto requestDto);

    /**
     * Метод авторизации пользователя с проверкой 2fa
     *
     * @param requestDto Авторизационные данные
     * @return JWT токен для следующего этапа, если 2fa неактивна или флаг, указывающий, что 2fa активна
     */
    Either<Submit2faResponseDto, QrResponseDto> authorizeUserGoogle(AuthorizeRequestDto requestDto);

    /**
     * Метод для активации двухфакторной аутентификации
     *
     * @param submit2faRequestDto Данные для активации двухфакторной аутентификации
     * @param authHeader содержит accessToken
     * @return Ссылка для следующего этапа
     */
    Submit2faResponseDto submit2fa(Submit2faRequestDto submit2faRequestDto, String authHeader);

    /**
     * Метод для получения токенов по коду из приложения
     *
     * @param verify2faRequestDto Данные для получения токенов
     * @return JWT токены
     */
    Verify2faResponseDto verify2fa(Verify2faRequestDto verify2faRequestDto);

    /**
     * Метод обмена токена Google на JWT токен
     *
     * @param code Google код
     * @return Данные пользователя с JWT токеном
     */
    AuthorizeResponseDto tokenExchange(String code);

    /**
     * Смена пароля пользователя
     *
     * @param requestDto старый пароль
     * @return newPassword новый пароль аккаунта
     */
    ChangePasswordResponseDto changePassword(ChangePasswordRequestDto requestDto);

    /**
     * Метод для отправки ссылки на восстановления пароля
     *
     * @param email Email аккаунта для восстановления
     * @return Сообщение об успешной отправке ссылки
     */
    MessageUserResponseDto restorePassword(String email);


    /**
     * Метод авторизации пользователя по телефону
     *
     * @param requestDto Авторизационные данные
     * @return Данные пользователя с JWT токеном
     */
    AuthorizeResponseDto authorizeUserByPhone(AuthorizePhoneRequestDto requestDto);

    /**
     * Метод обновления токена пользователя
     *
     * @param refreshToken Refresh токен пользователя
     */
    RefreshTokenResponseDto refreshToken(String refreshToken);

    /**
     * Метод завершения сеанса работы пользователя
     *
     * @param refreshToken Refresh токен пользователя
     */
    void logout(String refreshToken);
}
