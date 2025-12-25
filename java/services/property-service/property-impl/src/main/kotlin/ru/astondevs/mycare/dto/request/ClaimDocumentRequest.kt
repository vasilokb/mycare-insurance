package ru.astondevs.mycare.dto.request

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import ru.astondevs.mycare.model.enums.DocumentType

/**
 * Вложенная форма для заявки для получения страховой выплаты по страховке дома или квартиры
 * Страница документации: PrSr 3 - Отправить заявление на получение страховой выплаты (Дом и Квартира)
 *
 * @author Pavel Zhykhar
 */

data class ClaimDocumentRequest (
    @Schema(description = "Тип документа")
    @field:NotNull(message = "Поле documentType не может быть пустым")
    val documentType: DocumentType? = null,

    @Schema(description = "Имя документа")
    @field:NotBlank(message = "Имя документа не может быть пустым")
    val documentName: String? = null,

    @Schema(description = "URL документа")
    @field:NotBlank(message = "Поле documentUrl не может быть пустым")
    val documentUrl: String? = null
)
