//package ru.astondevs.mycare.service.impl;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.verify;
//import static org.mockito.Mockito.when;
//
//import java.time.LocalDateTime;
//import java.util.List;
//import java.util.Optional;
//import java.util.UUID;
//import org.junit.Assert;
//import org.junit.jupiter.api.DisplayName;
//import org.junit.jupiter.api.Nested;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.Mockito;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageImpl;
//import org.springframework.data.domain.PageRequest;
//import org.springframework.data.domain.Pageable;
//import org.springframework.data.domain.Sort;
//import ru.astondevs.mycare.dto.response.NewsDto;
//import ru.astondevs.mycare.mapper.NewsMapper;
//import ru.astondevs.mycare.model.entity.News;
//import ru.astondevs.mycare.repository.news.NewsRepository;
//import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException;
//import ru.astondevs.mycare.util.ConstUtil;
//import ru.astondevs.mycare.util.TextConst;
//import org.springframework.data.jpa.domain.Specification;
//
//import static org.mockito.ArgumentMatchers.eq;
//import static org.mockito.ArgumentMatchers.notNull;
//
//
//@ExtendWith(MockitoExtension.class)
//class NewsServiceImplTest {
//
//    @Mock
//    private NewsRepository newsRepository;
//
//    @Mock
//    private NewsMapper newsMapper;
//
//    @InjectMocks
//    private NewsServiceImpl newsService;
//
//    private static final UUID TEST_NEWS_ID = UUID.randomUUID();
//    private static final String TEST_TITLE = "Test Title";
//    private static final String TEST_TEXT = "Test Content";
//    private static final String TEST_FILE = "/testImage.jpeg";
//    private static final LocalDateTime TEST_DATE = LocalDateTime.of(2023, 10, 15, 0, 0);
//
//    private final News testNews = createTestNews();
//    private final NewsDto testNewsDto = createTestNewsDto();
//    private final Pageable defaultPageable = PageRequest.of(0, 20,
//        Sort.by("publicationDatetime").descending());
//
//    private News createTestNews() {
//        News news = new News();
//        news.setNews_id(TEST_NEWS_ID);
//        news.setTitle(TEST_TITLE);
//        news.setText(TEST_TEXT);
//        news.setPublicationDatetime(TEST_DATE);
//        news.setFile(TEST_FILE);
//
//        return news;
//    }
//
//    private News createSecondTestNews() {
//        News news = new News();
//        news.setNews_id(UUID.randomUUID());
//        news.setTitle("Другая новость");
//        news.setText("Другой текст");
//        news.setPublicationDatetime(TEST_DATE.plusDays(1));
//
//        return news;
//    }
//
//    private News createThreeTestNews() {
//        News news = new News();
//        news.setNews_id(UUID.randomUUID());
//        news.setTitle("ВАЖНОЕ сообщение");
//        news.setText("Текст");
//        news.setPublicationDatetime(TEST_DATE);
//
//        return news;
//    }
//
//    private NewsDto createTestNewsDto() {
//        return new NewsDto(
//            TEST_NEWS_ID,
//            TEST_TITLE,
//            TEST_TEXT,
//            TEST_DATE,
//            TEST_FILE
//        );
//    }
//
//    @Test
//    void deleteNews_success() {
//        Mockito.when(newsRepository.existsById(ConstUtil.NEWS_TEST_ID)).thenReturn(true);
//        Mockito.doNothing().when(newsRepository).deleteById(ConstUtil.NEWS_TEST_ID);
//
//        newsService.deleteNews(ConstUtil.NEWS_TEST_ID);
//
//        Mockito.verify(newsRepository).deleteById(ConstUtil.NEWS_TEST_ID);
//    }
//
//    @Test
//    void deleteNews_notFound() {
//        Mockito.when(newsRepository.existsById(ConstUtil.NEWS_TEST_ID)).thenReturn(false);
//
//        Assert.assertThrows(NotFoundException.class,
//            () -> newsService.deleteNews(ConstUtil.NEWS_TEST_ID));
//    }
//
//    @Nested
//    @DisplayName("getAllNews - Получение всех новостей")
//    class GetAllNewsTests {
//
//        @Test
//        @DisplayName("Должен возвращать страницу новостей без фильтров")
//        void shouldReturnPageOfNewsWithoutFilters() {
//            Page<News> newsPage = new PageImpl<>(List.of(testNews));
//
//            when(newsRepository.findAll(any(Specification.class), eq(defaultPageable)))
//                .thenReturn(newsPage);
//            when(newsMapper.toNewsDto(testNews)).thenReturn(testNewsDto);
//
//            Page<NewsDto> result = newsService.getAllNews(null, null, null, defaultPageable);
//
//            assertThat(result.getContent())
//                .hasSize(1)
//                .first()
//                .isEqualTo(testNewsDto);
//
//            verify(newsRepository).findAll(any(Specification.class), eq(defaultPageable));
//            verify(newsMapper).toNewsDto(testNews);
//        }
//
//        @Test
//        @DisplayName("Должен фильтровать по части заголовка")
//        void shouldFilterByTitlePart() {
//            String titlePart = "Test";
//            Page<News> filteredPage = new PageImpl<>(List.of(testNews));
//
//            when(newsRepository.findAll((Specification<News>) notNull(), eq(defaultPageable)))
//                .thenReturn(filteredPage);
//            when(newsMapper.toNewsDto(testNews)).thenReturn(testNewsDto);
//
//            Page<NewsDto> result = newsService.getAllNews(titlePart, null, null, defaultPageable);
//
//            assertThat(result.getContent()).hasSize(1);
//            assertThat(result.getContent().get(0)).isEqualTo(testNewsDto);
//
//            verify(newsRepository).findAll((Specification<News>) notNull(), eq(defaultPageable));
//        }
//
//        @Test
//        @DisplayName("Должен фильтровать по части текста")
//        void shouldFilterByTextPart() {
//            String textPart = "Content";
//            Page<News> filteredPage = new PageImpl<>(List.of(testNews));
//
//            when(newsRepository.findAll((Specification<News>) notNull(), eq(defaultPageable)))
//                .thenReturn(filteredPage);
//            when(newsMapper.toNewsDto(testNews)).thenReturn(testNewsDto);
//
//            Page<NewsDto> result = newsService.getAllNews(null, textPart, null, defaultPageable);
//
//            assertThat(result.getContent()).hasSize(1);
//            assertThat(result.getContent().get(0)).isEqualTo(testNewsDto);
//
//            verify(newsRepository).findAll((Specification<News>) notNull(), eq(defaultPageable));
//        }
//
//        @Test
//        @DisplayName("Должен фильтровать по дате публикации")
//        void shouldFilterByPublicationDate() {
//            LocalDateTime testDate = LocalDateTime.of(2023, 10, 15, 0, 0);
//            Page<News> filteredPage = new PageImpl<>(List.of(testNews));
//
//            when(newsRepository.findAll((Specification<News>) notNull(), eq(defaultPageable)))
//                .thenReturn(filteredPage);
//            when(newsMapper.toNewsDto(testNews)).thenReturn(testNewsDto);
//
//            Page<NewsDto> result = newsService.getAllNews(null, null, testDate, defaultPageable);
//
//            assertThat(result.getContent()).hasSize(1);
//            assertThat(result.getContent().get(0)).isEqualTo(testNewsDto);
//
//            verify(newsRepository).findAll((Specification<News>) notNull(), eq(defaultPageable));
//        }
//
//        @Test
//        @DisplayName("Должен возвращать пустую страницу, когда новостей нет")
//        void shouldReturnEmptyPageWhenNoNewsFound() {
//            Page<News> emptyPage = Page.empty();
//
//            when(newsRepository.findAll(any(Specification.class), eq(defaultPageable)))
//                .thenReturn(emptyPage);
//
//            Page<NewsDto> result = newsService.getAllNews(null, null, null, defaultPageable);
//
//            assertThat(result).isEmpty();
//        }
//    }
//
//    @Nested
//    @DisplayName("getNewsById - Получение новости по ID")
//    class GetNewsByIdTests {
//
//        @Test
//        @DisplayName("Должен возвращать новость по ID")
//        void shouldReturnNewsById() {
//            when(newsRepository.findById(TEST_NEWS_ID)).thenReturn(Optional.of(testNews));
//            when(newsMapper.toNewsDto(testNews)).thenReturn(testNewsDto);
//
//            NewsDto result = newsService.getNewsById(TEST_NEWS_ID);
//
//            assertThat(result).isEqualTo(testNewsDto);
//            verify(newsRepository).findById(TEST_NEWS_ID);
//            verify(newsMapper).toNewsDto(testNews);
//        }
//
//        @Test
//        @DisplayName("Должен выбрасывать NotFoundException, когда новость не найдена")
//        void shouldThrowNotFoundExceptionWhenNewsNotFound() {
//            UUID nonExistentId = UUID.randomUUID();
//            when(newsRepository.findById(nonExistentId)).thenReturn(Optional.empty());
//
//            assertThatThrownBy(() -> newsService.getNewsById(nonExistentId))
//                .isInstanceOf(NotFoundException.class)
//                .hasMessage(TextConst.NEWS_NOT_FOUND);
//        }
//    }
//
//    @Nested
//    @DisplayName("getAllNews - Дополнительные тесты")
//    class GetAllNewsAdditionalTests {
//
//        @Test
//        @DisplayName("Должен возвращать все записи при null-параметрах")
//        void shouldReturnAllWhenNullFilters() {
//            List<News> allNews = List.of(
//                createTestNews(),
//                createSecondTestNews()
//            );
//            Page<News> fullPage = new PageImpl<>(allNews);
//
//            when(newsRepository.findAll(any(Specification.class), eq(defaultPageable)))
//                .thenReturn(fullPage);
//
//            when(newsMapper.toNewsDto(any(News.class)))
//                .thenAnswer(inv -> new NewsDto(
//                    inv.getArgument(0, News.class).getNews_id(),
//                    inv.getArgument(0, News.class).getTitle(),
//                    inv.getArgument(0, News.class).getText(),
//                    inv.getArgument(0, News.class).getPublicationDatetime(),
//                    inv.getArgument(0, News.class).getFile()
//                ));
//
//            Page<NewsDto> result = newsService.getAllNews(null, null, null, defaultPageable);
//
//            assertThat(result.getContent())
//                .hasSize(2)
//                .extracting(NewsDto::title)
//                .containsExactlyInAnyOrder(TEST_TITLE, "Другая новость");
//
//            verify(newsRepository).findAll(any(Specification.class), eq(defaultPageable));
//        }
//
//        @Test
//        @DisplayName("Должен точно фильтровать по части заголовка (регистронезависимо)")
//        void shouldFilterByTitleCaseInsensitive() {
//            News importantNews = createThreeTestNews();
//
//            Page<News> filteredPage = new PageImpl<>(List.of(importantNews));
//
//            when(newsRepository.findAll((Specification<News>) notNull(), eq(defaultPageable)))
//                .thenReturn(filteredPage);
//            when(newsMapper.toNewsDto(importantNews))
//                .thenReturn(new NewsDto(
//                    importantNews.getNews_id(),
//                    importantNews.getTitle(),
//                    importantNews.getText(),
//                    importantNews.getPublicationDatetime(),
//                    importantNews.getFile()
//                ));
//
//            Page<NewsDto> result = newsService.getAllNews("важное", null, null, defaultPageable);
//
//            assertThat(result.getContent())
//                .hasSize(1)
//                .extracting(NewsDto::title)
//                .containsExactly("ВАЖНОЕ сообщение");
//
//            verify(newsRepository).findAll((Specification<News>) notNull(), eq(defaultPageable));
//        }
//    }
//}
