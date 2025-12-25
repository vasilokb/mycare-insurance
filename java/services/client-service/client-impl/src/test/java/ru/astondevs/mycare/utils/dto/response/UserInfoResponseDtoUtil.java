package ru.astondevs.mycare.utils.dto.response;

import java.util.List;
import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.auth.response.ClientInfoResponseDto;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class UserInfoResponseDtoUtil {
    public static ClientInfoResponseDto getValid() {
        return ClientInfoResponseDto.builder()
            .name(ConstUtil.FIRST_NAME)
            .lastName(ConstUtil.LAST_NAME)
            .id(ConstUtil.TEST_CLIENT_ID.toString())
            .roles(List.of(ConstUtil.BASE_ROLE))
            .email(ConstUtil.EMAIL)
            .isVerified(true)
            .build();
    }

}
