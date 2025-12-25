package ru.astondevs.mycare.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import ru.astondevs.mycare.dto.address.request.UpdateAddressesForIndividualRequestDto;
import ru.astondevs.mycare.dto.address.request.UpdatePostAddressForIndividualRequestDto;
import ru.astondevs.mycare.dto.address.request.UpdateRegistrationAddressForIndividualRequestDto;
import ru.astondevs.mycare.dto.address.response.UpdateAddressesForIndividualResponseDto;
import ru.astondevs.mycare.dto.address.response.UpdateRegistrationAddressForIndividualResponseDto;
import ru.astondevs.mycare.dto.address.response.UpdatePostAddressForIndividualResponseDto;
import ru.astondevs.mycare.dto.passport.request.PassportRequestDto;
import ru.astondevs.mycare.dto.passport.request.PassportUpdateRequestDto;
import ru.astondevs.mycare.dto.passport.response.PassportResponseDto;
import ru.astondevs.mycare.dto.user.request.ChangeProfileRequestDto;
import ru.astondevs.mycare.dto.user.response.BaseUserDto;
import ru.astondevs.mycare.model.entity.Passport;
import ru.astondevs.mycare.model.entity.User;
import ru.astondevs.mycare.starterexceptionhandler.handler.ErrorResponse;
import ru.astondevs.mycare.util.ApiPath;

/**
 * Контроллер для базовой сущности {@linkplain User}
 *
 * @author Mikhail Snikhovskii
 */
@RequestMapping(ApiPath.USER_SERVICE_BASE)
@Validated
@Tag(name = "UserController", description = "Контроллер для базовой сущности пользователя")
public interface UserController {

    /**
     * Предоставляет список всех пользователей, зарегистрированных в системе
     *
     * @return список ДТО пользователей.
     */
    @GetMapping(ApiPath.USERS)
    List<BaseUserDto> getAllUsers();

    @Operation(
        summary = "UsSr 1 - Получение данных пользователя",
        description = "Данный эндпоинт предназначен для получения данных пользователя по ID."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Пользователь найден"),
        @ApiResponse(responseCode = "400", description = "Запрос содержит некорректные данные.",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "Пользователь не найден.",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "503", description = "Сервер не доступен",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @GetMapping(ApiPath.USERS_BY_ID)
    @ResponseStatus(HttpStatus.OK)
    BaseUserDto getUserById(@PathVariable UUID userId);

    @Operation(
        summary = "UsSr - Удаление пользователя администратором системы",
        description = "Данный эндпоинт предназначен для удаления пользователя по его ID."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Пользователь удален"),
        @ApiResponse(responseCode = "400", description = "Запрос содержит некорректные данные.",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "Пользователь не найден.",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "503", description = "Сервер не доступен",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @DeleteMapping(ApiPath.USERS_BY_ID)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteUserById(@PathVariable UUID userId);

    @Operation(
        summary = "UsSr ? - Измненение профиля пользователя",
        description = "Данный эндпоинт предназначен для изменения данных профиля пользователя по Id."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Профиль изменен",
            content = {@Content(schema = @Schema(implementation = BaseUserDto.class))}),
        @ApiResponse(responseCode = "400", description = "Запрос содержит некорректные данные.",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "Пользователь не найден.",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "503", description = "Сервер не доступен",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @PatchMapping(ApiPath.USERS_BY_ID)
    BaseUserDto updateUserProfile(@PathVariable UUID userId, @RequestBody @Valid
    ChangeProfileRequestDto request);

    @Operation(
        summary = "UsSr ? - Добавление паспортных данных Физ.лица",
        description = "Данный эндпоинт предназначен для добавления паспортных данных физ.лица по Id."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Паспорт добавлен",
            content = {@Content(schema = @Schema(implementation = PassportRequestDto.class))}),
        @ApiResponse(responseCode = "400", description = "Запрос содержит некорректные данные.",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "Пользователь не найден.",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "503", description = "Сервер не доступен",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @PutMapping(ApiPath.USERS_BY_ID + "/passport")
    PassportResponseDto addPassportToUser(@PathVariable UUID userId, @RequestBody @Valid
    PassportRequestDto request);

    @Operation(
        summary = "UsSr ? - Добавление адресов для Физ.лица",
        description = "Данный эндпоинт предназначен для добавления адресов физ.лицу по Id."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Паспорт добавлен",
            content = {@Content(schema = @Schema(implementation = PassportRequestDto.class))}),
        @ApiResponse(responseCode = "400", description = "Запрос содержит некорректные данные.",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "Пользователь не найден.",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "503", description = "Сервер не доступен",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @PutMapping(ApiPath.USERS_BY_ID + "/individual/addresses")
    UpdateAddressesForIndividualResponseDto addAddressesToIndividualUser(@PathVariable UUID userId,
        @RequestBody @Valid
        UpdateAddressesForIndividualRequestDto request);

    @Operation(
        summary = "UsSr 9 - Обновление адреса проживания для Физ.лица",
        description = "Данный эндпоинт предназначен для обновления адреса проживания по id физ.лица и "
                      + "id адреса проживания"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Адрес обновлен",
            content = {@Content(schema =
            @Schema(implementation = UpdatePostAddressForIndividualResponseDto.class))}),
        @ApiResponse(responseCode = "400", description = "Запрос содержит некорректные данные.",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "Пользователь не найден.",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "503", description = "Сервер не доступен",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @PutMapping("/users/{userId}/addresses/{addressId}")
    UpdatePostAddressForIndividualResponseDto updatePostAddressToIndividualUser(
        @PathVariable UUID userId,
        @PathVariable UUID addressId,
        @Valid @RequestBody UpdatePostAddressForIndividualRequestDto request);

  @Operation(
      summary = "UsSr 10 - Обновление адреса регистрации для Физ.лица",
      description = "Данный эндпоинт предназначен для обновления адреса регистрации по id физ.лица и "
                    + "id адреса регистрации"
  )
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Адрес обновлен",
          content = {@Content(schema =
          @Schema(implementation = UpdateRegistrationAddressForIndividualResponseDto.class))}),
      @ApiResponse(responseCode = "400", description = "Запрос содержит некорректные данные.",
          content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
      @ApiResponse(responseCode = "404", description = "Пользователь не найден.",
          content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
      @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
          content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
      @ApiResponse(responseCode = "503", description = "Сервер не доступен",
          content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
  })
  @PutMapping("/users/{userId}/address-registration/{addressId}")
  UpdateRegistrationAddressForIndividualResponseDto updateRegistrationAddressToIndividualUser(
      @PathVariable UUID userId,
      @PathVariable UUID addressId,
      @Valid @RequestBody UpdateRegistrationAddressForIndividualRequestDto request);

    @Operation(
        summary = "UsSr - 8 Изменение паспортных/личных данных физического лица",
        description = """
            Обновляет паспортные данные пользователя в системе.
            Требует полного набора корректных паспортных данных.
            """
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Паспортные данные успешно обновлены",
            content = {@Content(schema = @Schema(implementation = Passport.class))}),
        @ApiResponse(responseCode = "400", description = "Некорректные входные данные",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "401", description = "Требуется авторизация",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "Пользователь не найден",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @PatchMapping(ApiPath.PASSPORT_UPDATES)
    @ResponseStatus(HttpStatus.OK)
    PassportResponseDto updateIndividualsPassport(
        @Valid @RequestBody PassportUpdateRequestDto requestDto);
}
