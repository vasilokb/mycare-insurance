package ru.astondevs.mycare.repository.feedback;

import io.r2dbc.spi.Row;
import io.r2dbc.spi.RowMetadata;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.r2dbc.core.DatabaseClient.GenericExecuteSpec;
import org.springframework.r2dbc.core.FetchSpec;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;
import ru.astondevs.mycare.model.entity.Feedback;
import ru.astondevs.mycare.model.enums.FeedbackStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;
import java.util.function.BiFunction;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FeedbackCustomRepositoryImplTest {

  @Mock private DatabaseClient client;
  @Mock private GenericExecuteSpec executeSpec;
  @Mock private FetchSpec<Feedback> fetchSpec;
  @Mock private Row row;
  @Mock private RowMetadata meta;

  @InjectMocks private FeedbackCustomRepositoryImpl repository;

  private UUID feedbackId;
  private Pageable pageable;

  @BeforeEach
  void setUp() {
    feedbackId = UUID.randomUUID();
    pageable = PageRequest.of(0, 5);
  }

  @Test
  void findByFilters_allParams_shouldReturnMappedFeedback() {
    LocalDate dateFrom = LocalDate.of(2025, 1, 1);
    LocalDate dateTo = LocalDate.of(2025, 1, 31);

    when(client.sql(anyString())).thenReturn(executeSpec);
    when(executeSpec.bindValues(anyMap())).thenReturn(executeSpec);

    when(executeSpec.map(ArgumentMatchers.<BiFunction<Row, RowMetadata, Feedback>>any()))
        .thenAnswer(
            invocation -> {
              BiFunction<Row, RowMetadata, Feedback> mapper = invocation.getArgument(0);
              mapper.apply(row, meta);
              return fetchSpec;
            });

    when(fetchSpec.all()).thenReturn(Flux.just(buildFeedback()));

    when(row.get("feedback_id", UUID.class)).thenReturn(feedbackId);
    when(row.get("is_individual", Boolean.class)).thenReturn(true);
    when(row.get("user_id", UUID.class)).thenReturn(UUID.randomUUID());
    when(row.get("short_name", String.class)).thenReturn("short");
    when(row.get("text", String.class)).thenReturn("text");
    when(row.get("rating", String.class)).thenReturn("5");
    when(row.get("start_datetime", LocalDateTime.class)).thenReturn(LocalDateTime.now());
    when(row.get("insurance_specialist_id", UUID.class)).thenReturn(UUID.randomUUID());
    when(row.get("update_datetime", LocalDateTime.class)).thenReturn(LocalDateTime.now());
    when(row.get("ins_response", String.class)).thenReturn("response");
    when(row.get("status", String.class)).thenReturn(FeedbackStatus.NEW.name());

    StepVerifier.create(
            repository.findByFilters(FeedbackStatus.NEW, true, dateFrom, dateTo, pageable))
        .assertNext(
            f -> {
              assert f.getFeedbackId().equals(feedbackId);
              assert f.getStatus() == FeedbackStatus.NEW;
              assert f.getIsIndividual();
              assert f.getShortName().equals("short");
              assert f.getText().equals("text");
              assert f.getRating().equals("5");
              assert f.getInsResponse().equals("response");
            })
        .verifyComplete();

    verify(client)
        .sql(
            argThat(
                (String sql) ->
                    sql.contains("status = :status")
                        && sql.contains("ins_response IS NOT NULL")
                        && sql.contains("start_datetime >= :dateFrom")
                        && sql.contains("start_datetime <= :dateTo")
                        && sql.contains("ORDER BY start_datetime DESC")
                        && sql.contains("LIMIT :limit OFFSET :offset")));

    verify(executeSpec)
        .bindValues(
            argThat(
                (Map<String, Object> params) ->
                    params.get("status").equals(FeedbackStatus.NEW.name())
                        && params.get("limit").equals(pageable.getPageSize())
                        && params.get("offset").equals(pageable.getOffset())
                        && params.get("dateFrom").equals(dateFrom.atStartOfDay())
                        && params.get("dateTo").equals(dateTo.atTime(23, 59, 59))));
  }

  @Test
  void findByFilters_noResults_shouldReturnEmptyFlux() {
    when(client.sql(anyString())).thenReturn(executeSpec);
    when(executeSpec.bindValues(anyMap())).thenReturn(executeSpec);
    when(executeSpec.map(ArgumentMatchers.<BiFunction<Row, RowMetadata, Feedback>>any()))
        .thenReturn(fetchSpec);
    when(fetchSpec.all()).thenReturn(Flux.empty());

    StepVerifier.create(repository.findByFilters(FeedbackStatus.NEW, null, null, null, pageable))
        .verifyComplete();

    verify(client).sql(argThat((String sql) -> sql.contains("LIMIT :limit OFFSET :offset")));
    verify(executeSpec)
        .bindValues(
            argThat(
                (Map<String, Object> params) ->
                    params.get("status").equals(FeedbackStatus.NEW.name())
                        && params.get("limit").equals(pageable.getPageSize())
                        && params.get("offset").equals(pageable.getOffset())));
  }

  @Test
  void findByFilters_dbError_shouldPropagateError() {
    when(client.sql(anyString())).thenReturn(executeSpec);
    when(executeSpec.bindValues(anyMap())).thenReturn(executeSpec);

    when(executeSpec.map(ArgumentMatchers.<BiFunction<Row, RowMetadata, Feedback>>any()))
        .thenReturn(fetchSpec);

    when(fetchSpec.all()).thenReturn(Flux.error(new RuntimeException("DB error")));

    StepVerifier.create(repository.findByFilters(FeedbackStatus.NEW, null, null, null, pageable))
        .expectErrorMatches(
            err -> err instanceof RuntimeException && err.getMessage().equals("DB error"))
        .verify();
  }

  private Feedback buildFeedback() {
    Feedback f = new Feedback();
    f.setFeedbackId(feedbackId);
    f.setStatus(FeedbackStatus.NEW);
    f.setIsIndividual(true);
    f.setShortName("short");
    f.setText("text");
    f.setRating("5");
    f.setInsResponse("response");
    return f;
  }
}
