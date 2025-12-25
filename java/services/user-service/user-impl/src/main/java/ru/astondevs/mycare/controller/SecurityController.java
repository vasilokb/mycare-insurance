package ru.astondevs.mycare.controller;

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
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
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
import ru.astondevs.mycare.starterexceptionhandler.handler.ErrorResponse;

@RequestMapping("api/v1/user-service")
@Tag(name = "SecurityController",
    description = "Контроллер для регистрации и авторизации пользователей")
@Validated
public interface SecurityController {

    /**
     * Регистрация пользователя
     *
     * @param requestDto данные для регистрации пользователя
     * @return сообщение об успешной регистрации
     */
    @Operation(
        summary = "UsSr 24 - Регистрация пользователя (Физ. лицо) через логин и пароль",
        description = "Данный EndPoint описывает процесс регистрации нового пользователя (физ лицо) в системе (через Keycloak)"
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
    MessageUserResponseDto registerIndividualUser(@RequestBody @Valid
    RegisterIndividualUserRequestDto requestDto);

    /**
     * Регистрация компании
     *
     * @param requestDto данные для регистрации компании
     * @return сообщение об успешной регистрации
     */
    @Operation(
        summary = "UsSr 26 - Регистрация пользователя(Юр лицо) через Администратора компании",
        description = "Регистрация юр.лица в системе, с keycloak"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Успешная регистрация пользователя"),
        @ApiResponse(responseCode = "409", description = "Пользователь с такими данными " +
                                                         "уже существует",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping(value = "/registration/company")
    MessageUserResponseDto registerCompanyUser(@RequestBody @Valid
    RegisterCompanyUserRequestDto requestDto);

    /**
     * Регистрация сотрудника компании Администратором сайта.
     *
     * @param requestDto данные для регистрации сотрудника
     * @return сообщение об успешной регистрации
     */
    @Operation(
        summary = "UsSr 1 - Регистрация Сотрудника СК через Администратора компании",
        description = "Данный EP описывает процесс регистрации Сотрудника СК "
                      + "(Модератора/Специалиста СК) в системе My Care. По итогам данного EP данные"
                      + " о сотруднике должны быть сохранены в системе, с keycloak"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Сотрудник успешно добавлен в систему"),
        @ApiResponse(responseCode = "409", description = "Сотрудник с такими данными " +
                                                         "уже существует",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/registration/employee")
    MessageUserResponseDto registerEmployee(
        @Valid @RequestBody RegisterEmployeeRequestDto requestDto);

    /**
     * Вход в аккаунт
     *
     * @param requestDto данные для входа
     * @return Токен с данными пользователя
     */
    @Operation(
        summary = "UsSr 19 - Авторизация пользователя через логин и пароль",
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
    AuthorizeRequestDto requestDto,
        @RequestHeader(value = "X-User-TimeZone", required = false) Integer timeZone,
        HttpServletResponse response);

    /**
     * Вход в аккаунт по телефону
     *
     * @param requestDto данные для входа
     * @return Токен с данными пользователя
     */
    @Operation(
        summary = "UsSr 19 - Авторизация пользователя через логин и пароль",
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
    AuthorizePhoneRequestDto requestDto,
        @RequestHeader(value = "X-User-TimeZone", required = false) Integer timeZone,
        HttpServletResponse response);

    /**
     * Обмен токена Google на токен
     *
     * @param code код GoogleCloud
     * @return Токен с данными пользователя
     */
    @Operation(
        summary = "UsSr 20 - Авторизация пользователя через гугл-аккаунт\n",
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
     * Отправка ссылки для восстановления пароля
     *
     * @param email Email аккаунта для восстановления
     * @return Сообщение об успешной отправке ссылки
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
    MessageUserResponseDto restorePassword(@Valid @RequestParam @Email String email);

    /**
     * Смена пароля пользователя
     *
     * @param requestDto старый пароль
     * @return newPassword новый пароль аккаунта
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
        @RequestBody @Valid ChangePasswordRequestDto requestDto);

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
        @CookieValue(value = "refreshToken", required = false) String refreshToken,
        @RequestHeader(value = "X-User-TimeZone", required = false) Integer timezone,
        HttpServletResponse response);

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
    void logout(@CookieValue(value = "refreshToken", required = false) String refreshToken,
        HttpServletResponse response);
}
