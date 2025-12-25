package ru.astondevs.mycare.service.impl;

import static ru.astondevs.mycare.util.ExceptionMessage.EXCEPTION_MESSAGE_PATTERN;

import java.text.MessageFormat;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.dto.response.FaqGetResponseDto;
import ru.astondevs.mycare.exception.FaqNotFoundException;
import ru.astondevs.mycare.mapper.FaqMapper;
import ru.astondevs.mycare.model.entity.Faq;
import ru.astondevs.mycare.model.enums.FaqTagType;
import ru.astondevs.mycare.repository.InfoFaqRepository;
import ru.astondevs.mycare.service.InfoFaqService;
import ru.astondevs.mycare.util.ExceptionMessage;

/**
 * Реализация сервиса для {@linkplain Faq}
 *
 * @author Zolin Egor
 */
@Service
@RequiredArgsConstructor
public class InfoFaqServiceImpl implements InfoFaqService {

    private final InfoFaqRepository repository;
    private final FaqMapper mapper;

    /**
     * Получение FAQ по тегу
     *
     * @return список FAQ
     */
    @Override
    public List<FaqGetResponseDto> getFaqsByTag(FaqTagType tag) {
        List<Faq> faqListByTag = tag != null ? repository.findByTag(tag) : repository.findAll();
        if (faqListByTag.isEmpty()) {
            throw new FaqNotFoundException(
                MessageFormat.format(EXCEPTION_MESSAGE_PATTERN, ExceptionMessage.FAQS_NOT_FOUND,
                    tag.name()));
        }
        return faqListByTag
            .stream()
            .map(mapper::toFaqGetResponseDto)
            .toList();
    }
}
