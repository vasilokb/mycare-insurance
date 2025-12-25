package ru.astondevs.mycare.service.impl;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import ru.astondevs.mycare.dto.request.DeleteNewsDto;
import ru.astondevs.mycare.dto.request.NewsCreateRequestDto;
import ru.astondevs.mycare.dto.response.NewsCreateResponseDto;
import ru.astondevs.mycare.dto.response.NewsDto;
import ru.astondevs.mycare.exception.ModeratorNotFoundException;
import ru.astondevs.mycare.exception.NewsNotFoundException;
import ru.astondevs.mycare.mapper.NewsMapper;
import ru.astondevs.mycare.model.entity.Moderator;
import ru.astondevs.mycare.model.entity.News;
import ru.astondevs.mycare.model.enums.NewsStatus;
import ru.astondevs.mycare.repository.InfoModeratorRepository;
import ru.astondevs.mycare.repository.InfoNewsRepository;
import ru.astondevs.mycare.util.ConstUtil;
import ru.astondevs.mycare.util.ExceptionMessage;
import ru.astondevs.mycare.util.dto.request.NewsCreateRequestDtoUtil;
import ru.astondevs.mycare.util.dto.response.NewsCreateResponseDtoUtil;
import ru.astondevs.mycare.util.dto.response.NewsDtoUtil;

@ExtendWith(MockitoExtension.class)
class InfoNewsServiceImplTest {

    public static final NewsDto NEWS_DTO = NewsDtoUtil.getValid();

    @Mock
    private InfoNewsRepository infoNewsRepository;
    @Mock
    private InfoModeratorRepository infoModeratorRepository;
    @Mock
    private NewsMapper newsMapper;
    @Mock
    private InfoTokenServiceImpl tokenService;
    @Mock
    private Root<News> root;
    @Mock
    CriteriaQuery<?> query;
    @Mock
    CriteriaBuilder cb;

    @InjectMocks
    private InfoNewsServiceImpl infoNewsService;

    private UUID newsId;
    private String validToken;
    private String invalidToken;
    private News news;
    private NewsCreateRequestDto newsCreateRequestDto;
    private NewsCreateResponseDto newsCreateResponseDto;

    @BeforeEach
    void setUp() {
        newsId = ConstUtil.NEWS_ID;
        validToken = "token";
        invalidToken = "invalid-token";

        news = new News();
        news.setNewsId(newsId);
        news.setStatus(NewsStatus.DRAFTED);

        newsCreateRequestDto = NewsCreateRequestDtoUtil.getValid();
        newsCreateResponseDto = NewsCreateResponseDtoUtil.getValid();
    }

    @SuppressWarnings("unchecked")
    private Specification<News> spec(String titlePart, String textPart, LocalDateTime dt) {
        var svc = new InfoNewsServiceImpl(null, null, null, null);
        return (Specification<News>) org.springframework.test.util.ReflectionTestUtils
            .invokeMethod(svc, "buildSpecification", titlePart, textPart, dt);
    }

    @Test
    @DisplayName("Пустые/пробельные аргументы → ни одного предиката")
    void blanks_doNotAddPredicates() {

        var s = spec("   ", "\t", null);
        s.toPredicate(root, query, cb);

        verify(cb, never()).lower(any());
        verify(cb, never()).like(any(), anyString());
        verify(cb, never()).equal(any(), any());

        ArgumentCaptor<Predicate[]> cap = ArgumentCaptor.forClass(Predicate[].class);
        verify(cb).and(cap.capture());

        Predicate[] passed = cap.getValue();
        assertThat(passed).isNotNull();
        assertThat(passed.length).isEqualTo(0);
    }

    @Test
    @DisplayName("Должен вернуть 2 последние новости")
    void getTwoLatestNews_ShouldReturnNewsDtos() {
        List<News> newsList = List.of(new News());
        when(infoNewsRepository.getTwoLatestNews()).thenReturn(newsList);
        when(newsMapper.toNewsDto(newsList)).thenReturn(List.of(NEWS_DTO));

        List<NewsDto> result = infoNewsService.getTwoLatestNews();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(NEWS_DTO, result.get(0));
        verify(infoNewsRepository).getTwoLatestNews();
        verify(newsMapper).toNewsDto(newsList);
    }

    @Test
    @DisplayName("Должен вернуть новость по id")
    void getNewsById_ShouldReturnNews() {
        NewsDto expectedDto = new NewsDto(newsId, "Title", "Text", LocalDateTime.now(), "file.txt");
        when(infoNewsRepository.findById(newsId)).thenReturn(Optional.of(news));
        when(newsMapper.toNewsDto(news)).thenReturn(expectedDto);

        NewsDto result = infoNewsService.getNewsById(newsId);

        assertNotNull(result);
        assertEquals(expectedDto, result);
        verify(infoNewsRepository).findById(newsId);
        verify(newsMapper).toNewsDto(news);
    }

    @Test
    @DisplayName("Должен бросить NewsNotFoundException, если новость не найдена")
    void getNewsById_ShouldThrowNotFoundException_WhenNotFound() {
        when(infoNewsRepository.findById(newsId)).thenReturn(Optional.empty());

        assertThrows(NewsNotFoundException.class, () -> infoNewsService.getNewsById(newsId));
        verify(infoNewsRepository).findById(newsId);
    }

