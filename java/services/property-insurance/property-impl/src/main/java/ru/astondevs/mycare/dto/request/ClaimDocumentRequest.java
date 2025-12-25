package ru.astondevs.mycare.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.model.enums.DocumentType;

/**
 * Вложенная форма для заявки для получения страховой выплаты по страховке дома или квартиры
 * Страница документации: PrSr 3 - Отправить заявление на получение страховой выплаты (Дом и Квартира)
 *
 * @author Pavel Zhykhar
 */
@Getter
@Setter
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class ClaimDocumentRequest {

    @NotNull(message = "Поле documentType не может быть пустым")
    @Schema(description = "Тип документа")
    private DocumentType documentType;

    @NotBlank(message = "Имя документа не может быть пустым")
    @Schema(description = "Имя документа")
    private String documentName;

    @NotBlank(message = "Поле documentUrl не может быть пустым")
    @Schema(description = "URL документа")
    private String documentUrl;
}
