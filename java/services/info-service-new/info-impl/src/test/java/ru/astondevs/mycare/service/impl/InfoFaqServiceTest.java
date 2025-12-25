package ru.astondevs.mycare.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.dto.response.FaqGetResponseDto;
import ru.astondevs.mycare.exception.FaqNotFoundException;
import ru.astondevs.mycare.mapper.FaqMapper;
import ru.astondevs.mycare.model.entity.Faq;
import ru.astondevs.mycare.model.enums.FaqTagType;
import ru.astondevs.mycare.repository.InfoFaqRepository;
import ru.astondevs.mycare.util.ExceptionMessage;

@ExtendWith(MockitoExtension.class)
class InfoFaqServiceTest {

    @Mock
    private InfoFaqRepository infoFaqRepository;

    @Mock
    private FaqMapper faqMapper;

    @InjectMocks
    private InfoFaqServiceImpl infoFaqService;

    @Test
    @DisplayName("Возвращает список FAQ, если найдены записи")
    void getFaqsByTag_ShouldReturnList_WhenFaqFound() {
        Faq faq = new Faq();
        FaqGetResponseDto expectedResponse = new FaqGetResponseDto(
            null,
            1,
            "Вопрос тестовый",
            "Ответ тестовый"
        );

        when(infoFaqRepository.findAll()).thenReturn(Collections.singletonList(faq));
        when(faqMapper.toFaqGetResponseDto(faq)).thenReturn(expectedResponse);

        List<FaqGetResponseDto> result = infoFaqService.getFaqsByTag(null);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(expectedResponse, result.get(0));
        verify(infoFaqRepository).findAll();
        verify(faqMapper).toFaqGetResponseDto(faq);
    }

    @Test
    @DisplayName("Выбрасывает FaqNotFoundException, если FAQ отсутствуют")
    void getFaqsByTag_ShouldThrowNotFoundException_WhenFaqNotFound() {
        FaqNotFoundException exception = assertThrows(FaqNotFoundException.class,
            () -> infoFaqService.getFaqsByTag(FaqTagType.PROPERTY));

        assertEquals(ExceptionMessage.FAQS_NOT_FOUND + ": PROPERTY", exception.getMessage());
    }
}
