package ru.astondevs.mycare.repository.feedback;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import ru.astondevs.mycare.model.entity.Feedback;
import ru.astondevs.mycare.model.enums.FeedbackStatus;

@Slf4j
@Repository
@RequiredArgsConstructor
public class FeedbackCustomRepositoryImpl implements FeedbackCustomRepository {

  private final DatabaseClient client;

  @Override
  public Flux<Feedback> findByFilters(
      FeedbackStatus status,
      Boolean hasResponse,
      LocalDate dateFrom,
      LocalDate dateTo,
      Pageable pageable) {

    StringBuilder sql =
        new StringBuilder("SELECT * FROM feedback WHERE status = :status");

    Map<String, Object> params = new HashMap<>();
    params.put("status", status.name());

    if (hasResponse != null) {
      sql.append(hasResponse ? " AND ins_response IS NOT NULL" : " AND ins_response IS NULL");
    }
    if (dateFrom != null) {
      sql.append(" AND start_datetime >= :dateFrom");
      params.put("dateFrom", dateFrom.atStartOfDay());
    }
    if (dateTo != null) {
      sql.append(" AND start_datetime <= :dateTo");
      params.put("dateTo", dateTo.atTime(23, 59, 59));
    }

    sql.append(" ORDER BY start_datetime DESC");
    sql.append(" LIMIT :limit OFFSET :offset");
    params.put("limit", pageable.getPageSize());
    params.put("offset", pageable.getOffset());

    return client
        .sql(sql.toString())
        .bindValues(params)
        .map(
            (row, meta) -> {
              Feedback f = new Feedback();
              f.setFeedbackId(row.get("feedback_id", UUID.class));
              f.setIsIndividual(row.get("is_individual", Boolean.class));
              f.setUserId(row.get("user_id", UUID.class));
              f.setShortName(row.get("short_name", String.class));
              f.setText(row.get("text", String.class));
              f.setRating(row.get("rating", String.class));
              f.setStartDatetime(row.get("start_datetime", LocalDateTime.class));
              f.setModeratorId(row.get("insurance_specialist_id", UUID.class));
              f.setUpdateDatetime(row.get("update_datetime", LocalDateTime.class));
              f.setInsResponse(row.get("ins_response", String.class));
              String statusValue = row.get("status", String.class);
              f.setStatus(FeedbackStatus.valueOf(statusValue));
              log.debug("Executing query: {} with params: {}", sql, params);
              return f;
            })
        .all();
  }
}
