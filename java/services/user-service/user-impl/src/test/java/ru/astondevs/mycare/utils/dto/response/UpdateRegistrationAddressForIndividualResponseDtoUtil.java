package ru.astondevs.mycare.utils.dto.response;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.address.response.UpdateRegistrationAddressForIndividualResponseDto;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class UpdateRegistrationAddressForIndividualResponseDtoUtil {
    public UpdateRegistrationAddressForIndividualResponseDto getValidDto() {
        return UpdateRegistrationAddressForIndividualResponseDto.builder()
            .addressId(ConstUtil.ADDRESS_ID)
            .userId(ConstUtil.USER_ID)
            .build();
    }
}
