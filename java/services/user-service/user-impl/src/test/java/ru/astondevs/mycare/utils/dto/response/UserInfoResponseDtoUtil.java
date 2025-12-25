package ru.astondevs.mycare.utils.dto.response;

import java.util.List;
import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.auth.response.UserInfoResponseDto;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class UserInfoResponseDtoUtil {
    public UserInfoResponseDto getValid() {
        return UserInfoResponseDto.builder()
            .name(ConstUtil.FIRST_NAME)
            .lastName(ConstUtil.LAST_NAME)
            .id(ConstUtil.USER_ID.toString())
            .roles(List.of(ConstUtil.BASE_ROLE))
            .email(ConstUtil.LOGIN)
            .isVerified(true)
            .build();
    }

}
