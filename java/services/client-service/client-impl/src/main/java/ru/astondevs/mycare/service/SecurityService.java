package ru.astondevs.mycare.service;

import ru.astondevs.mycare.dto.auth.request.AuthorizePhoneRequestDto;
import ru.astondevs.mycare.dto.auth.request.AuthorizeRequestDto;
import ru.astondevs.mycare.dto.auth.request.RegisterClientRequestDto;
import ru.astondevs.mycare.dto.auth.response.AuthorizeResponseDto;
import ru.astondevs.mycare.dto.auth.response.MessageClientResponseDto;
import ru.astondevs.mycare.dto.security.request.ChangePasswordRequestDto;
import ru.astondevs.mycare.dto.security.response.ChangePasswordResponseDto;
import ru.astondevs.mycare.dto.security.response.RefreshTokenResponseDto;

public interface SecurityService {
	
	/**
	 * Метод регистрации физ. лица
	 *
	 * @param requestDto Регистрационные данные физ. лица
	 * @return Сообщение об успешной регистрации
	 */
	MessageClientResponseDto registerIndividualUser(RegisterClientRequestDto requestDto);
	
	/**
	 * Метод авторизации пользователя по почте
	 *
	 * @param requestDto Авторизационные данные
	 * @return Данные пользователя с JWT токеном
	 */
	AuthorizeResponseDto authorizeUser(AuthorizeRequestDto requestDto);
	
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
	MessageClientResponseDto restorePassword(String email);
	
	
	/**
	 * Метод авторизации пользователя по телефону
	 *
	 * @param requestDto Авторизационные данные
	 * @return Данные пользователя с JWT токеном
	 */
	AuthorizeResponseDto authorizeUserByPhone(AuthorizePhoneRequestDto requestDto);
	
	/**
	 * Метод блокировки пользователя по почте
	 *
	 * @param email почта (логин) пользователя
	 */
	void blockUserByEmail(String email);
	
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
