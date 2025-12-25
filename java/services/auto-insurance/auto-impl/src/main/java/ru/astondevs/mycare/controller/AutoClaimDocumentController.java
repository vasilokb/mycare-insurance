package ru.astondevs.mycare.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import ru.astondevs.mycare.starterexceptionhandler.handler.ErrorResponse;

@RequestMapping("/api/v1/auto-service/documents")
@Tag(name = "AutoClaimDocumentController",
    description = "Контроллер для документов, прикрепленных к заявке на страховую выплату")
public interface AutoClaimDocumentController {

    /**
     * Предоставляет информацию о документе, прикрепленном к заявке на получение страховой выплаты,
     * по его идентификатору
     *
     * @param documentId идентификатор документа. return {@link ResponseEntity} с содержимым файла
     */
    @Operation(
        summary = "AuSr 5 - Просмотр документа, прикрепленного пользователем к заявке на выплату",
        description = "Данный эндпоинт предназначен для просмотра содержимого документа, "
                      + "прикрепленного пользователем к заявке на выплату. Эндпоинт предоставляет "
                      + "возможность просмотра содержимого документа по его уникальному идентификатору"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Успешное получение содержимого документа"),
        @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "404", description = "Документ по указанному идентификатору не найден",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))}),
        @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
            content = {@Content(schema = @Schema(implementation = ErrorResponse.class))})
    })
    @GetMapping("/{documentId}")
    @ResponseStatus(HttpStatus.OK)
    ResponseEntity<byte[]> getDocumentById(@PathVariable UUID documentId);
}
