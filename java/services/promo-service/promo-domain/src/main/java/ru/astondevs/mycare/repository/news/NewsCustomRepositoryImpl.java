package ru.astondevs.mycare.repository.news;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import ru.astondevs.mycare.model.entity.News;
import ru.astondevs.mycare.model.enums.NewsStatus;

@Repository
@RequiredArgsConstructor
public class NewsCustomRepositoryImpl implements NewsCustomRepository {

  private final DatabaseClient client;

  /**
   * Создает динамический запрос для фильтрации новостей на основе переданных параметров titlePart,
   * textPart и publicationDateTime
   */
  @Override
  public Flux<News> findByFilters(
      String titlePart, String textPart, LocalDateTime publicationDateTime, Pageable pageable) {
    StringBuilder sql = new StringBuilder("SELECT * FROM news WHERE 1=1");
    Map<String, Object> params = new HashMap<>();

    if (titlePart != null && !titlePart.trim().isEmpty()) {
      sql.append(" AND LOWER(title) LIKE :title");
      params.put("title", "%" + titlePart.trim().toLowerCase() + "%");
    }

    if (textPart != null && !textPart.trim().isEmpty()) {
      sql.append(" AND LOWER(text) LIKE :text");
      params.put("text", "%" + textPart.trim().toLowerCase() + "%");
    }

    if (publicationDateTime != null) {
      sql.append(" AND publication_datetime >= :publicationDateTime");
      params.put("publicationDateTime", publicationDateTime);
    }

    sql.append(" ORDER BY publication_datetime DESC");
    sql.append(" LIMIT :limit OFFSET :offset");
    params.put("limit", pageable.getPageSize());
    params.put("offset", pageable.getOffset());

    return client
        .sql(sql.toString())
        .bindValues(params)
        .map(
            (row, meta) -> {
              News news = new News();
              news.setNewsId(row.get("news_id", UUID.class));
              news.setInsuranceSpecialistId(row.get("insurance_specialist_id", UUID.class));
              news.setPublicationDatetime(row.get("publication_datetime", LocalDateTime.class));
              news.setTitle(row.get("title", String.class));
              news.setText(row.get("text", String.class));
              news.setUpdateDatetime(row.get("update_datetime", LocalDateTime.class));
              String statusValue=row.get("status", String.class);
              news.setStatus(NewsStatus.valueOf(statusValue));
              news.setFile(row.get("file", String.class));
              return news;
            })
        .all();
  }
}
