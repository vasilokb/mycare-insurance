package ru.astondevs.mycare.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

@Builder
public record OfficePhotoResponseDto(

    @Schema(description = "URL для фото офиса")
    String photoUrl
) {

}
