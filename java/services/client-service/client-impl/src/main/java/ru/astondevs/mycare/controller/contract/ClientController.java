package ru.astondevs.mycare.controller.contract;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import ru.astondevs.mycare.dto.address.request.UpdateAddressesForClientRequestDto;
import ru.astondevs.mycare.dto.address.response.UpdateAddressesForClientResponseDto;
import ru.astondevs.mycare.dto.client.request.AttachClientsRequestDto;
import ru.astondevs.mycare.dto.client.request.ChangeProfileRequestDto;
import ru.astondevs.mycare.dto.client.response.AttachClientsResponseDto;
import ru.astondevs.mycare.dto.client.response.BaseClientDto;
import ru.astondevs.mycare.dto.client.response.ClientCard;
import ru.astondevs.mycare.dto.passport.request.PassportRequestDto;
import ru.astondevs.mycare.dto.passport.request.PassportUpdateRequestDto;
import ru.astondevs.mycare.dto.passport.response.PassportResponseDto;
import ru.astondevs.mycare.dto.representative.response.ClientsIdResponseDto;
import ru.astondevs.mycare.model.entity.Passport;
import ru.astondevs.mycare.starterexceptionhandler.model.ErrorResponse;
import ru.astondevs.mycare.util.ApiPath;

/**
 * Контроллер для управления клиентами в системе.
 * <p>
 * Этот интерфейс предоставляет REST API для операций с клиентами, включая получение, обновление,
 * удаление и управление связями с представителями. Все методы требуют аутентификации и некоторых —
 * специфических ролей.
 * <p>
 * Основные функции:
 * <ul>
 *     <li>Получение списка клиентов</li>
 *     <li>Управление профилем клиента</li>
 *     <li>Добавление паспортных данных и адресов</li>
 *     <li>Прикрепление/открепление клиентов к представителям</li>
 * </ul>
 *
 * @author Александр Зуев
 * @since 1.0
 */
@Tag(name = "ClientController", description = "Контроллер для базовой сущности пользователя")
@RequestMapping(ApiPath.CLIENT_SERVICE_BASE)
public interface ClientController {

    /**
     * Предоставляет список всех пользователей, зарегистрированных в системе.
     * <p>
     * Возвращает полный список клиентов без фильтрации. Требует аутентификации.
     *
     * @return список DTO клиентов {@link BaseClientDto}
     */
    @PreAuthorize("isAuthenticated()")
    @ResponseStatus(HttpStatus.OK)
    @GetMapping(ApiPath.CLIENTS)
    List<BaseClientDto> getAllClients();

