package ru.astondevs.mycare.utils.dto.response;


import java.time.LocalDateTime;
import java.util.UUID;
import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.document.response.DetailedCompanyInfoDocumentDto;

/**
 * @author Ivan Sakharov
 * @since 10/27/2025
 */

@UtilityClass
public class DocumentResponseInfoDtoUtil {

    public static DetailedCompanyInfoDocumentDto getDetailedCompanyInfoDocumentDto() {
        return DetailedCompanyInfoDocumentDto.builder()
            .documentId(UUID.randomUUID())
            .name(UUID.randomUUID().toString())
            .number(UUID.randomUUID().toString())
            .expirationDate(LocalDateTime.now())
            .registrationDate(LocalDateTime.now())
            .build();
    }

}
