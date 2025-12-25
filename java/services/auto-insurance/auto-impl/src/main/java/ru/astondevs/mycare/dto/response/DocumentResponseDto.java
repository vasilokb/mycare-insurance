package ru.astondevs.mycare.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;
import lombok.Builder;

/**
 * Dto для передачи информации о документе, прикрепленном к заявлению на получение страховой
 * выплаты
 *
 * @author Mikhail Snikhovskii
 */
@Builder
public record DocumentResponseDto(
    @Schema(description = "Название документа", example = "damage_photo.jpg")
    String documentName,

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
    @Schema(description = "Дата и время загрузки документа", type = "string", example = "11-12-2024 12:27:44")
    LocalDateTime uploadDate,

    @Schema(description = "Ссылка на размещенный документ", example = "https://example.com/documents/damage_photo.jpg")
    String documentUrl
) {

}
