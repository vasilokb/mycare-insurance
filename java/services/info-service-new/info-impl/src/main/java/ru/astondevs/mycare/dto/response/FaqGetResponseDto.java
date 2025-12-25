package ru.astondevs.mycare.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import ru.astondevs.mycare.model.entity.Faq;
import ru.astondevs.mycare.model.enums.FaqTagType;

/**
 * DTO для
 * {@linkplain Faq InSr - 9 Просмотр блока Вопросы и Ответы}
 *
 * @author Zolin Egor
 */
public record FaqGetResponseDto(
        @Schema(description = "Тема faq")
        FaqTagType tag,

        @Schema(description = "Порядковый номер faq")
        Integer faqNumber,

        @Schema(description = "Вопрос")
        String question,

        @Schema(description = "Ответ")
        String answer
){  }
