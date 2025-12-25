package ru.astondevs.mycare.controller.contract;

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
import ru.astondevs.mycare.dto.company.response.DetailedCompanyInfoResponseDto;
import ru.astondevs.mycare.starterexceptionhandler.model.ErrorResponse;
import ru.astondevs.mycare.util.ApiPath;

/**
 * Контроллер для управления корпоративными клиентами (компаниями).
 * <p>
 * Этот интерфейс предоставляет REST API для операций с компаниями, включая просмотр, обновление
 * данных и адресов. Все методы требуют аутентификации.
 * <p>
 * Основные функции:
 * <ul>
 *     <li>Получение информации о компании</li>
 *     <li>Обновление данных компании и адреса</li>
 *     <li>Просмотр подробной информации для прикрепленных компаний</li>
 * </ul>
 *
 * @author Александр Зуев
 * @since 1.0
 */
@Tag(name = "CompanyController",
    description = "Контроллер для работы с корпоративными клиентами")
@RequestMapping(ApiPath.CLIENT_SERVICE_BASE)
public interface CompanyController {

    /**
     * Обновляет адрес компании.
     * <p>
     * Изменяет адрес для компании по её ID. Устаревший метод из UserService.
     *
     * @param companyId  уникальный идентификатор компании {@link UUID}
     * @param addressDto DTO с новыми данными адреса {@link UpdateAddressForCompanyRequestDto}
     * @return DTO с обновленным адресом {@link UpdateAddressForCompanyResponseDto}
     */
    @Operation(
        summary = "CLSr - 14.2 Изменение данных адреса компании(в профиле ЮЛ) (Устаревший метод из UserService.)",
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
    @PutMapping("{companyId}/address")
    @ResponseStatus(HttpStatus.OK)
    UpdateAddressForCompanyResponseDto updateAddressForCompany(
        @PathVariable @NotNull UUID companyId,
        @RequestBody @Valid UpdateAddressForCompanyRequestDto addressDto);

    /**
     * Обновляет данные компании.
     * <p>
     * Изменяет общие данные компании по её ID. Устаревший метод из UserService.
     *
     * @param companyId уникальный идентификатор компании {@link UUID}
     * @param request   DTO с новыми данными компании {@link UpdateCompanyRequestDto}
     */
    @Operation(
        summary = "CLSr - 14.1 Изменение данных компании(в профиле ЮЛ) (Устаревший метод из UserService.)",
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
    @PatchMapping("{companyId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void updateCompany(
        @PathVariable @NotNull UUID companyId,
        @RequestBody @Valid UpdateCompanyRequestDto request);

    /**
     * Получает данные компании по её ID.
     * <p>
     * Возвращает основную информацию о компании. Устаревший метод из UserService.
     *
     * @param companyId уникальный идентификатор компании {@link UUID}
     * @return DTO с информацией о компании {@link CompanyResponseInfoDto}
     */
    @Operation(summary = "CLSr - 1.2 Просмотр данных компании по ее Id (Устаревший метод из UserService.)")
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

    /**
     * Получает подробную информацию о прикрепленной компании.
     * <p>
     * Возвращает детальную информацию о компании из списка прикрепленных.
     *
     * @param companyId уникальный идентификатор компании {@link UUID}
     * @return DTO с подробной информацией о компании {@link DetailedCompanyInfoResponseDto}
     */
    @Operation(
        summary = "EM-CLS/5.20-EP Просмотр подробной информации по прикрепленному юр. лицу",
        description = """
            API предназначен для получение подробной информации о юр. лице
            из списка прикрепленных ЮЛ.
            """
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Подробная информация успешно получена",
            content =
            @Content(schema = @Schema(implementation = DetailedCompanyInfoResponseDto.class))),
        @ApiResponse(responseCode = "400", description = "Неверный запрос",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "401", description = "Требуется авторизация",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "404", description = "Компания не найдена",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @GetMapping(ApiPath.VIEW_DETAILED_INFORMATION)
    @ResponseStatus(HttpStatus.OK)
    DetailedCompanyInfoResponseDto viewDetailedInformationAboutAttachedCompanyById(
        @Parameter(description = "ID компании", required = true)
        @PathVariable @NotNull UUID companyId);
}
