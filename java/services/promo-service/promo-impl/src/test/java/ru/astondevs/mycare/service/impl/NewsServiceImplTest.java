package ru.astondevs.mycare.service.impl;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.time.LocalDateTime;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;
import ru.astondevs.mycare.dto.request.NewsCreateRequestDto;
import ru.astondevs.mycare.dto.response.NewsDto;
import ru.astondevs.mycare.mapper.NewsMapper;
import ru.astondevs.mycare.model.entity.Moderator;
import ru.astondevs.mycare.model.entity.News;
import ru.astondevs.mycare.model.enums.NewsStatus;
import ru.astondevs.mycare.repository.ModeratorRepository;
import ru.astondevs.mycare.repository.news.NewsRepository;
import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException;
import ru.astondevs.mycare.util.TextConst;

@ExtendWith(MockitoExtension.class)
class NewsServiceImplTest {

    @Mock
    private NewsRepository newsRepository;
    @Mock
    private NewsMapper newsMapper;
    @Mock
    private ModeratorRepository moderatorRepository;

    @InjectMocks
    private NewsServiceImpl newsService;

    private UUID newsId;
    private UUID moderatorId;
    private News newsEntity;
    private NewsDto newsDto;
    private NewsCreateRequestDto createRequest;

    @BeforeEach
    void setUp() {
        newsId = UUID.randomUUID();
        moderatorId = UUID.randomUUID();

        newsEntity = new News();
        newsEntity.setNewsId(newsId);
        newsEntity.setInsuranceSpecialistId(moderatorId);
        newsEntity.setTitle("Test title");
        newsEntity.setText("Test text");
        newsEntity.setPublicationDatetime(LocalDateTime.now());
        newsEntity.setStatus(NewsStatus.PUBLISHED);

        newsDto = NewsDto.builder()
            .newsId(newsId)
            .title("Test title")
            .publicationDatetime(newsEntity.getPublicationDatetime())
            .build();

        createRequest = NewsCreateRequestDto.builder()
            .insuranceSpecialistId(moderatorId)
            .publicationDateTime(LocalDateTime.now())
            .title("New title")
            .text("New text")
            .status(NewsStatus.PUBLISHED)
            .file("file.png")
            .build();
    }

    // ---------- deleteNews ----------

    @Test
    void deleteNews_shouldDelete_whenExists() {
        when(newsRepository.existsById(eq(newsId))).thenReturn(Mono.just(true));
        when(newsRepository.deleteById(any(UUID.class))).thenReturn(Mono.empty());

        StepVerifier.create(newsService.deleteNews(newsId))
            .verifyComplete();

        verify(newsRepository).existsById(eq(newsId));
        verify(newsRepository).deleteById(eq(newsId));
    }

    @Test
    void deleteNews_shouldThrowNotFound_whenNotExists() {
        when(newsRepository.existsById(eq(newsId))).thenReturn(Mono.just(false));

        StepVerifier.create(newsService.deleteNews(newsId))
            .expectErrorSatisfies(ex -> {
                assert ex instanceof NotFoundException;
                assert ex.getMessage().equals(TextConst.NEWS_NOT_FOUND);
            })
            .verify();

        verify(newsRepository).existsById(eq(newsId));
        verify(newsRepository, never()).deleteById(any(UUID.class));
    }

    // ---------- createNews ----------

    @Test
    void createNews_shouldSaveAndReturnResponse_whenModeratorFound() {
        Moderator moderator = new Moderator();
        moderator.setInsuranceSpecialistId(moderatorId);

        when(moderatorRepository.findByInsuranceSpecialistId(eq(moderatorId)))
            .thenReturn(Mono.just(moderator));
        when(newsMapper.toCreateNewsEntity(eq(createRequest))).thenReturn(newsEntity);
        when(newsRepository.save(eq(newsEntity))).thenReturn(Mono.just(newsEntity));

        StepVerifier.create(newsService.createNews(createRequest))
            .assertNext(resp -> {
                assert resp.newsId().equals(newsId);
                assert resp.code().equals(String.valueOf(HttpStatus.CREATED.value()));
                assert resp.status().equals("created");
                assert resp.title().equals("успешно");
            })
            .verifyComplete();

        verify(moderatorRepository).findByInsuranceSpecialistId(eq(moderatorId));
        verify(newsMapper).toCreateNewsEntity(eq(createRequest));
        verify(newsRepository).save(eq(newsEntity));
    }

    @Test
    void createNews_shouldThrowNotFound_whenModeratorMissing() {
        when(moderatorRepository.findByInsuranceSpecialistId(eq(moderatorId)))
            .thenReturn(Mono.empty());

        StepVerifier.create(newsService.createNews(createRequest))
            .expectErrorSatisfies(ex -> {
                assert ex instanceof NotFoundException;
                assert ex.getMessage().equals(TextConst.MODERATOR_NOT_FOUND);
            })
            .verify();

        verify(moderatorRepository).findByInsuranceSpecialistId(eq(moderatorId));
        verifyNoInteractions(newsMapper);
        verifyNoInteractions(newsRepository);
    }

    // ---------- getAllNews ----------

    @Test
    void getAllNews_shouldReturnMappedDtos() {
        Pageable pageable = PageRequest.of(0, 10);

        when(newsRepository.findByFilters(eq("title"), eq("text"), isNull(), eq(pageable)))
            .thenReturn(Flux.just(newsEntity));
        when(newsMapper.toNewsDto(eq(newsEntity))).thenReturn(newsDto);

        StepVerifier.create(newsService.getAllNews("title", "text", null, pageable))
            .expectNext(newsDto)
            .verifyComplete();

        verify(newsRepository).findByFilters(eq("title"), eq("text"), isNull(), eq(pageable));
        verify(newsMapper).toNewsDto(eq(newsEntity));
    }

    // ---------- getNewsById ----------

    @Test
    void getNewsById_shouldReturnDto_whenFound() {
        when(newsRepository.findById(eq(newsId))).thenReturn(Mono.just(newsEntity));
        when(newsMapper.toNewsDto(eq(newsEntity))).thenReturn(newsDto);

        StepVerifier.create(newsService.getNewsById(newsId))
            .expectNext(newsDto)
            .verifyComplete();

        verify(newsRepository).findById(eq(newsId));
        verify(newsMapper).toNewsDto(eq(newsEntity));
    }

    @Test
    void getNewsById_shouldThrowNotFound_whenMissing() {
        when(newsRepository.findById(eq(newsId))).thenReturn(Mono.empty());

        StepVerifier.create(newsService.getNewsById(newsId))
            .expectErrorSatisfies(ex -> {
                assert ex instanceof NotFoundException;
                assert ex.getMessage().equals(TextConst.NEWS_NOT_FOUND);
            })
            .verify();

        verify(newsRepository).findById(eq(newsId));
        verifyNoInteractions(newsMapper);
    }
}
