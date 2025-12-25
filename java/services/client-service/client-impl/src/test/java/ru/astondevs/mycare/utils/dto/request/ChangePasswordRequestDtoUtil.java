package ru.astondevs.mycare.utils.dto.request;

import java.util.UUID;
import lombok.experimental.UtilityClass;
import org.jetbrains.annotations.NotNull;
import ru.astondevs.mycare.dto.security.request.ChangePasswordRequestDto;

@UtilityClass
public class ChangePasswordRequestDtoUtil {
    public static @NotNull ChangePasswordRequestDto getChangePasswordRequestDto() {
        return ChangePasswordRequestDto.builder()
            .userId(UUID.randomUUID())
            .oldPassword("oldPass")
            .newPassword("newPass!1234")
            .build();
    }
}
