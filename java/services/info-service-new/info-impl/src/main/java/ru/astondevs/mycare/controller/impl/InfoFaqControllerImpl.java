package ru.astondevs.mycare.controller.impl;

import static net.logstash.logback.argument.StructuredArguments.keyValue;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.controller.InfoFaqController;
import ru.astondevs.mycare.dto.response.FaqGetResponseDto;
import ru.astondevs.mycare.model.entity.Faq;
import ru.astondevs.mycare.model.enums.FaqTagType;
import ru.astondevs.mycare.service.InfoFaqService;

import java.util.List;

/**
 * Контроллер для {@linkplain Faq управления вакансиями}
 *
 * @author Zolin Egor
 */
@RestController
@RequiredArgsConstructor
@Slf4j
public class InfoFaqControllerImpl implements InfoFaqController {

    private final InfoFaqService infoFaqService;

    @Override
    public List<FaqGetResponseDto> getFaqs(FaqTagType tag) {
        log.info("запрос для получения faq по тегу",
            keyValue("tag", tag));
        return infoFaqService.getFaqsByTag(tag);
    }
}
