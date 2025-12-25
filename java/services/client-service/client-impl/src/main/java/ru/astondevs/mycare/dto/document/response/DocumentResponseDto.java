package ru.astondevs.mycare.dto.document.response;

import java.util.UUID;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DocumentResponseDto {
    private final UUID id;
    private final String documentType;
    private final String documentName;
}