    @Test
    @DisplayName("Фильтрация по заголовку и дате")
    void getAllNews_ShouldFilterByTitleAndDate() {
        String titlePart = "today";
        LocalDateTime dateTime = LocalDateTime.now();
        NewsDto dto = new NewsDto(UUID.randomUUID(), "Title", "Text", dateTime, "file.txt");

        when(infoNewsRepository.findAll(any(Specification.class), any(Pageable.class)))
            .thenReturn(new PageImpl<>(List.of(news)));
        when(newsMapper.toNewsDto(news)).thenReturn(dto);

        Page<NewsDto> result = infoNewsService.getAllNews(titlePart, null, dateTime,
            PageRequest.of(0, 10));

        assertEquals(1, result.getContent().size());
        assertEquals(dto, result.getContent().get(0));

        ArgumentCaptor<Specification<News>> captor = ArgumentCaptor.forClass(Specification.class);
        verify(infoNewsRepository).findAll(captor.capture(), any(Pageable.class));
        assertNotNull(captor.getValue());
    }

    @Test
    @DisplayName("Удаление новости — успешное")
    void deleteNews_ShouldDelete_WhenNewsExists() {
        when(infoNewsRepository.existsById(newsId)).thenReturn(true);

        DeleteNewsDto result = infoNewsService.deleteNews(newsId);

        assertNull(result);
        verify(infoNewsRepository).deleteById(newsId);
    }

    @Test
    @DisplayName("Удаление новости — NewsNotFoundException, если новости нет")
    void deleteNews_ShouldThrow_WhenNewsNotFound() {
        when(infoNewsRepository.existsById(newsId)).thenReturn(false);

        NewsNotFoundException ex = assertThrows(NewsNotFoundException.class,
            () -> infoNewsService.deleteNews(newsId));
        assertEquals(ExceptionMessage.NEWS_NOT_FOUND + ": " + newsId, ex.getMessage());
        verify(infoNewsRepository, never()).deleteById(any());
    }

    @Test
    @DisplayName("Публикация новости — успешная")
    void publishDraft_ShouldPublish_WhenValidTokenAndNewsExists() {
        when(tokenService.isValid(validToken)).thenReturn(true);
        when(infoNewsRepository.findById(newsId)).thenReturn(Optional.of(news));

        infoNewsService.publishDraft(newsId, validToken);

        assertEquals(NewsStatus.PUBLISHED, news.getStatus());
        verify(infoNewsRepository).save(news);
    }

    @Test
    @DisplayName("Публикация новости — RuntimeException, если токен невалиден")
    void publishDraft_ShouldThrow_WhenTokenInvalid() {
        when(tokenService.isValid(invalidToken)).thenReturn(false);

        RuntimeException ex = assertThrows(RuntimeException.class,
            () -> infoNewsService.publishDraft(newsId, invalidToken));
        assertEquals("Token is not valid", ex.getMessage());
    }

    @Test
    @DisplayName("Публикация новости — NewsNotFoundException, если новости нет")
    void publishDraft_ShouldThrow_WhenNewsNotFound() {
        when(tokenService.isValid(validToken)).thenReturn(true);
        when(infoNewsRepository.findById(newsId)).thenReturn(Optional.empty());

        NewsNotFoundException ex = assertThrows(NewsNotFoundException.class,
            () -> infoNewsService.publishDraft(newsId, validToken));
        assertEquals(ExceptionMessage.NEWS_NOT_FOUND + ": " + newsId, ex.getMessage());
    }

    @Test
    @DisplayName("Создание новости — успешное")
    void createNews_ShouldCreate_WhenModeratorExists() {
        Moderator moderator = new Moderator();
        moderator.setInsuranceSpecialistId(ConstUtil.INSURANCE_SPECIALIST_ID);
        news.setModerator(moderator);

        when(newsMapper.toCreateNewsEntity(newsCreateRequestDto)).thenReturn(news);
        when(infoModeratorRepository.findByInsuranceSpecialistId(ConstUtil.INSURANCE_SPECIALIST_ID))
            .thenReturn(Optional.of(moderator));
        when(infoNewsRepository.save(news)).thenReturn(news);

        NewsCreateResponseDto actual = infoNewsService.createNews(newsCreateRequestDto);

        assertEquals(newsCreateResponseDto, actual);
        verify(infoNewsRepository).save(news);
        verify(infoModeratorRepository).findByInsuranceSpecialistId(
            ConstUtil.INSURANCE_SPECIALIST_ID);
        verify(newsMapper).toCreateNewsEntity(newsCreateRequestDto);
    }

    @Test
    @DisplayName("Создание новости — ModeratorNotFoundException, если модератора нет")
    void createNews_ShouldThrow_WhenModeratorNotFound() {
        when(infoModeratorRepository.findByInsuranceSpecialistId(ConstUtil.INSURANCE_SPECIALIST_ID))
            .thenReturn(Optional.empty());

        assertThatThrownBy(() -> infoNewsService.createNews(newsCreateRequestDto))
            .isInstanceOf(ModeratorNotFoundException.class)
            .hasMessage(
                ExceptionMessage.MODERATOR_NOT_FOUND + ": " + ConstUtil.INSURANCE_SPECIALIST_ID);

        verify(infoModeratorRepository).findByInsuranceSpecialistId(
            ConstUtil.INSURANCE_SPECIALIST_ID);
        verify(infoNewsRepository, never()).save(any());
        verify(newsMapper, never()).toCreateNewsEntity(any());
    }
}
