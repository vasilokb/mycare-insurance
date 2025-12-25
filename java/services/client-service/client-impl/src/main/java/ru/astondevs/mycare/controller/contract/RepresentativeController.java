package ru.astondevs.mycare.controller.contract;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import ru.astondevs.mycare.dto.company.response.SimpleCorporateClientResponseDto;
import ru.astondevs.mycare.dto.companyemployee.response.CorporateClientResponseDto;
import ru.astondevs.mycare.dto.representative.response.ClientsIdResponseDto;
import ru.astondevs.mycare.dto.representative.response.CompaniesIdResponseDto;
import ru.astondevs.mycare.dto.representative.response.RepresentativeUnattachedCompaniesResponseDto;
import ru.astondevs.mycare.model.entity.Passport;
import ru.astondevs.mycare.starterexceptionhandler.handler.ErrorResponse;
import ru.astondevs.mycare.util.ApiPath;

/**
 * Контроллер для управления прикрепленными юридическими лицами (компаниями) к представителям.
 * <p>
 * Этот интерфейс предоставляет REST API для операций с прикрепленными компаниями, включая просмотр
 * доступных, прикрепление и открепление. Все методы требуют роли INSURANCE_SPECIALIST_CC.
 * <p>
 * Основные функции:
 * <ul>
 *     <li>Просмотр доступных и прикрепленных компаний</li>
 *     <li>Прикрепление/открепление компаний к специалисту</li>
 * </ul>
 *
 * @author Александр Зуев
 * @since 1.0
 */
@Tag(name = "RepresentativeController", description = "Контроллер для работы с прикрепленными юридическими лицами")
@RequestMapping(ApiPath.REPRESENTATIVE_PATH)
public interface RepresentativeController {

    /**
     * Получает список компаний, доступных для прикрепления.
     * <p>
     * Возвращает компании, которые не прикреплены к текущему специалисту и доступны для выбора.
     * Требует роли INSURANCE_SPECIALIST_CC.
     *
     * @return список DTO доступных компаний {@link RepresentativeUnattachedCompaniesResponseDto}
     */
    @Operation(
        summary = "EM-CLS/5.23-EP Просмотр списка юр. лиц доступных для прикрепления",
        description = """
            Данный эндпоинт описывает процесс просмотра списка клиентов доступных для прикрепления,
            сотрудником страховой компании по работе с юр. лицами.
            """
    )
    @PreAuthorize("hasRole('INSURANCE_SPECIALIST_CC')")
    @GetMapping(ApiPath.AVAILABLE_COMPANIES_CC)
    @ResponseStatus(HttpStatus.OK)
    List<RepresentativeUnattachedCompaniesResponseDto> getUnattachedCompanies();

    /**
     * Открепляет компании от специалиста.
     * <p>
     * Удаляет связь между специалистом и выбранными компаниями. Компании остаются доступными для
     * повторного прикрепления. Требует роли INSURANCE_SPECIALIST_CC.
     *
     * @param companiesIds DTO с ID компаний для открепления {@link CompaniesIdResponseDto}
     * @return DTO с результатом открепления {@link CompaniesIdResponseDto}
     */
    @Operation(summary = "EM-CLS/5.22.2-EP Удаление юр. лица из списка прикрепленных юр. лиц",
        description = """
                Данный эндпоинт реализует запрос к Client Service для удаления связи между специалистом
                страховой компании и выбранным (возможен множественный выбор) юр. лицом. Юр. лицо
                исключается из списка прикрепленных, оставаясь доступным для повторного прикрепления в
                будущем.
            """)
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Компании успешно откреплены", content = {
            @Content(schema = @Schema(implementation = Passport.class))}),
        @ApiResponse(responseCode = "400", description = "Неверный запрос", content = {
            @Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "401", description = "Требуется авторизация", content = {
            @Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "Ресурс не найден", content = {
            @Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера", content = {
            @Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @PreAuthorize("hasRole('INSURANCE_SPECIALIST_CC')")
    @PatchMapping(ApiPath.DETACH_COMPANIES)
    @ResponseStatus(HttpStatus.OK)
    CompaniesIdResponseDto detachCompaniesByInsuranceSpecialistCc(
        @RequestBody CompaniesIdResponseDto companiesIds);

    /**
     * Получает список прикрепленных компаний для текущего сотрудника.
     * <p>
     * Возвращает компании, прикрепленные к специалисту. Требует роли INSURANCE_SPECIALIST_CC.
     *
     * @return список DTO прикрепленных компаний {@link SimpleCorporateClientResponseDto}
     */
    @Operation(
        summary = "EM-CLS/5.19-EP Просмотр списка прикрепленных юр. лиц",
        description = """
            Данный эндпоинт описывает процесс просмотра списка прикрепленных клиентов сотрудником
            страховой компании по работе с юр. лицами.
            """
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Успешный ответ со списком прикрепленных юр. лиц"),
        @ApiResponse(responseCode = "204", description = "У сотрудника нет закрепленных клиентов юр. лиц",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "400", description = "Запрос содержит некорректные данные.",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "401", description = "Пользователь не авторизован.",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "Пользователь не найден.",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @PreAuthorize("hasRole('INSURANCE_SPECIALIST_CC')")
    @GetMapping(ApiPath.INSURANCE_SPECIALIST_CC)
    @ResponseStatus(HttpStatus.OK)
    List<CorporateClientResponseDto> getClientsForCurrentEmployee();

    /**
     * Прикрепляет компании к специалисту.
     * <p>
     * Добавляет связь между специалистом и выбранными компаниями. Компании исключаются из списка
     * доступных. Требует роли INSURANCE_SPECIALIST_CC.
     *
     * @param companiesIds DTO с ID компаний для прикрепления {@link CompaniesIdResponseDto}
     * @return DTO с результатом прикрепления {@link CompaniesIdResponseDto}
     */
    @Operation(
        summary = "EM-CLS/5.22.1-EP Добавление юр. лица в список прикрепленных юр. лиц",
        description = """
            Данный эндпоинт реализует запрос к Client Service для добавления связи между
            специалистом страховой компании и выбранным (возможен множественный выбор) юр. лицом.
            Юр. лицо включается в список прикрепленных клиентов и исключается из списка доступных
            для добавления клиентов.
            """
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Компании успешно прикреплены",
            content = @Content(schema = @Schema(implementation = ClientsIdResponseDto.class))),
        @ApiResponse(responseCode = "400", description = "Неверный запрос",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "401", description = "Требуется авторизация",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "409", description = "Конфликт: некоторые компании уже прикреплены",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PreAuthorize("hasRole('INSURANCE_SPECIALIST_CC')")
    @PatchMapping(ApiPath.ATTACH_COMPANIES)
    @ResponseStatus(HttpStatus.OK)
    CompaniesIdResponseDto attachCompanies(
        @RequestBody CompaniesIdResponseDto companiesIds
    );
}
