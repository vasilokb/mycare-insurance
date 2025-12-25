package ru.astondevs.mycare.controller;

import jakarta.validation.Valid;
import java.time.LocalDateTime;
import java.util.UUID;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ru.astondevs.mycare.dto.request.NewsCreateRequestDto;
import ru.astondevs.mycare.dto.response.NewsCreateResponseDto;
import ru.astondevs.mycare.dto.response.NewsDto;

@RequestMapping("api/v1/promo-service/news")
public interface NewsController {
  /**
   * Возвращает список всех новостей с фильтрацией, пагинацией и сортировкой по дате публикации (по
   * умолчанию — от новых к старым). Примеры запросов: фильтрация не обязательна Страница 2, 10
   * новостей на странице: /api/v1/promo-service/news?page=1&size=10 Сортировка по возрастанию даты:
   * /api/v1/promo-service/news?sort=publicationDateTime,asc Страница 0, размер 5, сортировка по
   * убыванию: /api/v1/promo-service/news?page=0&size=5&sort=publicationDateTime,desc
   *
   * @param pageable объект пагинации. Если параметры не указаны, применяются значения по умолчанию:
   *     размер страницы = 20, сортировка = publicationDateTime DESC.
   * @return страницу с новостями {@link Page <NewsDto>}.
   */
  @GetMapping
  Flux<NewsDto> getAllNews(
      @RequestParam(required = false) String titlePart,
      @RequestParam(required = false) String textPart,
      @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
          LocalDateTime publicationDatetime,
      @ParameterObject
          @PageableDefault(size = 20, sort = "publicationDatetime", direction = Direction.DESC)
          Pageable pageable);

  @GetMapping("/{newsId}")
  Mono<NewsDto> getNewsById(@PathVariable UUID newsId);

  @DeleteMapping("/{newsId}")
  Mono<ResponseEntity<Void>> deleteNews(@PathVariable @Valid UUID newsId);


  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  Mono<NewsCreateResponseDto> createNews(@RequestBody NewsCreateRequestDto newsCreateRequestDto);
}
