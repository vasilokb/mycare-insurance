package ru.astondevs.mycare.controller.impl;

import static net.logstash.logback.argument.StructuredArguments.keyValue;
import static ru.astondevs.mycare.util.ConstantsUtil.COOKIE_REFRESH_TOKEN;
import static ru.astondevs.mycare.util.ConstantsUtil.EMAIL;
import static ru.astondevs.mycare.util.ConstantsUtil.HTTP_SERVLET_RESPONSE;
import static ru.astondevs.mycare.util.ConstantsUtil.TIMEZONE;
import static ru.astondevs.mycare.util.ConstantsUtil.USER_ID;
import static ru.astondevs.mycare.util.ConstantsUtil.TIMEZONE_IS_NULL;
import static ru.astondevs.mycare.util.CookieUtil.clearRefreshTokenCookie;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotAuthorizedException;
import java.util.Objects;
import java.util.TimeZone;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.controller.SecurityController;
import ru.astondevs.mycare.dto.auth.request.AuthorizePhoneRequestDto;
import ru.astondevs.mycare.dto.auth.request.AuthorizeRequestDto;
import ru.astondevs.mycare.dto.auth.request.RegisterCompanyUserRequestDto;
import ru.astondevs.mycare.dto.auth.request.RegisterEmployeeRequestDto;
import ru.astondevs.mycare.dto.auth.request.RegisterIndividualUserRequestDto;
import ru.astondevs.mycare.dto.auth.response.AuthorizeResponseDto;
import ru.astondevs.mycare.dto.auth.response.MessageUserResponseDto;
import ru.astondevs.mycare.dto.security.request.ChangePasswordRequestDto;
import ru.astondevs.mycare.dto.security.response.ChangePasswordResponseDto;
import ru.astondevs.mycare.dto.security.response.RefreshTokenResponseDto;
import ru.astondevs.mycare.exception.RefreshTokenExpiredException;
import ru.astondevs.mycare.exception.UnauthorizedException;
import ru.astondevs.mycare.service.SecurityService;
import ru.astondevs.mycare.util.CookieUtil;

@Slf4j
@RestController
@RequiredArgsConstructor
public class SecurityControllerImpl implements SecurityController {

    private final SecurityService securityService;

    @Value("${security.cookie.secure}")
    private boolean secureCookie;

    @Override
    public MessageUserResponseDto registerIndividualUser(
        RegisterIndividualUserRequestDto requestDto) {
        log.info("Запрос на регистрацию пользователя",
            keyValue(EMAIL, requestDto.getEmail()));

        return securityService.registerIndividualUser(requestDto);
    }

    @Override
    public MessageUserResponseDto registerCompanyUser(RegisterCompanyUserRequestDto requestDto) {
        log.info("Запрос на регистрацию юр. лица",
            keyValue(EMAIL, requestDto.getEmail()));

        return securityService.registerCompanyUser(requestDto);
    }

    @Override
    public MessageUserResponseDto registerEmployee(RegisterEmployeeRequestDto requestDto) {
        log.info("Запрос на регистрацию сотрудника",
            keyValue(EMAIL, requestDto.email()));

        return securityService.registerEmployeeUser(requestDto);

    }

    @Override
    public AuthorizeResponseDto authorize(AuthorizeRequestDto requestDto,
        Integer timeZone, HttpServletResponse response) {

        if (Objects.isNull(timeZone)) {
            timeZone = TimeZone.getDefault().getRawOffset();
            log.info(TIMEZONE_IS_NULL);
        }

        log.info("Запрос на авторизацию пользователя",
            keyValue("authorizeRequestDto", requestDto.toString()),
            keyValue(TIMEZONE, timeZone.toString()),
            keyValue(HTTP_SERVLET_RESPONSE, response.toString()));

        AuthorizeResponseDto responseDto = securityService.authorizeUser(requestDto);
        ResponseCookie cookie = ResponseCookie.from(COOKIE_REFRESH_TOKEN,
                responseDto.getRefreshToken())
            .httpOnly(true)
            .secure(secureCookie)
            .path("/")
            .maxAge(responseDto.getTokenLifetime() - timeZone)
            .sameSite("None")
            .build();

        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());

