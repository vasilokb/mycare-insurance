package ru.astondevs.mycare.mapper;

import org.mapstruct.Mapper;
import ru.astondevs.mycare.dto.response.FaqGetResponseDto;
import ru.astondevs.mycare.model.entity.Faq;

/**
 * Маппер для преобразования {@linkplain Faq}
 *
 * @author Zolin Egor
 */
@Mapper(componentModel = "spring")
public interface FaqMapper {
    /**
     * Преобразует {@linkplain Faq} в {@linkplain FaqGetResponseDto}
     *
     * @param faq который и содержит все вложенные поля
     * @return Dto для ответа на запрос
     */
    FaqGetResponseDto toFaqGetResponseDto(Faq faq);
}
