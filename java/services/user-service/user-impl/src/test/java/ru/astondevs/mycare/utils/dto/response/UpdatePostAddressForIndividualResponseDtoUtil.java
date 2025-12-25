package ru.astondevs.mycare.utils.dto.response;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.address.response.UpdateAddressesForIndividualResponseDto;
import ru.astondevs.mycare.dto.address.response.UpdatePostAddressForIndividualResponseDto;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class UpdatePostAddressForIndividualResponseDtoUtil {
    public UpdatePostAddressForIndividualResponseDto getValidDto() {
        return UpdatePostAddressForIndividualResponseDto.builder()
            .addressId(ConstUtil.ADDRESS_ID)
            .userId(ConstUtil.USER_ID)
            .build();
    }
}
