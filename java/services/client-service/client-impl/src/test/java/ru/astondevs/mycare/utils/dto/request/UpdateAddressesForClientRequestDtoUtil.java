package ru.astondevs.mycare.utils.dto.request;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.address.request.UpdateAddressesForClientRequestDto;

@UtilityClass
public class UpdateAddressesForClientRequestDtoUtil {
    public static UpdateAddressesForClientRequestDto getValidDto() {
        return UpdateAddressesForClientRequestDto.builder()
            .addressPost(AddressRequestDtoUtil.getValidAddress())
            .addressRegistration(AddressRequestDtoUtil.getValidAnotherAddress()).build();
    }
}
