package ru.astondevs.mycare.utils.dto.response;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.auth.response.MessageClientResponseDto;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class MessageClientResponseDtoUtil {
    public static MessageClientResponseDto getValidRegisterDto() {
        return MessageClientResponseDto.builder()
            .clientId(ConstUtil.TEST_CLIENT_ID)
            .message(ConstUtil.REGISTER_SUCCESS_MESSAGE).build();
    }

    public static MessageClientResponseDto getValidRestoreDto() {
        return MessageClientResponseDto.builder()
            .clientId(ConstUtil.TEST_CLIENT_ID)
            .message(ConstUtil.MESSAGE).build();
    }
}
