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
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import ru.astondevs.mycare.dto.address.request.UpdateAddressesForEmployeeRequestDto;
import ru.astondevs.mycare.dto.address.response.UpdateAddressesForEmployeeResponseDto;
import ru.astondevs.mycare.dto.employee.request.update.EmployeeProfileFullUpdateRequestDto;
import ru.astondevs.mycare.dto.employee.response.BaseEmployeeDto;
import ru.astondevs.mycare.dto.employee.response.EmployeeBriefInfoDto;
import ru.astondevs.mycare.dto.employee.response.EmployeeDto;
import ru.astondevs.mycare.dto.employee.response.EmployeeProfileDto;
import ru.astondevs.mycare.dto.employee.response.EmployeeProfileFullResponseDto;
import ru.astondevs.mycare.dto.employee.response.PersonalInformationBlockDto;
import ru.astondevs.mycare.dto.passport.request.PassportRequestDto;
import ru.astondevs.mycare.dto.passport.request.PassportUpdateRequestDto;
import ru.astondevs.mycare.dto.passport.response.PassportResponseDto;
import ru.astondevs.mycare.starterexceptionhandler.model.ErrorResponse;
import ru.astondevs.mycare.util.ConstantsUtil;

@Tag(name = "EmployeeController", description = "Контроллер для работы с сотрудниками")
@RequestMapping(ConstantsUtil.EMPLOYEE_SERVICE_BASE)
public interface EmployeeController {

