package ru.astondevs.mycare.utils.dto.response;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.address.response.UpdateAddressesForClientResponseDto;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class UpdateAddressesForClientResponseDtoUtil {
    public static UpdateAddressesForClientResponseDto getValidDto() {
        return UpdateAddressesForClientResponseDto.builder()
            .postAddressId(ConstUtil.ADDRESS_ID)
            .registrationAddressId(ConstUtil.ADDRESS_ID)
            .build();
    }
}
