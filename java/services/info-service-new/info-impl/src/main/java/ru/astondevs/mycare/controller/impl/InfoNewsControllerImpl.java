package ru.astondevs.mycare.controller.impl;

import static net.logstash.logback.argument.StructuredArguments.keyValue;

import java.time.LocalDateTime;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.controller.InfoNewsController;
import ru.astondevs.mycare.dto.request.DeleteNewsDto;
import ru.astondevs.mycare.dto.request.NewsCreateRequestDto;
import ru.astondevs.mycare.dto.response.NewsCreateResponseDto;
import ru.astondevs.mycare.dto.response.NewsDto;
import ru.astondevs.mycare.model.entity.News;
import ru.astondevs.mycare.service.InfoNewsService;

import java.util.List;

/**
 * Контроллер для {@linkplain News управления новостями}
 *
 * @author Valerii Remizov
 */
@RestController
@RequiredArgsConstructor
@Slf4j
public class InfoNewsControllerImpl implements InfoNewsController {

    private final InfoNewsService infoNewsService;

    @Override
    public Page<NewsDto> getAllNews(String titlePart, String textPart,
        LocalDateTime publicationDateTime, Pageable pageable) {
        log.info("запрос на получение всех новостей с сортировкой и пагинацией",
            keyValue("titlePart", titlePart),
            keyValue("textPart", textPart),
            keyValue("publicationDateTime", publicationDateTime),
            keyValue("pageable", pageable));
        return infoNewsService.getAllNews(titlePart, textPart, publicationDateTime, pageable);
    }

    @Override
    public List<NewsDto> getNews() {
        log.info("запрос на получение всех новостей");
        return infoNewsService.getTwoLatestNews();
    }

    @Override
    public NewsDto getNewsById(UUID newsId) {
        log.info("запрос на получение новости по id",
            keyValue("newsId", newsId));
        return infoNewsService.getNewsById(newsId);
    }

    @Override
    public void publishDraft(UUID newsId, String token) {
        log.info("запрос на публикацию черновика",
            keyValue("newsId", newsId),
            keyValue("token", token));
        infoNewsService.publishDraft(newsId, token);
    }

    @Override
    public DeleteNewsDto deleteNewsDto(UUID newsId) {
        log.info("запрос на удаление новости по id",
            keyValue("newsId", newsId));
        return infoNewsService.deleteNews(newsId);
    }

    @Override
    public NewsCreateResponseDto createNews(NewsCreateRequestDto newsCreateRequestDto) {
        log.info("запрос для создания новости",
            keyValue("insuranceSpecialistId",
                newsCreateRequestDto.insuranceSpecialistId().toString()),
            keyValue("publicationDateTime", newsCreateRequestDto.publicationDateTime()),
            keyValue("title", newsCreateRequestDto.title()),
            keyValue("text", newsCreateRequestDto.text()),
            keyValue("updateDatetime", newsCreateRequestDto.updateDatetime()),
            keyValue("status", newsCreateRequestDto.status()),
            keyValue("file", newsCreateRequestDto.file()));
        return infoNewsService.createNews(newsCreateRequestDto);
    }
}
