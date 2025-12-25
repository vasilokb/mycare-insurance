package ru.astondevs.mycare.service;

import java.time.LocalDateTime;
import java.util.UUID;
import org.springframework.data.domain.Pageable;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ru.astondevs.mycare.dto.request.NewsCreateRequestDto;
import ru.astondevs.mycare.dto.response.NewsCreateResponseDto;
import ru.astondevs.mycare.dto.response.NewsDto;

/**
 * Сервис для работы с {@linkplain ru.astondevs.mycare.model.entity.News} новостями *
 */
public interface NewsService {

    /**
     * Получает все новости на отдельной странице с возможностью фильтрации и пагинации
     *
     * @return Page DTO всех новостей
     * Метод для удаления новости по ее id
     */
    Flux<NewsDto> getAllNews(
        String titlePart,
        String textPart,
        LocalDateTime publicationDatetime,
        Pageable pageable);

    /**
     * Получение новости по id
     *
     * @return новость с запрашиваемым newsId
     */
    Mono<NewsDto> getNewsById(UUID newsId);


    /**
     * Метод для удаления новости по ее id
     */
    Mono<Void> deleteNews(UUID newsId);

    /**
     * Метод для создания новости.
     *
     * @param newsCreateRequestDto Dto для создания новости
     * @return Dto для ответа на запрос создания новости
     */
    Mono<NewsCreateResponseDto> createNews(NewsCreateRequestDto newsCreateRequestDto);
}
