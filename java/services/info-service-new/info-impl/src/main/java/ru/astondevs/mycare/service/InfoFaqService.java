package ru.astondevs.mycare.service;

import ru.astondevs.mycare.dto.response.FaqGetResponseDto;
import ru.astondevs.mycare.model.enums.FaqTagType;
import ru.astondevs.mycare.model.entity.Faq;

import java.util.List;

/**
 * Реализация сервиса для {@linkplain Faq}
 *
 * @author Zolin Egor
 */
public interface InfoFaqService {

    /**
     * Получение FAQ
     *
     * @return список FAQ
     */
    List<FaqGetResponseDto> getFaqsByTag(FaqTagType tag);
}
