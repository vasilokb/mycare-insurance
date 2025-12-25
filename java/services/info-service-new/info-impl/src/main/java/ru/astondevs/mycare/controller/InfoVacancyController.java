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
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import ru.astondevs.mycare.dto.request.CreateVacancyDtoRequest;
import ru.astondevs.mycare.dto.request.DeleteVacanciesDtoRequest;
import ru.astondevs.mycare.dto.request.UpdateVacancyRequestDto;
import ru.astondevs.mycare.dto.request.UpdateVacancyStatusRequestDto;
import ru.astondevs.mycare.dto.request.VacancyDeleteDto;
import ru.astondevs.mycare.dto.response.CreateVacancyDtoResponse;
import ru.astondevs.mycare.dto.response.DeleteVacanciesDtoResponse;
import ru.astondevs.mycare.dto.response.DetailedVacancyResponseDto;
import ru.astondevs.mycare.dto.response.UpdateVacancyResponseDto;
import ru.astondevs.mycare.dto.response.VacancyGetResponseDto;
import ru.astondevs.mycare.dto.response.VacancyListGetResponseDto;
import ru.astondevs.mycare.model.enums.VacancyStatus;
import ru.astondevs.mycare.starterexceptionhandler.handler.ErrorResponse;

@RequestMapping("api/v1/info-service-new/vacancies")
@Tag(name = "InfoVacanciesController", description = "Контроллер для управления вакансиями")
@Validated
public interface InfoVacancyController {

    /**
     * InSr - 8 Просмотр вакансий
     *
     * @return List<VacancyGetResponseDto> - список вакансий
     */
    @Operation(
        summary = "InSr - 8 Просмотр вакансий",
        description = "Данный эндпоинт предназначен для отображения активных вакансий."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Успешное получение списка активных вакансий"),
        @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "Вакансии не найдены",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @ResponseStatus(HttpStatus.OK)
    @GetMapping
    List<VacancyGetResponseDto> getVacancies();

    /**
     * создание вакансии
     */
    @Operation(
        summary = "InSr - 23 Создание новой вакансии компании",
        description = "Эндпойнт для создания новой вакансии"
    )
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    CreateVacancyDtoResponse createVacancy(
        @Valid @RequestBody CreateVacancyDtoRequest createVacancyDtoRequest);

    @Operation(
        summary = "InSr - 26 Удаление вакансии компании",
        description = "API предназначено для удаления вакансии компании"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Вакансия успешно удалена."),
        @ApiResponse(responseCode = "400", description = "Некорректный запрос",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "401", description = "Ошибка авторизации",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404",
            description = "Вакансия не найдена",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
    })
    @DeleteMapping("/{vacancyId}")
    @ResponseStatus(HttpStatus.OK)
    VacancyDeleteDto deleteVacancy(@PathVariable @Valid UUID vacancyId);

    /**
     * удаление нескольких вакансий, принимает dto c полем List<UUID>
     */
    @Operation(
        summary = "InSr - 28 Удаление одновременно нескольких вакансий компании",
        description = "Эндпойнт для удаления нескольких вакансии"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Успешное удаление вакансий"),
        @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "Вакансии не найдены",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @DeleteMapping
    @ResponseStatus(HttpStatus.OK)
    DeleteVacanciesDtoResponse deleteVacancies(
        @Valid @RequestBody
        DeleteVacanciesDtoRequest deleteVacanciesDtoRequest);

    @Operation(
        summary = "InSr-25 Изменение вакансии компании",
        description = "API предназначено для изменения вакансии компании"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Вакансия успешно обновлена!"),
        @ApiResponse(responseCode = "400", description =
            "Запрос содержит некорректные данные. Проверьте правильность введенных данных и попробуйте снова.",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "401", description = "Ошибка авторизации",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "403", description = "Доступ запрещен",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404",
            description = "Вакансия не найдена",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
    })
    @PutMapping("/vacancies/{vacancyId}")
    @ResponseStatus(HttpStatus.OK)
    UpdateVacancyResponseDto updateVacancy(@PathVariable UUID vacancyId,
        @RequestBody @Valid UpdateVacancyRequestDto request);

    @Operation(
        summary = "InSr - 27 Управление списком вакансий компании",
        description = "Данный эндпоинт предназначен для отображения отфильтрованного списка вакансий"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Успешное получение отзывов"),
        @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "Отзывы не найдены",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/list")
    VacancyListGetResponseDto getFilteredVacancyList(
        @RequestParam(required = false) VacancyStatus status,
        @RequestParam(required = false) Boolean isUpdated,
        @ParameterObject
        @PageableDefault(
            sort = "createdAt",
            direction = Sort.Direction.DESC) Pageable pageable);

    @Operation(
        summary = "Изменение статуса вакансии",
        description = "API предназначено для изменения статуса вакансии"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Статус вакансии успешно обновлен"),
        @ApiResponse(responseCode = "400", description =
            "Запрос содержит некорректные данные. Проверьте правильность введенных данных и попробуйте снова.",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "401", description = "Ошибка авторизации",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "403", description = "Доступ запрещен",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404",
            description = "Вакансия не найдена",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
    })
    @PatchMapping("/vacancies/{vacancyId}")
    @ResponseStatus(HttpStatus.OK)
    void updateVacancyStatus(@PathVariable UUID vacancyId,
        @RequestBody @Valid UpdateVacancyStatusRequestDto request);

    @Operation(
        summary = "InSr - 24 Просмотр подробной информации о вакансии компании",
        description = "Эндпоинт предназначен для отображения подробной информации о вакансии"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Успешное получение подробной информации о вакансии"),
        @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "Вакансия не найдена",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/{vacancyId}")
    DetailedVacancyResponseDto getDetailedVacancy(
        @PathVariable @Valid UUID vacancyId);
}
