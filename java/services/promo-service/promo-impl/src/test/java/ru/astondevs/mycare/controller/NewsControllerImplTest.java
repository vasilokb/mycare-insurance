//package ru.astondevs.mycare.controller;
//
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.ArgumentMatchers.argThat;
//import static org.mockito.ArgumentMatchers.eq;
//import static org.mockito.ArgumentMatchers.isNull;
//import static org.mockito.Mockito.verify;
//import static org.mockito.Mockito.when;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//
//import java.time.LocalDateTime;
//import java.util.Collections;
//import java.util.UUID;
//import org.junit.jupiter.api.DisplayName;
//import org.junit.jupiter.api.Nested;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageImpl;
//import org.springframework.data.domain.PageRequest;
//import org.springframework.data.domain.Pageable;
//import org.springframework.data.domain.Sort;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.MediaType;
//import org.springframework.test.context.ActiveProfiles;
//import org.springframework.test.context.junit.jupiter.SpringExtension;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.web.server.ResponseStatusException;
//import ru.astondevs.mycare.controller.impl.NewsControllerImpl;
//import ru.astondevs.mycare.dto.response.NewsDto;
//import ru.astondevs.mycare.service.NewsService;
//
//@ExtendWith(SpringExtension.class)
//@WebMvcTest(NewsControllerImpl.class)
//@ActiveProfiles("test")
//class NewsControllerImplTest {
//
//    private static final String BASE_URL = "/api/v1/promo-service/news";
//    private static final String NEWS_ID_PATH = "/{newsId}";
//    private static final String INVALID_DATE = "2023-13-01T00:00:00";
//    private static final String INVALID_UUID = "not-a-uuid";
//    private static final String SEARCH_TERM = "Важное";
//    private static final int DEFAULT_PAGE_SIZE = 20;
//    private static final String SORT_FIELD = "publicationDateTime";
//
//    @MockBean
//    private NewsService newsService;
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    private final UUID testNewsId = UUID.randomUUID();
//    private final LocalDateTime testDateTime = LocalDateTime.now();
//    private final NewsDto sampleNews = createSampleNewsDto();
//    private final Pageable defaultPageable = createDefaultPageable();
//
//    private NewsDto createSampleNewsDto() {
//        return new NewsDto(
//            testNewsId,
//            "Test Title",
//            "Test Content",
//            testDateTime,
//            "/testImage.jpeg"
//        );
//    }
//
//    private Pageable createDefaultPageable() {
//        return PageRequest.of(
//            0,
//            DEFAULT_PAGE_SIZE,
//            Sort.by(Sort.Direction.DESC, SORT_FIELD)
//        );
//    }
//
//    private Page<NewsDto> createTestPage(int contentSize) {
//        return new PageImpl<>(
//            Collections.nCopies(contentSize, sampleNews),
//            defaultPageable,
//            contentSize
//        );
//    }
//
//    @Nested
//    @DisplayName("GET /news - Получение списка новостей")
//    class GetAllNewsTests {
//
//        @Test
//        @DisplayName("Должен возвращать страницу с новостями")
//        void shouldReturnPageOfNews() throws Exception {
//            Page<NewsDto> expectedPage = createTestPage(2);
//
//            when(newsService.getAllNews(any(), any(), any(), any(Pageable.class)))
//                .thenReturn(expectedPage);
//
//            mockMvc.perform(get(BASE_URL))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.content.length()").value(2))
//                .andExpect(jsonPath("$.totalElements").value(2));
//        }
//
//        @Test
//        @DisplayName("Должен возвращать пустую страницу, когда новостей нет")
//        void shouldReturnEmptyPageWhenNoNewsExist() throws Exception {
//            when(newsService.getAllNews(any(), any(), any(), any(Pageable.class)))
//                .thenReturn(Page.empty());
//
//            mockMvc.perform(get(BASE_URL))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.content").isEmpty());
//        }
//
//        @Test
//        @DisplayName("Должен фильтровать по части заголовка")
//        void shouldFilterByTitlePart() throws Exception {
//            when(newsService.getAllNews(eq(SEARCH_TERM), isNull(), isNull(), any(Pageable.class)))
//                .thenReturn(createTestPage(1));
//
//            mockMvc.perform(get(BASE_URL)
//                    .param("titlePart", SEARCH_TERM))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.content[0].title").exists());
//        }
//
//        @Test
//        @DisplayName("Должен фильтровать по дате публикации")
//        void shouldFilterByPublicationDate() throws Exception {
//            LocalDateTime testDate = LocalDateTime.of(2023, 10, 15, 0, 0);
//
//            when(newsService.getAllNews(isNull(), isNull(), eq(testDate), any(Pageable.class)))
//                .thenReturn(createTestPage(1));
//
//            mockMvc.perform(get(BASE_URL)
//                    .param("publicationDateTime", testDate.toString()))
//                .andExpect(status().isOk());
//        }
//
//        @Test
//        @DisplayName("Должен сортировать по нескольким полям")
//        void shouldSortByMultipleFields() throws Exception {
//            mockMvc.perform(get(BASE_URL)
//                    .param("sort", "title,asc")
//                    .param("sort", "publicationDateTime,desc"))
//                .andExpect(status().isOk());
//
//            verify(newsService).getAllNews(
//                isNull(), isNull(), isNull(),
//                argThat(p -> p.getSort().getOrderFor("title") != null));
//        }
//
//        @Test
//        @DisplayName("Должен возвращать 400 при некорректном формате даты")
//        void shouldReturnBadRequestForInvalidDate() throws Exception {
//            mockMvc.perform(get(BASE_URL)
//                    .param("publicationDatetime", INVALID_DATE))
//                .andExpect(status().isBadRequest())
//                .andExpect(jsonPath("$.message").exists());
//        }
//
//        @Test
//        @DisplayName("Должен возвращать корректную структуру DTO")
//        void shouldReturnValidDtoStructure() throws Exception {
//            when(newsService.getAllNews(any(), any(), any(), any(Pageable.class)))
//                .thenReturn(createTestPage(1));
//
//            mockMvc.perform(get(BASE_URL))
//                .andExpect(jsonPath("$.content[0].newsId").exists())
//                .andExpect(jsonPath("$.content[0].title").exists())
//                .andExpect(jsonPath("$.content[0].text").exists())
//                .andExpect(jsonPath("$.content[0].publicationDatetime").exists());
//        }
//    }
//
//    @Nested
//    @DisplayName("GET /news/{id} - Получение новости по ID")
//    class GetNewsByIdTests {
//
//        @Test
//        @DisplayName("Должен возвращать новость по ID")
//        void shouldReturnNewsById() throws Exception {
//            when(newsService.getNewsById(testNewsId)).thenReturn(sampleNews);
//
//            mockMvc.perform(get(BASE_URL + NEWS_ID_PATH, testNewsId))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.newsId").value(testNewsId.toString()))
//                .andExpect(jsonPath("$.title").value(sampleNews.title()));
//        }
//
//        @Test
//        @DisplayName("Должен возвращать 404 если новость не найдена")
//        void shouldReturnNotFoundWhenNewsDoesNotExist() throws Exception {
//            UUID nonExistentId = UUID.randomUUID();
//
//            when(newsService.getNewsById(nonExistentId))
//                .thenThrow(new ResponseStatusException(HttpStatus.NOT_FOUND));
//
//            mockMvc.perform(get(BASE_URL + NEWS_ID_PATH, nonExistentId))
//                .andExpect(status().isNotFound());
//        }
//
//        @Test
//        @DisplayName("Должен возвращать 400 при невалидном UUID")
//        void shouldReturnBadRequestForInvalidUuid() throws Exception {
//            mockMvc.perform(get(BASE_URL + NEWS_ID_PATH, INVALID_UUID))
//                .andExpect(status().isBadRequest())
//                .andExpect(jsonPath("$.message").exists());
//        }
//    }
//
//    @Test
//    @DisplayName("Должен возвращать корректные заголовки")
//    void shouldReturnCorrectHeaders() throws Exception {
//        when(newsService.getAllNews(any(), any(), any(), any(Pageable.class)))
//            .thenReturn(createTestPage(1));
//
//        mockMvc.perform(get(BASE_URL))
//            .andExpect(header().string(HttpHeaders.CONTENT_TYPE,
//                MediaType.APPLICATION_JSON_VALUE));
//    }
//}
