package ru.astondevs.mycare.controller;

import static ru.astondevs.mycare.util.TextConst.CITY_PATTERN;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import ru.astondevs.mycare.dto.request.OfficeCreationRequestDto;
import ru.astondevs.mycare.dto.request.UpdateOfficeDto;
import ru.astondevs.mycare.dto.response.DeleteOfficeResponseDto;
import ru.astondevs.mycare.dto.response.OfficeCreationResponseDto;
import ru.astondevs.mycare.dto.response.OfficeDto;
import ru.astondevs.mycare.dto.response.OfficeInfoResponseDto;
import ru.astondevs.mycare.dto.response.OfficePhotoResponseDto;
import ru.astondevs.mycare.dto.response.UpdateOfficeResponseDto;
import ru.astondevs.mycare.starterexceptionhandler.handler.ErrorResponse;
import ru.astondevs.mycare.validator.annotation.ValidUUID;

@RequestMapping("api/v1/info-service-new")
@Tag(name = "InfoOfficeController", description = "Контроллер для управления информацией об офисах")
@Validated
public interface InfoOfficeController {

    @Operation(
        summary = "InSr - 20 Просмотр списка офисов компании",
        description = "API предназначено для для отображения всех офисов"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Все офисы"),
        @ApiResponse(responseCode = "401", description = "Отказано в доступе",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404",
            description = "Страница не найдена",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),


    })
    @GetMapping("/offices")
    @ResponseStatus(HttpStatus.OK)
    List<OfficeInfoResponseDto> getOffices();

    /**
     * InSr - 17 Создание офиса компании
     *
     * @return ResponseDto со статусом ответа
     */
    @Operation(
        summary = "InSr - 17 Создание офиса компании",
        description = "Данный эндпоинт предназначен для создания нового офиса компании."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Офис успешно создан"),
        @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "503", description = "Сервер не доступен",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @PostMapping("/offices")
    @ResponseStatus(HttpStatus.CREATED)
    OfficeCreationResponseDto createOffice(@Valid @RequestBody OfficeCreationRequestDto requestDto);

    /**
     * Создает список офисов, находящихся в запрашиваемом городе
     *
     * @param cityName DTO, хранящее в себе информацию об офисах в городе
     * @return List со списком офисов, находящихся в одном городе.
     */

    @Operation(
        summary = "InSr - 1 Просмотр офисов компании по городам",
        description = "API предназначено для для отображения офисов, находящихся в одном городе"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "офисы"),
        @ApiResponse(responseCode = "401", description = "Отказано в доступе",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404",
            description = "Страница не найдена",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),

    })
    @GetMapping("/offices/by-city")
    @ResponseStatus(HttpStatus.OK)
    List<OfficeDto> getOfficesByCity(
        @Parameter(
            description =
                "Название города должно содержать только кириллицу, цифры, пробелы и дефисы,"
                + " не начинаться и не заканчиваться ими",
            example = "Москва"
        )
        @RequestParam @Pattern(regexp = CITY_PATTERN) String cityName);


    @Operation(
        summary = "InSr - 18 Изменение описания офисов компании",
        description = "API предназначено изменения описания офисов компании"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Информация об офисе успешно обновлен"),
        @ApiResponse(responseCode = "400", description = "Некорректные данные в запросе",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "401", description = "Ошибка авторизаций",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404",
            description = "Офис не найден",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),


    })
    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    UpdateOfficeResponseDto updateOffice(@PathVariable UUID id,
        @Valid @RequestBody UpdateOfficeDto officeDto);

    /**
     * Предоставляет информацию об офисе по его идентификатору
     *
     * @param officeId идентификатор офиса
     * @return информация об офисе
     */
    @Operation(
        summary = "InSr - 21 Просмотр подробной информации об офисе компании",
        description = "API предназначено для для отображения подробной информации об офисе компании"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Успешное получение информации по офису"),
        @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "401", description = "Отказано в доступе",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "Страница не найдена",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @GetMapping("/offices/{officeId}")
    @ResponseStatus(HttpStatus.OK)
    OfficeInfoResponseDto getOfficeById(@PathVariable UUID officeId);

    @Operation(
        summary = "InSr - 22 Просмотр фотографии офиса компании",
        description = "API предназначено для получения изображения выбранного офиса компании"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Успешное получение информации по офису"),
        @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "401", description = "Отказано в доступе",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "Страница не найдена",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @GetMapping("/offices/{officeId}/photo")
    @ResponseStatus(HttpStatus.OK)
    OfficePhotoResponseDto getOfficePhotoById(@PathVariable UUID officeId);

    @Operation(
        summary = "InSr - 19 Удаление офиса компании",
        description = "API для удаления офиса"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Офис успешно удален."),
        @ApiResponse(responseCode = "400", description = "Некорректный запрос",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "401", description = "Ошибка авторизации",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "Офис не найден",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @DeleteMapping("/offices/{officeId}")
    @ResponseStatus(HttpStatus.OK)
    DeleteOfficeResponseDto deleteOfficeById(@PathVariable @ValidUUID String officeId);
}