    /**
     * Получает данные клиента по его уникальному идентификатору.
     * <p>
     * Возвращает детальную информацию о клиенте. Если клиент не найден, возвращает 404. Требует
     * аутентификации. Устаревший метод из UserService.
     *
     * @param clientId уникальный идентификатор клиента {@link UUID}
     * @return DTO клиента {@link BaseClientDto}
     */
    @Operation(
            summary = "ClSr 1 - Получение данных пользователя (Устаревший метод из UserService.)",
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
    @GetMapping(ApiPath.CLIENTS_USER_ID)
    @ResponseStatus(HttpStatus.OK)
    @PreAuthorize("isAuthenticated()")
    BaseClientDto getClientById(@PathVariable @NotNull UUID clientId);

    /**
     * Удаляет клиента по его уникальному идентификатору.
     * <p>
     * Полностью удаляет клиента из системы. Если клиент не найден, возвращает 404. Требует
     * аутентификации. Устаревший метод из UserService.
     *
     * @param clientId уникальный идентификатор клиента {@link UUID}
     */
    @Operation(
            summary = "ClSr - Удаление пользователя администратором системы (Устаревший метод из UserService.)",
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
    @DeleteMapping(ApiPath.CLIENTS_USER_ID)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("isAuthenticated()")
    void deleteClientById(@PathVariable @NotNull UUID clientId);

    /**
     * Обновляет профиль клиента.
     * <p>
     * Изменяет данные профиля клиента по его ID. Требует аутентификации. Устаревший метод из
     * UserService.
     *
     * @param clientId уникальный идентификатор клиента {@link UUID}
     * @param request  DTO с данными для обновления {@link ChangeProfileRequestDto}
     * @return обновленный DTO клиента {@link BaseClientDto}
     */
    @Operation(
            summary = "ClSr ? - Измненение профиля пользователя (Устаревший метод из UserService.)",
            description = "Данный эндпоинт предназначен для изменения данных профиля пользователя по Id."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Профиль изменен",
                    content = {@Content(schema = @Schema(implementation = BaseClientDto.class))}),
            @ApiResponse(responseCode = "400", description = "Запрос содержит некорректные данные.",
                    content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
            @ApiResponse(responseCode = "404", description = "Пользователь не найден.",
                    content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
                    content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
            @ApiResponse(responseCode = "503", description = "Сервер не доступен",
                    content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @PatchMapping(ApiPath.CLIENTS_USER_ID)
    @PreAuthorize("isAuthenticated()")
    BaseClientDto updateClientProfile(@PathVariable @NotNull UUID clientId,
                                      @RequestBody @Valid ChangeProfileRequestDto request);

    /**
     * Добавляет паспортные данные к клиенту.
     * <p>
     * Привязывает паспорт к физическому лицу по его ID. Требует аутентификации. Устаревший метод из
     * UserService.
     *
     * @param clientId уникальный идентификатор клиента {@link UUID}
     * @param request  DTO с паспортными данными {@link PassportRequestDto}
     * @return DTO паспорта {@link PassportResponseDto}
     */
    @Operation(
            summary = "ClSr ? - Добавление паспортных данных Физ.лица (Устаревший метод из UserService.)",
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
    @PutMapping(ApiPath.CLIENTS_USER_ID + "/passport")
    @PreAuthorize("isAuthenticated()")
    PassportResponseDto addPassportToClient(@PathVariable @NotNull UUID clientId,
                                            @RequestBody @Valid PassportRequestDto request);

    /**
     * Добавляет адреса к физическому лицу.
     * <p>
     * Привязывает адреса к клиенту по его ID. Требует аутентификации. Устаревший метод из
     * UserService.
     *
     * @param clientId уникальный идентификатор клиента {@link UUID}
     * @param request  DTO с адресами {@link UpdateAddressesForClientRequestDto}
     * @return DTO с обновленными адресами {@link UpdateAddressesForClientResponseDto}
     */
    @Operation(
            summary = "ClSr ? - Добавление адресов для Физ.лица (Устаревший метод из UserService.)",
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
    @PutMapping(ApiPath.CLIENTS_USER_ID + "/individual/addresses")
    @PreAuthorize("isAuthenticated()")
    UpdateAddressesForClientResponseDto addAddressesToIndividualUser(
            @PathVariable @NotNull UUID clientId, @RequestBody @Valid
            UpdateAddressesForClientRequestDto request);

    /**
     * Обновляет паспортные данные физического лица.
     * <p>
     * Изменяет паспорт по его ID. Требует полного набора данных. Требует аутентификации. Устаревший
     * метод из UserService.
     *
     * @param request    DTO с обновленными паспортными данными {@link PassportUpdateRequestDto}
     * @param passportId уникальный идентификатор паспорта {@link UUID}
     * @return обновленный DTO паспорта {@link PassportResponseDto}
     */
    @Operation(
            summary = "ClSr - 8 Изменение паспортных/личных данных физического лица (Устаревший метод из UserService.)",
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
    @PatchMapping(ApiPath.PASSPORT_UPDATES + "/{passportId}")
    @ResponseStatus(HttpStatus.OK)
    @PreAuthorize("isAuthenticated()")
    PassportResponseDto updateIndividualsPassport(
            @Valid @RequestBody PassportUpdateRequestDto request,
            @PathVariable @NotNull UUID passportId);

    /**
     * Получает список прикрепленных физических лиц для текущего специалиста.
     * <p>
     * Возвращает клиентов, прикрепленных к страховому специалисту. Требует роли INSURANCE_SPECIALIST_IC.
     *
     * @return список карточек клиентов {@link ClientCard}
     */
    @Operation(
            summary = "EM-CLS/5.14-EP Просмотр списка прикрепленных физ. лиц",
            description = """
            Возвращает список физических лиц, прикреплённых к текущему страховому
            специалисту. Каждая карточка содержит информацию о компании.
            """
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Успешный ответ со списком физических лиц"),
            @ApiResponse(responseCode = "204", description = "Нет прикреплённых физических лиц"),
            @ApiResponse(responseCode = "400", description = "Неверный запрос",
                    content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
            @ApiResponse(responseCode = "401", description = "Требуется авторизация",
                    content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
            @ApiResponse(responseCode = "404", description = "Ресурс не найден",
                    content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
                    content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
            @ApiResponse(responseCode = "503", description = "Сервер не доступен",
                    content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @GetMapping(ApiPath.ASSIGNED_INDIVIDUALS)
    @ResponseStatus(HttpStatus.OK)
    @PreAuthorize("hasRole('INSURANCE_SPECIALIST_IC')")
    List<ClientCard> getAssignedIndividuals();

    /**
     * Прикрепляет клиентов к представителю.
     * <p>
     * Добавляет связь между специалистом и клиентами. Требует роли INSURANCE_SPECIALIST_IC.
     *
     * @param clientsId DTO с ID клиентов для прикрепления {@link AttachClientsRequestDto}
     * @return DTO с результатом прикрепления {@link AttachClientsResponseDto}
     */
    @Operation(
            summary = "EM-CLS/5.17.1-EP Добавление физ. лица в список прикрепленных физ. лиц",
            description = """
            Данный эндпоинт реализует запрос к Client Service для добавления связи между
            специалистом страховой компании и выбранным (возможен множественный выбор) физ.
            лицом. Физ. лицо включается в список прикрепленных клиентов и исключается из списка
            доступных для добавления клиентов.
            """
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Физ. лица успешно прикреплены",
                    content = {
                            @Content(schema = @Schema(implementation = AttachClientsResponseDto.class))}),
            @ApiResponse(responseCode = "400", description = "Неверный запрос",
                    content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
            @ApiResponse(responseCode = "401", description = "Требуется авторизация",
                    content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
            @ApiResponse(responseCode = "404", description = "Ресурс не найден",
                    content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
            @ApiResponse(responseCode = "409", description = "Конфликт: некоторые клиенты уже прикреплены",
                    content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
                    content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @PatchMapping(ApiPath.ATTACH_INDIVIDUALS)
    @ResponseStatus(HttpStatus.OK)
    @PreAuthorize("hasRole('INSURANCE_SPECIALIST_IC')")
    AttachClientsResponseDto attachClientsToRepresentative(
            @RequestBody @Valid AttachClientsRequestDto clientsId);

    /**
     * Открепляет клиентов от представителя.
     * <p>
     * Удаляет связь между специалистом и клиентами. Требует роли INSURANCE_SPECIALIST_IC.
     *
     * @param request DTO с ID клиентов для открепления {@link ClientsIdResponseDto}
     * @return DTO с результатом открепления {@link ClientsIdResponseDto}
     */
    @Operation(
            summary = "EM-CLS/5.17.2-EP Удаление физ. лица из списка прикрепленных физ. лиц",
            description = """
            Данный эндпоинт реализует запрос к Client Service для удаления связи
            между специалистом страховой компании и выбранным (возможен множественный
            выбор) физ. лицом. ФЛ. лицо исключается из списка прикрепленных,
            оставаясь доступным для повторного прикрепления в будущем.
            """
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Физ. лица успешно прикреплены",
                    content = {
                            @Content(schema = @Schema(implementation = AttachClientsResponseDto.class))}),
            @ApiResponse(responseCode = "400", description = "Неверный запрос",
                    content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
            @ApiResponse(responseCode = "401", description = "Требуется авторизация",
                    content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
            @ApiResponse(responseCode = "404", description = "Ресурс не найден",
                    content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
                    content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @PatchMapping(ApiPath.DETACH_INDIVIDUALS)
    @ResponseStatus(HttpStatus.OK)
    @PreAuthorize("hasRole('INSURANCE_SPECIALIST_IC')")
    ClientsIdResponseDto detachIndividualsByInsuranceSpecialistIc(
            @RequestBody @Valid ClientsIdResponseDto request
    );
}
