package ru.astondevs.mycare.service.impl;

import java.time.LocalDateTime;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ru.astondevs.mycare.dto.request.NewsCreateRequestDto;
import ru.astondevs.mycare.dto.response.NewsCreateResponseDto;
import ru.astondevs.mycare.dto.response.NewsDto;
import ru.astondevs.mycare.mapper.NewsMapper;
import ru.astondevs.mycare.model.entity.News;
import ru.astondevs.mycare.repository.ModeratorRepository;
import ru.astondevs.mycare.repository.news.NewsRepository;
import ru.astondevs.mycare.service.NewsService;
import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException;
import ru.astondevs.mycare.util.TextConst;

@Service
@RequiredArgsConstructor
public class NewsServiceImpl implements NewsService {

  private final NewsRepository newsRepository;
  private final NewsMapper newsMapper;
  private final ModeratorRepository moderatorRepository;

  @Override
  public Mono<Void> deleteNews(UUID newsId) {
    return newsRepository
        .existsById(newsId)
        .flatMap(
            exists -> {
              if (!exists) {
                return Mono.error(new NotFoundException(TextConst.NEWS_NOT_FOUND));
              }
              return newsRepository.deleteById(newsId);
            });
  }

  @Override
  public Mono<NewsCreateResponseDto> createNews(NewsCreateRequestDto newsCreateRequestDto) {
    return moderatorRepository
        .findByInsuranceSpecialistId(newsCreateRequestDto.insuranceSpecialistId())
        .switchIfEmpty(Mono.error(new NotFoundException(TextConst.MODERATOR_NOT_FOUND)))
        .flatMap(
            moderator -> {
              News news = newsMapper.toCreateNewsEntity(newsCreateRequestDto);
              news.setInsuranceSpecialistId(moderator.getInsuranceSpecialistId());
              return newsRepository.save(news);
            })
        .map(
            savedNews ->
                NewsCreateResponseDto.builder()
                    .newsId(savedNews.getNewsId())
                    .code(String.valueOf(HttpStatus.CREATED.value()))
                    .status("created")
                    .title("успешно")
                    .build());
  }

  @Override
  public Flux<NewsDto> getAllNews(
      String titlePart, String textPart, LocalDateTime publicationDateTime, Pageable pageable) {
    return newsRepository
        .findByFilters(titlePart, textPart, publicationDateTime, pageable)
        .map(newsMapper::toNewsDto);
  }

  @Override
  public Mono<NewsDto> getNewsById(UUID newsId) {
    return newsRepository
        .findById(newsId)
        .switchIfEmpty(Mono.error(new NotFoundException(TextConst.NEWS_NOT_FOUND)))
        .map(newsMapper::toNewsDto);
  }
}
