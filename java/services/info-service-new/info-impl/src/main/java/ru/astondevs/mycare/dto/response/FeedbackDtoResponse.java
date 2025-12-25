package ru.astondevs.mycare.dto.response;

import lombok.Builder;

@Builder
public record FeedbackDtoResponse(
  String title
) {
}
