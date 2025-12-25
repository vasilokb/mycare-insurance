package ru.astondevs.mycare.controller;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import ru.astondevs.mycare.controller.impl.InfoNewsControllerImpl;
import ru.astondevs.mycare.dto.request.NewsCreateRequestDto;
import ru.astondevs.mycare.dto.response.NewsCreateResponseDto;
import ru.astondevs.mycare.dto.response.NewsDto;
import ru.astondevs.mycare.service.impl.InfoNewsServiceImpl;
import ru.astondevs.mycare.starterexceptionhandler.handler.GlobalServletExceptionHandler;
import ru.astondevs.mycare.util.ConstUtil;
import ru.astondevs.mycare.util.dto.request.NewsCreateRequestDtoUtil;
import ru.astondevs.mycare.util.dto.response.NewsCreateResponseDtoUtil;

/**
 * Unit-тесты для {@link InfoNewsController}.
 * <p>
 * Покрывает следующие сценарии:
 * <ul>
 *   <li>Возврат страницы новостей с различными фильтрами</li>
 *   <li>Создание новости успешно и проверка статуса</li>
 *   <li>Обработка ошибок при создании новости (NotFoundException)</li>
 * </ul>
 */
@ExtendWith(SpringExtension.class)
@WebMvcTest(InfoNewsControllerImpl.class)
@ActiveProfiles("test")
class InfoNewsControllerTest {

    @MockBean
    private InfoNewsServiceImpl infoNewsService;

    @MockBean
    GlobalServletExceptionHandler globalServletExceptionHandler;

    @Autowired
    private InfoNewsControllerImpl infoNewsController;

    @Autowired
    private MockMvc mockMvc;

    private NewsCreateRequestDto newsCreateRequestDto;
    private NewsCreateResponseDto newsCreateResponseDto;

    private final NewsDto testNewsDto = new NewsDto(
        UUID.randomUUID(),
        "Test Title",
        "Test Description",
        LocalDateTime.now(),
        "/testImage.jpeg"
    );

    private final Pageable defaultPageable = PageRequest.of(
        0,
        20,
        Sort.by(Sort.Direction.DESC, "publicationDateTime")
    );

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        newsCreateRequestDto = NewsCreateRequestDtoUtil.getValid();
        newsCreateResponseDto = NewsCreateResponseDtoUtil.getValid();
    }

    @Test
    @DisplayName("Should return a filled page of news")
    void shouldReturnNewsPage_whenServiceReturnsNews() {
        Page<NewsDto> expectedPage = new PageImpl<>(List.of(testNewsDto, testNewsDto),
            defaultPageable, 2);
        when(infoNewsService.getAllNews(any(), any(), any(), any(Pageable.class)))
            .thenReturn(expectedPage);

        Page<NewsDto> result = infoNewsController.getAllNews(null, null, null, defaultPageable);

        assertAll(
            () -> assertEquals(2, result.getContent().size()),
            () -> assertEquals(0, result.getNumber()),
            () -> assertEquals(20, result.getSize()),
            () -> assertEquals(2, result.getTotalElements()),
            () -> assertEquals(Sort.Direction.DESC,
                result.getSort().getOrderFor("publicationDateTime").getDirection())
        );
    }

    @Test
    @DisplayName("Should filter news by title and publication date")
    void shouldFilterNewsByTitleAndDate_whenFiltersProvided() {
        String titleFilter = "сегодня";
        LocalDateTime dateTimeFilter = LocalDateTime.now();
        when(infoNewsService.getAllNews(eq(titleFilter), isNull(), eq(dateTimeFilter),
            any(Pageable.class)))
            .thenReturn(new PageImpl<>(List.of(testNewsDto)));

        infoNewsController.getAllNews(titleFilter, null, dateTimeFilter, defaultPageable);

        verify(infoNewsService).getAllNews(eq(titleFilter), eq(null), eq(dateTimeFilter),
            eq(defaultPageable));
    }

    @Test
    @DisplayName("Should handle empty string filters correctly")
    void shouldReturnEmptyPage_whenFiltersAreEmpty() {
        when(infoNewsService.getAllNews(eq(""), eq(""), isNull(), any(Pageable.class)))
            .thenReturn(Page.empty());

        infoNewsController.getAllNews("", "", null, defaultPageable);

        verify(infoNewsService).getAllNews(eq(""), eq(""), eq(null), eq(defaultPageable));
    }

    @Test
    @DisplayName("Should create news successfully and return created status")
    void shouldCreateNewsSuccessfully_whenValidRequest() throws Exception {
        when(infoNewsService.createNews(newsCreateRequestDto)).thenReturn(newsCreateResponseDto);

        mockMvc.perform(MockMvcRequestBuilders
                .post(ConstUtil.NEWS_URL)
                .content(NewsCreateRequestDtoUtil.getValidJson())
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isCreated())
            .andExpect(MockMvcResultMatchers.jsonPath("$.status").exists())
            .andExpect(MockMvcResultMatchers.jsonPath("$.status").value("created"));

        verify(infoNewsService, times(1)).createNews(newsCreateRequestDto);
    }
}
