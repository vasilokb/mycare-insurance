package ru.astondevs.mycare.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;
import lombok.Builder;


/**
 * DTO для удаления новости
 *
 * @author Ruslan Radevich
 */
@Builder
public record DeleteNewsDto(

    @NotNull(message = "Поле newsId не может быть null")
    @Schema(description = "ID новости",
        example = "a378b139-5ec4-4684-8e0d-93a800aad558")
    UUID newsId
) {

}