        return responseDto;
    }

    @Override
    public AuthorizeResponseDto authorizeByPhone(AuthorizePhoneRequestDto requestDto,
        Integer timeZone, HttpServletResponse response) {

        if (Objects.isNull(timeZone)) {
            timeZone = TimeZone.getDefault().getRawOffset();
            log.info(TIMEZONE_IS_NULL);
        }

        log.info("Запрос на авторизацию пользователя по телефону",
            keyValue("authorizePhoneRequestDto", requestDto.toString()),
            keyValue(TIMEZONE, timeZone.toString()),
            keyValue(HTTP_SERVLET_RESPONSE, response.toString()));

        AuthorizeResponseDto responseDto = securityService.authorizeUserByPhone(requestDto);

        ResponseCookie cookie = ResponseCookie.from(COOKIE_REFRESH_TOKEN,
                responseDto.getRefreshToken())
            .httpOnly(true)
            .secure(secureCookie)
            .path("/")
            .maxAge(responseDto.getTokenLifetime() - timeZone)
            .sameSite("None")
            .build();
        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());

        return responseDto;
    }

    @Override
    public AuthorizeResponseDto authorizeGoogle(String code) {
        log.info("Запрос на авторизацию c помощью Google",
            keyValue("code", code));

        return securityService.tokenExchange(code);
    }

    @Override
    public MessageUserResponseDto restorePassword(String email) {
        log.info("Запрос на восстановление пароля",
            keyValue(EMAIL, email));

        return securityService.restorePassword(email);
    }

    @Override
    public ChangePasswordResponseDto changePassword(ChangePasswordRequestDto requestDto) {
        log.info("Запрос на смену пароля",
            keyValue(USER_ID, requestDto.userId()));

        return securityService.changePassword(requestDto);
    }

    @Override
    public void blockUserByEmail(String email) {
        log.info("Запрос на блокировку пользователя по адресу эл.почты",
            keyValue(EMAIL, email));

        securityService.blockUserByEmail(email);
    }

    @Override
    public RefreshTokenResponseDto refreshToken(String refreshToken, Integer timeZone,
        HttpServletResponse response) {

        if (Objects.isNull(timeZone)) {
            timeZone = TimeZone.getDefault().getRawOffset();
            log.info(TIMEZONE_IS_NULL);
        }

        log.info("Запрос на обновление accessToken с помощью refreshToken",
            keyValue(COOKIE_REFRESH_TOKEN, refreshToken),
            keyValue(TIMEZONE, timeZone.toString()),
            keyValue(HTTP_SERVLET_RESPONSE, response.toString()));

        if (refreshToken == null || refreshToken.isBlank()) {
            clearRefreshTokenCookie(response, secureCookie);
            throw new RefreshTokenExpiredException("Отсутствует refresh токен");
        }

        try {
            RefreshTokenResponseDto responseDto = securityService.refreshToken(refreshToken);

            ResponseCookie cookie = ResponseCookie.from("refreshToken",
                    responseDto.getRefreshToken())
                .httpOnly(true)
                .secure(secureCookie)
                .path("/")
                .maxAge(responseDto.getExpiresIn() - timeZone)
                .sameSite("None")
                .build();

            response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());

            responseDto.setRefreshToken(null);
            return responseDto;

        } catch (NotAuthorizedException e) {
            clearRefreshTokenCookie(response, secureCookie);
            throw new UnauthorizedException("Refresh токен истёк или сессия недействительна");
        } catch (BadRequestException e) {
            clearRefreshTokenCookie(response, secureCookie);
            throw new UnauthorizedException("Некорректный refresh токен");
        } catch (Exception e) {
            clearRefreshTokenCookie(response, secureCookie);
            throw new UnauthorizedException("Ошибка при обновлении токена");
        }
    }

    @Override
    public void logout(String refreshToken, HttpServletResponse response) {

        log.info("Запрос на выход из личного кабинета",
            keyValue(COOKIE_REFRESH_TOKEN, refreshToken),
            keyValue(HTTP_SERVLET_RESPONSE, response.toString()));

        if (refreshToken != null && !refreshToken.isBlank()) {
            try {
                securityService.logout(refreshToken);
            } catch (Exception e) {
                log.warn("Refresh token invalid or already expired: {}", e.getMessage());
            }
        }
        CookieUtil.clearRefreshTokenCookie(response, secureCookie);
    }
}
