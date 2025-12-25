package ru.astondevs.mycare.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import ru.astondevs.mycare.dto.response.CityResponseDto;
import ru.astondevs.mycare.starterexceptionhandler.handler.ErrorResponse;

@RequestMapping("api/v1/info-service-new/cities")
@Tag(name = "InfoCityController", description = "Контроллер для управления информацией о городах")
@Validated
public interface InfoCityController {
    @Operation(
        summary = "InSr - 2 Получение списка городов",
        description = "API предназначено для получения списка городов"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Все города"),
        @ApiResponse(responseCode = "401", description = "Отказано в доступе",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404",
            description = "Не найдено",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
    })
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    List<CityResponseDto> getAllCities();
}
