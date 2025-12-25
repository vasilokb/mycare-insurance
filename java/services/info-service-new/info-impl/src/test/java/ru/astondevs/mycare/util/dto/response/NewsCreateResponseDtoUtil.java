package ru.astondevs.mycare.util.dto.response;

import lombok.experimental.UtilityClass;
import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.dto.response.NewsCreateResponseDto;

/**
 * Утилитный класс для создания Dto {@link NewsCreateResponseDto}
 *
 * @author Evgeniy Rusakov
 */
@UtilityClass
public class NewsCreateResponseDtoUtil {

    public NewsCreateResponseDto getValid() {
        return NewsCreateResponseDto.builder()
            .title("успешно")
            .code(String.valueOf(HttpStatus.CREATED.value()))
            .status("created")
            .build();
    }
}
