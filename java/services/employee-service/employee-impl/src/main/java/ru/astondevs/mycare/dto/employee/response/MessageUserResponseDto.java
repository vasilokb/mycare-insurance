package ru.astondevs.mycare.dto.employee.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Ответ с сообщением для сотрудника")
public class MessageUserResponseDto {

    @Schema(description = "Идентификатор сотрудника", example = "550e8400-e29b-41d4-a716-446655440000")
    private UUID employeeId;

    @Schema(description = "Текст сообщения", example = "Ваш профиль успешно обновлён")
    private String message;
}
