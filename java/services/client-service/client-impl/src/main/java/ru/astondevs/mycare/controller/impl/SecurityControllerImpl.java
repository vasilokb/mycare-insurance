package ru.astondevs.mycare.controller.impl;

import static net.logstash.logback.argument.StructuredArguments.keyValue;
import static ru.astondevs.mycare.util.ConstantsUtil.REFRESH;
import static ru.astondevs.mycare.util.CookieUtil.clearRefreshTokenCookie;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotAuthorizedException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.controller.contract.SecurityController;
import ru.astondevs.mycare.dto.auth.request.AuthorizePhoneRequestDto;
import ru.astondevs.mycare.dto.auth.request.AuthorizeRequestDto;
import ru.astondevs.mycare.dto.auth.request.RegisterClientRequestDto;
import ru.astondevs.mycare.dto.auth.response.AuthorizeResponseDto;
import ru.astondevs.mycare.dto.auth.response.MessageClientResponseDto;
import ru.astondevs.mycare.dto.security.request.ChangePasswordRequestDto;
import ru.astondevs.mycare.dto.security.response.ChangePasswordResponseDto;
import ru.astondevs.mycare.dto.security.response.RefreshTokenResponseDto;
import ru.astondevs.mycare.exception.ApplicationException;
import ru.astondevs.mycare.exception.auth.ClientAuthorizationException;
import ru.astondevs.mycare.exception.auth.CustomBadRequestException;
import ru.astondevs.mycare.exception.auth.LogoutException;
import ru.astondevs.mycare.service.SecurityService;
import ru.astondevs.mycare.util.CookieUtil;

@Slf4j
@RestController
@RequiredArgsConstructor
@Validated
public class SecurityControllerImpl implements SecurityController {

    private final SecurityService securityService;

    @Value("${security.cookie.secure}")
    private boolean secureCookie;

    @Override
    public MessageClientResponseDto registerIndividualUser(RegisterClientRequestDto requestDto) {
        log.info("Регистрация нового клиента",
                keyValue("email", requestDto.getEmail()));

        return securityService.registerIndividualUser(requestDto);
    }

    @Override
    public AuthorizeResponseDto authorize(AuthorizeRequestDto request,
        HttpServletResponse response) {
        log.info("Авторизация пользователя по логину и паролю",
            keyValue("email", request.email()));

        AuthorizeResponseDto responseDto = securityService.authorizeUser(request);

        ResponseCookie cookie = ResponseCookie.from(REFRESH, responseDto.getRefreshToken())
            .httpOnly(true)
            .secure(secureCookie)
            .path("/")
            .maxAge(responseDto.getTokenLifetime())
            .sameSite("None")
            .build();
        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());

        return responseDto;
    }

    @Override
    public AuthorizeResponseDto authorizeByPhone(AuthorizePhoneRequestDto request,
        HttpServletResponse response) {
        log.info("Авторизация пользователя по телефону",
            keyValue("phone", request.phone()));

        AuthorizeResponseDto responseDto = securityService.authorizeUserByPhone(request);

        ResponseCookie cookie = ResponseCookie.from(REFRESH, responseDto.getRefreshToken())
            .httpOnly(true)
            .secure(secureCookie)
            .path("/")
            .maxAge(responseDto.getTokenLifetime())
            .sameSite("None")
            .build();
        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());

        return responseDto;
    }

    @Override
    public AuthorizeResponseDto authorizeGoogle(String code) {
        log.info("Авторизация пользователя через Google",
            keyValue("code", code));

        return securityService.tokenExchange(code);
    }

    @Override
    public MessageClientResponseDto restorePassword(String email) {
        log.info("Запрос на восстановление пароля",
            keyValue("email", email));

        return securityService.restorePassword(email);
    }

    @Override
    public ChangePasswordResponseDto changePassword(ChangePasswordRequestDto request) {
        log.info("Запрос на смену пароля",
            keyValue("userId", request.userId()));
        return securityService.changePassword(request);
    }

    @Override
    public void blockUserByEmail(String email) {
        log.info("Блокировка пользователя",
            keyValue("email", email));
        securityService.blockUserByEmail(email);
    }

    @Override
    public RefreshTokenResponseDto refreshToken(String refreshToken,
        HttpServletResponse response) {

        log.info("Обновление access-токена",
                keyValue("hasRefreshToken", refreshToken != null && !refreshToken.isBlank()));

        if (refreshToken == null || refreshToken.isBlank()) {
            clearRefreshTokenCookie(response, secureCookie);
            throw new CustomBadRequestException("Отсутствует refresh токен");
        }

        try {
            RefreshTokenResponseDto responseDto = securityService.refreshToken(refreshToken);

            ResponseCookie cookie = ResponseCookie.from(REFRESH, responseDto.getRefreshToken())
                .httpOnly(true)
                .secure(secureCookie)
                .path("/")
                .maxAge(responseDto.getExpiresIn())
                .sameSite("None")
                .build();
            response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());

            responseDto.setRefreshToken(null);

            return responseDto;

        } catch (NotAuthorizedException e) {
            clearRefreshTokenCookie(response, secureCookie);
            throw new ClientAuthorizationException(
                "Refresh токен истёк или сессия недействительна");
        } catch (BadRequestException e) {
            clearRefreshTokenCookie(response, secureCookie);
            throw new CustomBadRequestException("Некорректный refresh токен");
        } catch (Exception e) {
            clearRefreshTokenCookie(response, secureCookie);
            throw new ApplicationException("Ошибка при обновлении токена");
        }
    }

    @Override
    public void logout(String refreshToken, HttpServletResponse response) {

        log.info("Завершение сеанса пользователя",
                keyValue("hasRefreshToken", refreshToken != null && !refreshToken.isBlank()));

        try {
            if (refreshToken != null && !refreshToken.isBlank()) {
                securityService.logout(refreshToken);
                log.info("Пользователь успешно разлогинен");
            }
        } catch (Exception e) {
            throw new LogoutException("Ошибка при выходе из системы");
        } finally {
            CookieUtil.clearRefreshTokenCookie(response, secureCookie);
        }
    }

}
