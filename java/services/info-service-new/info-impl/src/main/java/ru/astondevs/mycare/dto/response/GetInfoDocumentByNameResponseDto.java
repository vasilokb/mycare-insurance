package ru.astondevs.mycare.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * ДТО для вывода documentUrl
 *
 * @author Ruslan Radevich
 */


public record GetInfoDocumentByNameResponseDto(

    @Schema(description = "http://example.com/doc")
    String documentUrl
) {

}
