package ru.astondevs.mycare.dto.company.response;


import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDateTime;
import lombok.Builder;
import ru.astondevs.mycare.model.enums.ClientStatus;

/**
 * Dto для ответа на запрос просмотра прикрепленных к сотруднику компании клиентов юр. лиц
 *
 * @author Igor Borzenkov
 */
@Builder
public record SimpleCorporateClientResponseDto(
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime createdAt,
    String inn,
    String fullName,
    String representativeName,
    String phone,
    ClientStatus status
) {

}