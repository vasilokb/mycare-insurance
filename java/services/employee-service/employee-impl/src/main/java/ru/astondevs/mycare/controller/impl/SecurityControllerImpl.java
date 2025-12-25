package ru.astondevs.mycare.controller.impl;

import static net.logstash.logback.argument.StructuredArguments.keyValue;
import static ru.astondevs.mycare.util.ConstantsUtil.AUTHORIZE_REQUEST_DTO;
import static ru.astondevs.mycare.util.ConstantsUtil.CHANGE_PASSWORD_REQUEST_DTO;
import static ru.astondevs.mycare.util.ConstantsUtil.REFRESH;
import static ru.astondevs.mycare.util.ConstantsUtil.REFRESH_TOKEN_RESPONSE_DTO;
import static ru.astondevs.mycare.util.CookieUtil.clearRefreshTokenCookie;

import io.vavr.control.Either;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.controller.SecurityController;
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
import ru.astondevs.mycare.exception.security.InvalidRefreshTokenException;
import ru.astondevs.mycare.service.SecurityService;
import ru.astondevs.mycare.util.ConstantsUtil;

@Slf4j
@RestController
@RequiredArgsConstructor
public class SecurityControllerImpl implements SecurityController {

    private final SecurityService securityService;

    @Value("${security.cookie.secure}")
    private boolean secureCookie;

    @Override
    public MessageUserResponseDto registerIndividualUser(RegisterEmployeeRequestDto requestDto) {
        log.info("registerIndividualUser");
        return securityService.registerEmployeeUser(requestDto);
    }

    @Override
    public AuthorizeResponseDto authorize(AuthorizeRequestDto requestDto,
        HttpServletResponse response) {

        log.info("Авторизация пользователя через логин и пароль",
            keyValue(AUTHORIZE_REQUEST_DTO, requestDto.email()));

        AuthorizeResponseDto responseDto = securityService.authorizeUser(requestDto);

        ResponseCookie cookie = ResponseCookie.from(ConstantsUtil.REFRESH_TOKEN,
                responseDto.getRefreshToken())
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
    public AuthorizeResponseDto authorizeByPhone(AuthorizePhoneRequestDto requestDto,
        HttpServletResponse response) {

        log.info("Авторизация пользователя c помощью телефона",
            keyValue(AUTHORIZE_REQUEST_DTO, requestDto.phone()));

        AuthorizeResponseDto responseDto = securityService.authorizeUserByPhone(requestDto);

        ResponseCookie cookie = ResponseCookie.from(ConstantsUtil.REFRESH_TOKEN,
                responseDto.getRefreshToken())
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

        log.info("Авторизация пользователя через гугл-аккаунт",
            keyValue("code", code));

        return securityService.tokenExchange(code);
    }

    @Override
    public ResponseEntity<?> authorizeLogin(AuthorizeRequestDto authorizeRequestDto) {
        Either<Submit2faResponseDto, QrResponseDto> result = securityService.authorizeUserGoogle(
            authorizeRequestDto);
        log.info("get request on authorize by google auth");
        return result.fold(
            ResponseEntity::ok,
            ResponseEntity::ok
        );
    }

    @Override
    public Submit2faResponseDto authorizeSubmit(Submit2faRequestDto submit2faRequestDto,
        String authHeader) {
        log.info("get request on submit authorize by google");
        return securityService.submit2fa(submit2faRequestDto, authHeader);
    }

    @Override
    public Verify2faResponseDto authorizeVerify(Verify2faRequestDto verify2faRequestDto) {
        log.info("get request on verify authorize by google");
        return securityService.verify2fa(verify2faRequestDto);
    }

    @Override
    public MessageUserResponseDto restorePassword(String email) {

        log.info("Отправка ссылки для восстановления пароля",
            keyValue("email", email));

        return securityService.restorePassword(email);
    }

    @Override
    public ChangePasswordResponseDto changePassword(ChangePasswordRequestDto requestDto) {

        log.info("Смена пароля пользователя",
            keyValue(CHANGE_PASSWORD_REQUEST_DTO, requestDto.userId()));

        return securityService.changePassword(requestDto);
    }

    @Override
    public RefreshTokenResponseDto refreshToken(String refreshToken,
        HttpServletResponse response) {

        log.info("Обновление access-токена по refresh-токену",
            keyValue(REFRESH, refreshToken));

        if (refreshToken == null || refreshToken.isBlank()) {
            clearRefreshTokenCookie(response, secureCookie);
            throw new InvalidRefreshTokenException(ConstantsUtil.REFRESH_TOKEN_IS_MISSING);
        }

        RefreshTokenResponseDto responseDto = new RefreshTokenResponseDto();
        try {
            responseDto = securityService.refreshToken(refreshToken);

            ResponseCookie cookie = buildRefreshTokenCookie(responseDto);
            response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());

        } catch (Exception e) {
            handleInvalidToken(response, e);
        }

        responseDto.setRefreshToken(null);
        return responseDto;
    }

    /**
     * Приватный метод для создания cookie
     */
    private ResponseCookie buildRefreshTokenCookie(RefreshTokenResponseDto responseDto) {

        log.info("Создание Refresh Token cookies",
            keyValue(REFRESH_TOKEN_RESPONSE_DTO, responseDto));

        return ResponseCookie.from(ConstantsUtil.REFRESH_TOKEN, responseDto.getRefreshToken())
            .httpOnly(true)
            .secure(secureCookie)
            .path("/")
            .maxAge(responseDto.getExpiresIn())
            .sameSite("None")
            .build();
    }


    private void handleInvalidToken(HttpServletResponse response, Exception e) {
        String message = switch (e.getClass().getSimpleName()) {
            case "NotAuthorizedException" ->
                ConstantsUtil.REFRESH_TOKEN_EXPIRED_OR_NOT_VALID_SESSION;
            case "BadRequestException" -> ConstantsUtil.NOT_VALID_TOKEN;
            default -> ConstantsUtil.UPDATE_TOKEN_ERROR;
        };

        clearRefreshTokenCookie(response, secureCookie);
        throw new InvalidRefreshTokenException(message);
    }

    @Override
    public void logout(String refreshToken, HttpServletResponse response) {

        log.info("Завершение сеанса пользователя по команде с фронта или при истекшем токене",
            keyValue(REFRESH, refreshToken));

        if (refreshToken != null && !refreshToken.isBlank()) {
            try {
                securityService.logout(refreshToken);
            } catch (Exception e) {
                log.warn("Refresh token invalid or already expired: {}", e.getMessage());
            }
        }
        clearRefreshTokenCookie(response, secureCookie);
    }
}
