package ru.astondevs.mycare.controller;

import java.time.LocalDate;
import java.util.UUID;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ru.astondevs.mycare.dto.request.CreateFeedBackDtoRequest;
import ru.astondevs.mycare.dto.request.UpdateFeedbackRequestDto;
import ru.astondevs.mycare.dto.response.FeedbackDtoResponse;
import ru.astondevs.mycare.dto.response.FeedbackGetResponseDto;
import ru.astondevs.mycare.model.enums.FeedbackStatus;

@RequestMapping("api/v1/promo-service/feedback")
public interface FeedbackController {

  @PostMapping("/kafka")
  @ResponseStatus(HttpStatus.CREATED)
  Mono<FeedbackDtoResponse> sendFeedback(@RequestBody CreateFeedBackDtoRequest feedbackDto);

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  Mono<UUID> addFeedback(@RequestBody CreateFeedBackDtoRequest feedbackDto);

  @GetMapping("/{status}")
  @ResponseStatus(HttpStatus.OK)
  Flux<FeedbackGetResponseDto> getFeedback(
      @PathVariable FeedbackStatus status,
      @RequestParam(required = false) Boolean hasResponse,
      @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
          LocalDate dateFrom,
      @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
          LocalDate dateTo,
      @ParameterObject @PageableDefault(sort = "updateDatetime", direction = Sort.Direction.DESC)
          Pageable pageable);

  @PatchMapping("/{feedbackId}")
  @ResponseStatus(HttpStatus.OK)
  Mono<Void> updateFeedback(
      @PathVariable UUID feedbackId, @RequestBody UpdateFeedbackRequestDto dto);
}
