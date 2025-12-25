package ru.astondevs.mycare.utils.dto.response;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.address.response.UpdateAddressesForIndividualResponseDto;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class UpdateAddressesForIndividualResponseDtoUtil {
    public UpdateAddressesForIndividualResponseDto getValidDto() {
        return UpdateAddressesForIndividualResponseDto.builder()
            .postAddressId(ConstUtil.ADDRESS_ID)
            .registrationAddressId(ConstUtil.ADDRESS_ID)
            .build();
    }
}
