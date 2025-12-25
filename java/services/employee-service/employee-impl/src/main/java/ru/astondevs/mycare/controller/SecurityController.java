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
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import ru.astondevs.mycare.dto.auth.request.AuthorizePhoneRequestDto;
import ru.astondevs.mycare.dto.auth.request.AuthorizeRequestDto;
import ru.astondevs.mycare.dto.auth.request.RegisterEmployeeRequestDto;
import ru.astondevs.mycare.dto.auth.request.Submit2faRequestDto;
import ru.astondevs.mycare.dto.auth.request.Verify2faRequestDto;
import ru.astondevs.mycare.dto.auth.response.AuthorizeResponseDto;
import ru.astondevs.mycare.dto.auth.response.Submit2faResponseDto;
import ru.astondevs.mycare.dto.auth.response.Verify2faResponseDto;
import ru.astondevs.mycare.dto.employee.response.MessageUserResponseDto;
import ru.astondevs.mycare.dto.security.request.ChangePasswordRequestDto;
import ru.astondevs.mycare.dto.security.response.ChangePasswordResponseDto;
import ru.astondevs.mycare.dto.security.response.RefreshTokenResponseDto;
import ru.astondevs.mycare.starterexceptionhandler.model.ErrorResponse;
import ru.astondevs.mycare.util.ConstantsUtil;

@Tag(name = "SecurityController",
    description = "Контроллер для регистрации и авторизации сотрудников компании")
@RequestMapping("/api/v1/employee-service")
public interface SecurityController {

