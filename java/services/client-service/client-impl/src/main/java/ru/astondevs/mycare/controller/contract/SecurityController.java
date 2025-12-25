package ru.astondevs.mycare.controller.contract;

import static ru.astondevs.mycare.util.ConstantsUtil.REFRESH;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import ru.astondevs.mycare.dto.auth.request.AuthorizePhoneRequestDto;
import ru.astondevs.mycare.dto.auth.request.AuthorizeRequestDto;
import ru.astondevs.mycare.dto.auth.request.RegisterClientRequestDto;
import ru.astondevs.mycare.dto.auth.response.AuthorizeResponseDto;
import ru.astondevs.mycare.dto.auth.response.MessageClientResponseDto;
import ru.astondevs.mycare.dto.security.request.ChangePasswordRequestDto;
import ru.astondevs.mycare.dto.security.response.ChangePasswordResponseDto;
import ru.astondevs.mycare.dto.security.response.RefreshTokenResponseDto;
import ru.astondevs.mycare.starterexceptionhandler.model.ErrorResponse;
import ru.astondevs.mycare.util.ApiPath;

/**
 * Контроллер для управления безопасностью: регистрация, авторизация, смена пароля и управление
 * токенами.
 * <p>
 * Этот интерфейс предоставляет REST API для операций аутентификации и авторизации пользователей,
 * включая регистрацию, вход, восстановление пароля и управление сессиями.
 * <p>
 * Основные функции:
 * <ul>
 *     <li>Регистрация и авторизация пользователей</li>
 *     <li>Управление паролями и токенами</li>
 *     <li>Блокировка пользователей</li>
 * </ul>
 *
 * @author Александр Зуев
 * @since 1.0
 */
@Tag(name = "SecurityController",
    description = "Контроллер для регистрации и авторизации пользователей")
@RequestMapping(ApiPath.CLIENT_SERVICE_BASE)
public interface SecurityController {

