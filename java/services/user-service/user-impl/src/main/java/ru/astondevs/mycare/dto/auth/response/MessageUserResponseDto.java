package ru.astondevs.mycare.dto.auth.response;

import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MessageUserResponseDto {
    private UUID userId;
    private String message;
}