    /**
     * Эндпоинт для регистрации сотрудника через логин и пароль.
     *
     * @param requestDto дто за данными пользователя.
     * @return MessageUserResponseDto
     */
    @Operation(summary = "EmSr ? - Регистрация сотрудника через логин и пароль")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Успешная регистрация пользователя"),
        @ApiResponse(responseCode = "409", description = "Пользователь уже существует",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PostMapping("/registration/employee")
    @ResponseStatus(HttpStatus.CREATED)
    MessageUserResponseDto registerIndividualUser(
        @RequestBody @Valid RegisterEmployeeRequestDto requestDto);

    /**
     * Эндпоинт для аутентификации пользователя через логин и пароль
     *
     * @param requestDto ДТО с учетными данными пользователя.
     * @return AuthorizeResponseDto ДТО с данными после аутентификации.
     */
    @Operation(summary = "EmSr ? - Аутентификация пользователя через логин и пароль")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Успешный вход"),
        @ApiResponse(responseCode = "401", description = "Неверный пароль",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PostMapping("/auth")
    AuthorizeResponseDto authorize(
        @Valid @RequestBody AuthorizeRequestDto requestDto,
        HttpServletResponse response
    );

    /**
     * Эндпоинт для аутентификации пользователя через телефон
     *
     * @param requestDto ДТО с учетными данными пользователя.
     * @return AuthorizeResponseDto ДТО с данными после аутентификации.
     */
    @Operation(summary = "EmSr ? - Авторизация пользователя через телефон")
    @PostMapping("/auth/phone")
    AuthorizeResponseDto authorizeByPhone(
        @Valid @RequestBody AuthorizePhoneRequestDto requestDto,
        HttpServletResponse response
    );

    /**
     * Эндпоинт для аутентификации пользователя через Google
     *
     * @param code - код из приложения для аутентификации
     * @return AuthorizeResponseDto ДТО с данными после аутентификации.
     */
    @Operation(summary = "EmSr ? - Авторизация пользователя через Google")
    @GetMapping("/auth/callback")
    AuthorizeResponseDto authorizeGoogle(@Valid @RequestParam String code);

    @Operation(summary = "EM-RAS/2.1-EP - Эндпоинт выполняет первичную " +
                         "аутентификацию пользователя " +
                         "по e-mail и паролю. После успешной проверки пользователь переходит " +
                         "на этап EM-RAS/2.2.2-EP Подтверждение одноразового пароля, завершение " +
                         "авторизации")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Успешная авторизация"),
        @ApiResponse(responseCode = "401", description = "Требуется авторизация",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "404", description = "Ресурс не найден",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PostMapping(ConstantsUtil.AUTH_LOGIN)
    ResponseEntity<?> authorizeLogin(@Valid @RequestBody AuthorizeRequestDto authorizeRequestDto);

    /**
     * Эндпоинт для активации двухфакторной аутентификации (2FA) сотрудника компании
     *
     * @param submit2faRequestDto ДТО содержит информацию для активации 2FA
     * @return Submit2faResponseDto содержащую флаг, указывающий на необходимость ввода одноразового
     * пароля
     */
    @Operation(summary = "EM-RAS/2.2-EP - Эндпоинт используется для активации двухфакторной " +
                         "аутентификации (2FA) сотрудника компании")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Успешная авторизация"),
        @ApiResponse(responseCode = "400", description = "Невалидный одноразовый пароль",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "401", description = "Требуется авторизация",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "404", description = "Пользователь не найден",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PostMapping(ConstantsUtil.SUBMIT_2FA)
    Submit2faResponseDto authorizeSubmit(
        @Valid @RequestBody Submit2faRequestDto submit2faRequestDto,
        @RequestHeader(value = "Authorization") String authHeader);

    /**
     * Эндпоинт используется для выдачи токенов доступа сотруднику, у которого уже активирована
     * двухфакторная аутентификация (2FA)
     *
     * @param verify2faRequestDto ДТО содержащая информацию для подтверждения 2FA
     * @return Verify2faResponseDto содержащая данные по JWT токену
     */
    @Operation(summary = "EM-RAS/2.3-EP - Эндпоинт используется для выдачи токенов доступа " +
                         "сотруднику, у которого уже активирована " +
                         "двухфакторная аутентификация (2FA)")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Успешная авторизация"),
        @ApiResponse(responseCode = "400", description = "Невалидный одноразовый пароль",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "401", description = "Требуется авторизация",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "404", description = "Пользователь не найден",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PostMapping(ConstantsUtil.VERIFY_2FA)
    Verify2faResponseDto authorizeVerify(
        @Valid @RequestBody Verify2faRequestDto verify2faRequestDto);

    /**
     * Эндпоинт для отправки ссылки на восстановление пароля.
     *
     * @param email - адрес почты
     * @return MessageUserResponseDto Ответ с сообщением для сотрудника
     */
    @Operation(summary = "Отправка ссылки для восстановления пароля")
    @PostMapping("/auth/restore-password")
    MessageUserResponseDto restorePassword(@Valid @RequestParam @Email String email);

    /**
     * Эндпоинт для изменения пароля пользователя.
     *
     * @param requestDto ДТО с информацией для смены пароля
     * @return ChangePasswordResponseDto ДТО с паролем.
     */
    @Operation(summary = "Смена пароля пользователя")
    @PutMapping("/change")
    ChangePasswordResponseDto changePassword(
        @RequestBody @Valid ChangePasswordRequestDto requestDto);

    /**
     * Эндпоинт для обновления access-токена по refresh-токену
     *
     * @param refreshToken - рефреш-токен
     * @return RefreshTokenResponseDto с обновленной информацией токена для авторизованного
     * пользователя.
     */
    @Operation(summary = "Обновление access-токена по refresh-токену")
    @PostMapping("/auth/refresh")
    RefreshTokenResponseDto refreshToken(
        @CookieValue(value = "refreshToken", required = false) String refreshToken,
        HttpServletResponse response
    );

    /**
     * Эндпоинт для завершения текущей сессии сотрудника.
     *
     * @param refreshToken рефреш-токен
     */
    @Operation(summary = "Завершение сеанса пользователя (logout)")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PostMapping("/auth/logout")
    void logout(@CookieValue(value = "refreshToken", required = false) String refreshToken,
        HttpServletResponse response);
}