    /**
     * Эндпоинт предоставляет доступ к блоку с персональными данными специалиста по работе с
     * юридическими лицами.
     *
     * @return PersonalInformationBlockDto
     */
    @Operation(
        summary = "EM-EMP/5.2.1-EP Блок личной информации",
        description = """
            Эндпоинт предоставляет доступ к блоку с персональными данными специалиста по работе
            с юридическими лицами. Используется для отображения на странице Профиль в рабочей
            панели сотрудников.
            """
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Личная информация"),
        @ApiResponse(responseCode = "400", description = "Неверный запрос"),
        @ApiResponse(responseCode = "404", description = "Ресурс не найден"),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PreAuthorize("hasRole('INSURANCE_SPECIALIST_CC')")
    @GetMapping(ConstantsUtil.EMPLOYEES)
    @ResponseStatus(HttpStatus.OK)
    PersonalInformationBlockDto getAllPersonalInformation();

    /**
     * Эндпоинт для получения сотрудника по keycloakId
     *
     * @param keycloakId - KeycloakId
     * @return EmployeeDto
     */
    @Operation(
        summary = "Получение сотрудника по keycloakId",
        description = "Возвращает данные сотрудника по его keycloakId"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Сотрудник найден"),
        @ApiResponse(responseCode = "404", description = "Сотрудник не найден",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PreAuthorize("isAuthenticated()")
    @GetMapping(ConstantsUtil.EMPLOYEE_BY_KEYCLOAKID)
    @ResponseStatus(HttpStatus.OK)
    EmployeeDto getEmployeeByKeycloakId(@PathVariable UUID keycloakId);

    /**
     * Эндпоинт для получения всех сотрудников
     *
     * @return List<BaseEmployeeDto> список DTO сотрудников
     */
    @Operation(
        summary = "Получение всех сотрудников",
        description = "Возвращает список всех сотрудников"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Список сотрудников",
            content = @Content(schema = @Schema(implementation = BaseEmployeeDto.class)))
    })
    @PreAuthorize("isAuthenticated()")
    @GetMapping
    List<BaseEmployeeDto> getAllEmployees();

    /**
     * Эндпоинт для получения сотрудника по его ID
     *
     * @param employeeId уникальный идентификатор сотрудника
     * @return BaseEmployeeDto
     */
    @Operation(
        summary = "Получение сотрудника по ID",
        description = "Возвращает данные сотрудника по его уникальному ID"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Сотрудник найден",
            content = @Content(schema = @Schema(implementation = BaseEmployeeDto.class))),
        @ApiResponse(responseCode = "404", description = "Сотрудник не найден",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PreAuthorize("isAuthenticated()")
    @GetMapping(ConstantsUtil.EMPLOYEES_USER_ID)
    @ResponseStatus(HttpStatus.OK)
    BaseEmployeeDto getEmployeeById(@PathVariable UUID employeeId);

    /**
     * Эндпоинт для просмотра профиля специалиста / менеджера
     *
     * @return EmployeeProfileDto
     */
    @Operation(
        summary = "EM-EMP/5.6-EP Просмотр профиля специалиста ск/менеджера",
        description = """
            Данный эндпоинт описывает процесс просмотра профиля специалиста
            страховой компании/менеджера.
            """
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Успешный ответ с данными профиля",
            content = @Content(schema = @Schema(implementation = BaseEmployeeDto.class))),
        @ApiResponse(responseCode = "400", description = "Неверный запрос",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "404", description = "Сотрудник не найден",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PreAuthorize(
        "hasAnyRole(" +
        "'INSURANCE_SPECIALIST_IC'," +
        "'INSURANCE_SPECIALIST_СC'," +
        "'INSURANCE_CLAIM_SPECIALIST_IC'," +
        "'INSURANCE_CLAIM_SPECIALIST_CC'," +
        "'INSURANCE_MANAGER')"
    )
    @GetMapping(ConstantsUtil.EMPLOYEE_PROFILE)
    @ResponseStatus(HttpStatus.OK)
    EmployeeProfileDto getEmployeeProfile();

    /**
     * Эндпоинт для изменения профиля специалиста / менеджера
     *
     * @param request ДТО с новой информацией которую нужно внести в профиль
     * @return EmployeeProfileFullResponseDto DTO-ответ с полным профилем сотрудника.
     */
    @Operation(
        summary = "EM-EMP/5.7-EP Изменение данных профиля специалиста ск/менеджера",
        description = "Полностью обновляет все данные профиля текущего сотрудника."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Профиль обновлён",
            content = @Content(schema = @Schema(implementation = EmployeeProfileDto.class))),
        @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "404", description = "Сотрудник не найден",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PreAuthorize(
        "hasAnyRole(" +
        "'INSURANCE_SPECIALIST_IC'," +
        "'INSURANCE_SPECIALIST_СC'," +
        "'INSURANCE_CLAIM_SPECIALIST_IC'," +
        "'INSURANCE_CLAIM_SPECIALIST_CC'," +
        "'INSURANCE_MANAGER')"
    )
    @PutMapping(ConstantsUtil.EMPLOYEES)
    EmployeeProfileFullResponseDto updateEmployeeProfile(
        @RequestBody @Valid EmployeeProfileFullUpdateRequestDto request
    );

    /**
     * Эндпоинт для удаления сотрудника по ID
     *
     * @param employeeId уникальный идентификатор сотрудника
     */
    @Operation(
        summary = "Удаление сотрудника (Устаревший метод)",
        description = "Удаляет сотрудника по его ID"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Сотрудник удалён"),
        @ApiResponse(responseCode = "404", description = "Сотрудник не найден",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PreAuthorize("isAuthenticated()")
    @DeleteMapping(ConstantsUtil.EMPLOYEES_USER_ID)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteEmployeeById(@PathVariable UUID employeeId);

    /**
     * Эндпоинт для добавления паспортных данных в профиль сотрудника
     *
     * @param employeeId уникальный идентификатор сотрудника
     * @param request    ДТО с данными, которые нужно внести в профиль.
     * @return PassportResponseDto ДТО с паспортными данными
     */
    @Operation(
        summary = "Добавление паспортных данных сотруднику (Устаревший метод)",
        description = "Добавляет паспортные данные сотруднику по его ID"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Паспорт добавлен",
            content = @Content(schema = @Schema(implementation = PassportResponseDto.class))),
        @ApiResponse(responseCode = "404", description = "Сотрудник не найден",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PreAuthorize("isAuthenticated()")
    @PutMapping(ConstantsUtil.EMPLOYEES_USER_ID + "/passport")
    PassportResponseDto addPassportToEmployee(
        @PathVariable UUID employeeId,
        @RequestBody @Valid PassportRequestDto request
    );

    /**
     * Эндпоинт для добавления адреса в профиль сотрудника.
     *
     * @param employeeId уникальный идентификатор сотрудника
     * @param request    ДТО с данными адреса
     * @return UpdateAddressesForEmployeeResponseDto DTO для вывода информации об успешном изменении
     * адреса
     */
    @Operation(
        summary = "Добавление адресов сотруднику (Устаревший метод)",
        description = "Добавляет адреса сотруднику по его ID"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Адреса добавлены",
            content = @Content(schema = @Schema(implementation = UpdateAddressesForEmployeeResponseDto.class))),
        @ApiResponse(responseCode = "404", description = "Сотрудник не найден",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PreAuthorize("isAuthenticated()")
    @PutMapping(ConstantsUtil.EMPLOYEES_USER_ID + "/employee/addresses")
    UpdateAddressesForEmployeeResponseDto addAddressesToEmployee(
        @PathVariable UUID employeeId,
        @RequestBody @Valid UpdateAddressesForEmployeeRequestDto request
    );

    /**
     * Эндпоинт для изменения паспортных данных сотрудника
     *
     * @param requestDto ДТО с новыми паспортными данными.
     * @return PassportResponseDto ДТО с паспортными данными после внесения изменений
     */
    @Operation(
        summary = "Изменение паспортных данных сотрудника (Устаревший метод)",
        description = """
            Обновляет паспортные данные сотрудника в системе.
            Требует полного набора корректных паспортных данных.
            """
    )

    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Паспортные данные обновлены",
            content = @Content(schema = @Schema(implementation = PassportResponseDto.class))),
        @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "404", description = "Сотрудник не найден",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PreAuthorize("isAuthenticated()")
    @PatchMapping(ConstantsUtil.PASSPORT_UPDATES)
    @ResponseStatus(HttpStatus.OK)
    PassportResponseDto updateEmployeesPassport(
        @Valid @RequestBody PassportUpdateRequestDto requestDto);


    /**
     * Эндпоинт для получения краткой информации о сотруднике страховой компании.
     *
     * @return краткая информация о сотруднике
     */
    @Operation(
        summary = "EM-EMP/5.1.1 — Получение краткой информации о сотруднике страховой компании",
        description = "Получение краткой информации о сотруднике (ФИ, должность, статус)"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Краткая информация о сотруднике получена",
            content = @Content(schema = @Schema(implementation = EmployeeBriefInfoDto.class))),
        @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "404", description = "Сотрудник не найден",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @GetMapping(ConstantsUtil.EMPLOYEE_BRIEF_INFO)
    @ResponseStatus(HttpStatus.OK)
    @PreAuthorize("hasRole('INSURANCE_SPECIALIST_IC')")
    EmployeeBriefInfoDto getEmployeeBriefInfo();
}
