package ru.astondevs.mycare.util.dto.response;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.response.DocumentResponseDto;
import ru.astondevs.mycare.util.ConstantUtil;

@UtilityClass
public class DocumentResponseDtoUtil {

    public DocumentResponseDto getValid() {
        return DocumentResponseDto.builder()
            .documentName(ConstantUtil.DOCUMENT_NAME)
            .uploadDate(ConstantUtil.DOCUMENT_UPLOAD_DATE)
            .documentUrl(ConstantUtil.DOCUMENT_URL)
            .build();
    }
}
