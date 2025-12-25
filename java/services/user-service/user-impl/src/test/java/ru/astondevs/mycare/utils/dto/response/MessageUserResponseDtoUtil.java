package ru.astondevs.mycare.utils.dto.response;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.auth.response.MessageUserResponseDto;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class MessageUserResponseDtoUtil {
    public MessageUserResponseDto getValidRegisterDto() {
        return MessageUserResponseDto.builder()
            .userId(ConstUtil.USER_ID)
            .message(ConstUtil.REGISTER_SUCCESS_MESSAGE).build();
    }

    public MessageUserResponseDto getValidRestoreDto() {
        return MessageUserResponseDto.builder()
            .userId(ConstUtil.USER_ID)
            .message(ConstUtil.MESSAGE).build();
    }
}
