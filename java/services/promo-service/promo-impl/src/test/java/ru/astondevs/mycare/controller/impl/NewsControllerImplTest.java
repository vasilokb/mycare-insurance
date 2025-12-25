package ru.astondevs.mycare.controller.impl;

import static org.mockito.ArgumentMatchers.eq;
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
import org.springframework.http.ResponseEntity;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;
import ru.astondevs.mycare.dto.request.NewsCreateRequestDto;
import ru.astondevs.mycare.dto.response.NewsCreateResponseDto;
import ru.astondevs.mycare.dto.response.NewsDto;
import ru.astondevs.mycare.model.enums.NewsStatus;
import ru.astondevs.mycare.service.NewsService;

@ExtendWith(MockitoExtension.class)
class NewsControllerImplTest {

    @Mock
    private NewsService newsService;

    @InjectMocks
    private NewsControllerImpl controller;

    private UUID newsId;
    private NewsDto newsDto;
    private NewsCreateRequestDto createRequest;
    private NewsCreateResponseDto createResponse;

    @BeforeEach
    void setUp() {
        newsId = UUID.randomUUID();

        newsDto = NewsDto.builder()
            .newsId(newsId)
            .title("Test news")
            .build();

        createRequest = NewsCreateRequestDto.builder()
            .insuranceSpecialistId(UUID.randomUUID())
            .publicationDateTime(LocalDateTime.now())
            .title("New title")
            .text("New text")
            .status(NewsStatus.PUBLISHED)
            .file("file.png")
            .build();

        createResponse = NewsCreateResponseDto.builder()
            .newsId(newsId)
            .code("201")
            .status("created")
            .title("успешно")
            .build();
    }

    @Test
    void getAllNews_shouldReturnFlux() {
        Pageable pageable = PageRequest.of(0, 10);
        LocalDateTime pubDate = LocalDateTime.now().minusDays(1);

        when(newsService.getAllNews(eq("title"), eq("text"), eq(pubDate), eq(pageable)))
            .thenReturn(Flux.just(newsDto));

        StepVerifier.create(controller.getAllNews("title", "text", pubDate, pageable))
            .expectNext(newsDto)
            .verifyComplete();

        verify(newsService).getAllNews(eq("title"), eq("text"), eq(pubDate), eq(pageable));
    }

    @Test
    void getNewsById_shouldReturnMono() {
        when(newsService.getNewsById(eq(newsId))).thenReturn(Mono.just(newsDto));

        StepVerifier.create(controller.getNewsById(newsId))
            .expectNext(newsDto)
            .verifyComplete();

        verify(newsService).getNewsById(eq(newsId));
    }

    @Test
    void deleteNews_shouldReturnNoContentResponse() {
        when(newsService.deleteNews(eq(newsId))).thenReturn(Mono.empty());

        StepVerifier.create(controller.deleteNews(newsId))
            .expectNext(ResponseEntity.noContent().build())
            .verifyComplete();

        verify(newsService).deleteNews(eq(newsId));
    }

    @Test
    void createNews_shouldReturnResponseDto() {
        when(newsService.createNews(eq(createRequest))).thenReturn(Mono.just(createResponse));

        StepVerifier.create(controller.createNews(createRequest))
            .expectNext(createResponse)
            .verifyComplete();

        verify(newsService).createNews(eq(createRequest));
    }
}