    /**
     * Регистрирует нового физического лица в системе.
     * <p>
     * Создает учетную запись пользователя через Keycloak. Возвращает сообщение об успешной регистрации.
     *
     * @param requestDto DTO с данными для регистрации {@link RegisterClientRequestDto}
     * @return DTO с сообщением о регистрации {@link MessageClientResponseDto}
     */
    @Operation(
        summary = "ClSr 24 - Регистрация пользователя (Физ. лицо) через логин и пароль",
        description = "Данный EndPoint описывает процесс регистрации " +
                      "нового пользователя (физ лицо) в системе (через Keycloak)"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Успешная регистрация пользователя"),
        @ApiResponse(responseCode = "409", description = "Пользователь с такими данными " +
                                                         "уже существует",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @PostMapping("/registration/individual")
    @ResponseStatus(HttpStatus.CREATED)
    MessageClientResponseDto registerIndividualUser(
        @RequestBody @Valid RegisterClientRequestDto requestDto);

    /**
     * Авторизует пользователя по логину и паролю.
     * <p>
     * Проверяет учетные данные и возвращает токены. Устанавливает cookie с refresh token.
     *
     * @param request DTO с данными для авторизации {@link AuthorizeRequestDto}
     * @param response HTTP-ответ для установки cookie {@link HttpServletResponse}
     * @return DTO с токенами {@link AuthorizeResponseDto}
     */
    @Operation(
        summary = "ClSr 19 - Авторизация пользователя через логин и пароль",
        description = "Данный EndPoint описывает процесс регистрации нового пользователя (юр. лицо) в системе"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Успешный вход"),
        @ApiResponse(responseCode = "401", description = "Неверный пароль",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "403", description = "Доступ заблокирован",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "Пользователя с такими данными " +
                                                         "не существует",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @PostMapping("/auth")
    AuthorizeResponseDto authorize(@Valid @RequestBody
        AuthorizeRequestDto request,
        HttpServletResponse response);

    /**
     * Авторизует пользователя по телефону.
     * <p>
     * Проверяет учетные данные по телефону и возвращает токены. Устанавливает cookie с refresh token.
     *
     * @param request DTO с данными для авторизации по телефону {@link AuthorizePhoneRequestDto}
     * @param response HTTP-ответ для установки cookie {@link HttpServletResponse}
     * @return DTO с токенами {@link AuthorizeResponseDto}
     */
    @Operation(
        summary = "ClSr 19 - Авторизация пользователя через логин и пароль",
        description = "Данный EndPoint описывает процесс регистрации нового пользователя (юр. лицо) в системе"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Успешный вход"),
        @ApiResponse(responseCode = "401", description = "Неверный пароль",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "403", description = "Доступ заблокирован",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "Пользователя с такими данными " +
                                                         "не существует",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @PostMapping("/auth/phone")
    AuthorizeResponseDto authorizeByPhone(@Valid @RequestBody
        AuthorizePhoneRequestDto request,
        HttpServletResponse response);

    /**
     * Авторизует пользователя через Google OAuth.
     * <p>
     * Обменивает код авторизации Google на JWT-токены.
     *
     * @param code код авторизации от Google
     * @return DTO с токенами {@link AuthorizeResponseDto}
     */
    @Operation(
        summary = "ClSr 20 - Авторизация пользователя через гугл-аккаунт\n",
        description = "Обмен токена Google на JWT Token"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Успешный вход"),
        @ApiResponse(responseCode = "403", description = "Доступ заблокирован",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @GetMapping("/auth/callback")
    AuthorizeResponseDto authorizeGoogle(@Valid @RequestParam String code);

    /**
     * Отправляет ссылку для восстановления пароля.
     * <p>
     * Отправляет email с ссылкой для сброса пароля.
     *
     * @param email email пользователя для восстановления
     * @return DTO с сообщением об отправке {@link MessageClientResponseDto}
     */
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Успешная отправка"),
        @ApiResponse(responseCode = "404", description = "Пользователя с такими данными " +
                                                         "не существует",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @PostMapping("/auth/restore-password")
    MessageClientResponseDto restorePassword(@Valid @RequestParam @Email String email);

    /**
     * Изменяет пароль пользователя.
     * <p>
     * Обновляет пароль после проверки старого.
     *
     * @param request DTO с данными для смены пароля {@link ChangePasswordRequestDto}
     * @return DTO с результатом смены {@link ChangePasswordResponseDto}
     */
    @Operation(
        summary = " Смена пароля пользователя",
        description = "Данный EndPoint описывает процесс смены пароля пользователя"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Пароль успешно изменен"),
        @ApiResponse(responseCode = "404", description = "Пользователя с такими данными " +
                                                         "не существует",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @PutMapping("/change")
    ChangePasswordResponseDto changePassword(
        @RequestBody @Valid ChangePasswordRequestDto request);

    /**
     * Блокирует пользователя по email.
     * <p>
     * Отключает доступ к аккаунту по email.
     *
     * @param email email пользователя для блокировки
     */
    @Operation(
        summary = "Блокировка пользователя по почте\n",
        description = "Блокировка пользователя по почте"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Пользователь заблокирован"),
        @ApiResponse(responseCode = "403", description = "Доступ заблокирован",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PatchMapping("/block")
    void blockUserByEmail(@Valid @RequestParam String email);

    /**
     * Обновляет access-токен по refresh-токену.
     * <p>
     * Генерирует новые токены, если refresh-токен валиден. Устанавливает cookie.
     *
     * @param refreshToken refresh-токен из cookie
     * @param response     HTTP-ответ для установки cookie {@link HttpServletResponse}
     * @return DTO с новыми токенами {@link RefreshTokenResponseDto}
     */
    @Operation(
        summary = "Обновление access-токена по refresh-токену",
        description = "Позволяет получить новый access и refresh токены, если access истек"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Токен успешно обновлён"),
        @ApiResponse(responseCode = "400", description = "Некорректный refresh токен",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "401", description = "Refresh токен недействителен или истек",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @PostMapping("/auth/refresh")
    RefreshTokenResponseDto refreshToken(
        @CookieValue(value = REFRESH, required = false) String refreshToken,
        HttpServletResponse response
    );

    /**
     * Завершает сеанс пользователя.
     * <p>
     * Инвалидирует refresh-токен и очищает cookie.
     *
     * @param refreshToken refresh-токен из cookie
     * @param response     HTTP-ответ для очистки cookie {@link HttpServletResponse}
     */
    @Operation(
        summary = "Завершение сеанса пользователя по команде с фронта или при истекшем токене",
        description = "Инвалидация refresh токена — пользователь полностью выходит из системы"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Выход выполнен успешно"),
        @ApiResponse(responseCode = "400", description = "Некорректный refresh токен",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PostMapping("/auth/logout")
    void logout(@CookieValue(value = REFRESH, required = false) String refreshToken,
        HttpServletResponse response);
}
