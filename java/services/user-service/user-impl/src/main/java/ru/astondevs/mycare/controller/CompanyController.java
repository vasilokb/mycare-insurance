package ru.astondevs.mycare.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import ru.astondevs.mycare.dto.address.request.UpdateAddressForCompanyRequestDto;
import ru.astondevs.mycare.dto.address.response.UpdateAddressForCompanyResponseDto;
import ru.astondevs.mycare.dto.company.UpdateCompanyRequestDto;
import ru.astondevs.mycare.dto.company.response.CompanyResponseInfoDto;
import ru.astondevs.mycare.starterexceptionhandler.handler.ErrorResponse;

@RequestMapping("api/v1/companies/")
@Tag(name = "CompanyController", description = "Контроллер для работы с компаниями")
public interface CompanyController {

    @Operation(
        summary = "UsSr - 14.2 Изменение данных адреса компании(в профиле ЮЛ)",
        description = "API предназначено для изменения адреса компании"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Данные успешно изменены"),
        @ApiResponse(responseCode = "400", description =
            "Запрос содержит недопустимые данные",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404",
            description = "Компания с предоставленным идентификатором не найдена в базе данных",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),


    })
    @PutMapping("{userId}/address")
    @ResponseStatus(HttpStatus.OK)
    UpdateAddressForCompanyResponseDto updateAddressForCompany(
        @PathVariable UUID userId,
        @RequestBody @Valid UpdateAddressForCompanyRequestDto addressDto);

    @Operation(
        summary = "Изменение данных компании(в профиле ЮЛ)",
        description = "API предназначено для изменения данных компании"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Данные успешно изменены"),
        @ApiResponse(responseCode = "400", description =
            "Запрос содержит недопустимые данные",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404",
            description = "Компания с предоставленным идентификатором не найдена в базе данных",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),


    })
    @PatchMapping("{userId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void updateCompany(@PathVariable UUID userId,
        @RequestBody @Valid UpdateCompanyRequestDto companyDto);

    @Operation(summary = "Получить данные компании по ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Данные компании успешно получены",
            content = @Content(schema = @Schema(implementation = CompanyResponseInfoDto.class))),
        @ApiResponse(responseCode = "400", description = "Некорректные параметры запроса",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "401", description = "Требуется авторизация",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "404", description = "Компания не найдена",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @GetMapping("/{companyId}")
    CompanyResponseInfoDto getCompanyById(
        @Parameter(description = "ID компании", required = true)
        @PathVariable @NotNull UUID companyId);
}
