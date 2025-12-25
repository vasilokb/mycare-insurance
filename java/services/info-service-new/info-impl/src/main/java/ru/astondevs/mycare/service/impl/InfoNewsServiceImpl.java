package ru.astondevs.mycare.service.impl;

import static ru.astondevs.mycare.util.ExceptionMessage.EXCEPTION_MESSAGE_PATTERN;

import jakarta.persistence.criteria.Predicate;
import java.text.MessageFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.astondevs.mycare.dto.request.DeleteNewsDto;
import ru.astondevs.mycare.dto.request.NewsCreateRequestDto;
import ru.astondevs.mycare.dto.response.NewsCreateResponseDto;
import ru.astondevs.mycare.dto.response.NewsDto;
import ru.astondevs.mycare.exception.ApplicationException;
import ru.astondevs.mycare.exception.ModeratorNotFoundException;
import ru.astondevs.mycare.exception.NewsNotFoundException;
import ru.astondevs.mycare.mapper.NewsMapper;
import ru.astondevs.mycare.model.entity.Moderator;
import ru.astondevs.mycare.model.entity.News;
import ru.astondevs.mycare.model.enums.NewsStatus;
import ru.astondevs.mycare.repository.InfoModeratorRepository;
import ru.astondevs.mycare.repository.InfoNewsRepository;
import ru.astondevs.mycare.service.InfoNewsService;
import ru.astondevs.mycare.util.ExceptionMessage;

@Service
@RequiredArgsConstructor
public class InfoNewsServiceImpl implements InfoNewsService {

  private final InfoNewsRepository infoNewsRepository;

  private final InfoModeratorRepository infoModeratorRepository;

  private final NewsMapper newsMapper;

  private final InfoTokenServiceImpl tokenService;

  /**
   * Получает две последние новости на главной странице
   *
   * @return List DTO двух новостей
   */

  @Transactional
  @Override
  public List<NewsDto> getTwoLatestNews() {
    return newsMapper.toNewsDto(infoNewsRepository.getTwoLatestNews());
  }

  /**
   * Получает все новости на отдельной странице с возможностью фильтрации и пагинации
   *
   * @return Page DTO всех новостей
   */

  @Override
  public Page<NewsDto> getAllNews(
      String titlePart,
      String textPart,
      LocalDateTime publicationDateTime,
      Pageable pageable
  ) {
    Specification<News> spec = buildSpecification(titlePart, textPart, publicationDateTime);
    return infoNewsRepository.findAll(spec, pageable)
        .map(newsMapper::toNewsDto);
  }

  /**
   * Создает динамический запрос для фильтрации новостей на основе переданных параметров titlePart,
   * textPart и publicationDateTime
   *
   * @return Создает спецификацию для JPA Criteria API, которая будет использоваться в запросе к БД.
   */

  private Specification<News> buildSpecification(
      String titlePart,
      String textPart,
      LocalDateTime publicationDateTime
  ) {
    return (root, query, cb) -> {
      List<Predicate> predicates = new ArrayList<>();

      if (titlePart != null && !titlePart.trim().isEmpty()) {
        String trimmedTitle = titlePart.trim();
        String pattern = "%" + trimmedTitle.toLowerCase() + "%";
        predicates.add(cb.like(cb.lower(root.get("title")), pattern));
      }

      if (textPart != null && !textPart.trim().isEmpty()) {
        String trimmedText = textPart.trim();
        String pattern = "%" + trimmedText.toLowerCase() + "%";
        predicates.add(cb.like(cb.lower(root.get("text")), pattern));
      }

      if (publicationDateTime != null) {
        predicates.add(cb.equal(root.get("publicationDateTime"), publicationDateTime));
      }

      return cb.and(predicates.toArray(new Predicate[0]));
    };
  }


  /**
   * Получает новость из списка по ее Id
   *
   * @return новость по newsId
   */
  @Override
  @Transactional(readOnly = true)
  public NewsDto getNewsById(UUID newsId) {
    return infoNewsRepository.findById(newsId)
        .map(newsMapper::toNewsDto)
        .orElseThrow(() -> new NewsNotFoundException(
            MessageFormat.format(EXCEPTION_MESSAGE_PATTERN, ExceptionMessage.NEWS_NOT_FOUND,
                newsId.toString())));
  }

  @Override
  public DeleteNewsDto deleteNews(UUID newsId) {
    if (!infoNewsRepository.existsById(newsId)) {
      throw new NewsNotFoundException(
          MessageFormat.format(EXCEPTION_MESSAGE_PATTERN, ExceptionMessage.NEWS_NOT_FOUND,
              newsId.toString()));
    }
    infoNewsRepository.deleteById(newsId);
    return null;
  }

  @Override
  public void publishDraft(UUID newsId, String token) {
    if (!tokenService.isValid(token)) {
      throw new ApplicationException("Token is not valid");
      // доработать Когда появится токен и проверка
    }
    News news = infoNewsRepository.findById(newsId)
        .orElseThrow(() -> new NewsNotFoundException(
            MessageFormat.format(EXCEPTION_MESSAGE_PATTERN, ExceptionMessage.NEWS_NOT_FOUND,
                newsId.toString())));

    news.setStatus(NewsStatus.PUBLISHED);
    infoNewsRepository.save(news);
  }

  /**
   * Метод для создания новости.
   *
   * @param newsCreateRequestDto Dto для создания новости
   * @return Dto для ответа на запрос создания новости
   */
  @Override
  @Transactional
  public NewsCreateResponseDto createNews(NewsCreateRequestDto newsCreateRequestDto) {
    Moderator moderator = infoModeratorRepository.findByInsuranceSpecialistId(
            newsCreateRequestDto.insuranceSpecialistId())
        .orElseThrow(() -> new ModeratorNotFoundException(
            MessageFormat.format(EXCEPTION_MESSAGE_PATTERN, ExceptionMessage.MODERATOR_NOT_FOUND,
                newsCreateRequestDto.insuranceSpecialistId().toString())));

    News news = newsMapper.toCreateNewsEntity(newsCreateRequestDto);
    news.setModerator(moderator);
    infoNewsRepository.save(news);

    return NewsCreateResponseDto.builder()
        .code(String.valueOf(HttpStatus.CREATED.value()))
        .status("created")
        .title("успешно")
        .build();
  }
}
