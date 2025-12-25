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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import ru.astondevs.mycare.dto.response.FaqGetResponseDto;
import ru.astondevs.mycare.model.enums.FaqTagType;
import ru.astondevs.mycare.starterexceptionhandler.handler.ErrorResponse;

@RequestMapping("api/v1/info-service-new/faqs")
@Tag(name = "InfoFaqsController", description = "Контроллер для управления faq")
@Validated
public interface InfoFaqController {
    /**
     * InSr - 9 Просмотр блока Вопросы и Ответы
     *
     * @return List<FaqGetResponseDto> - список faq
     */
    @Operation(
        summary = "InSr - 9 Просмотр блока Вопросы и Ответы",
        description = "Данный эндпоинт предназначен для отображения блока Вопросы и Ответы," +
                      "на странице общей информации о полисе ДМС, Имущество, Путешествие и Риски."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Успешное получение блока Вопросы и Ответы"),
        @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "Вопросы и ответы по данной теме не найдены",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @ResponseStatus(HttpStatus.OK)
    @GetMapping
    List<FaqGetResponseDto> getFaqs(@RequestParam(required = false) FaqTagType tag);
}
