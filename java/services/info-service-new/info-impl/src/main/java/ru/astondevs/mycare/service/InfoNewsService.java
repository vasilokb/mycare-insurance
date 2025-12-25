package ru.astondevs.mycare.service;

import java.time.LocalDateTime;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ru.astondevs.mycare.dto.request.DeleteNewsDto;
import ru.astondevs.mycare.dto.request.NewsCreateRequestDto;
import ru.astondevs.mycare.dto.response.NewsCreateResponseDto;
import ru.astondevs.mycare.dto.response.NewsDto;

import java.util.List;

/**
 * Реализация сервиса для {@linkplain NewsDto}
 */

public interface InfoNewsService {

    /**
     * Получение двух последних новостей
     *
     * @return список новостей
     */

    List<NewsDto> getTwoLatestNews();

    /**
     * Получение всех новостей с пагинацией
     *
     * @return список всех новостей
     */

    Page<NewsDto> getAllNews(
        String titlePart,
        String textPart,
        LocalDateTime publicationDateTime,
        Pageable pageable);

    /**
     * Получение новости по id
     *
     * @return новость с запрашиваемым newsId
     */

    NewsDto getNewsById(UUID newsId);

    /**
     * Метод для удаление новости по id
     */
    DeleteNewsDto deleteNews(UUID newsId);

    /**
     * Получение новости по id и Токена
     */
    void publishDraft(UUID newsId, String token);

    /**
     * Метод для создания новости.
     *
     * @param newsCreateRequestDto Dto для создания новости
     * @return Dto для ответа на запрос создания новости
     */
    NewsCreateResponseDto createNews(NewsCreateRequestDto newsCreateRequestDto);
}
