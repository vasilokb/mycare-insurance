package ru.astondevs.mycare.utils.dto.request;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.address.request.UpdateAddressesForIndividualRequestDto;

@UtilityClass
public class UpdateAddressesForIndividualRequestDtoUtil {
    public UpdateAddressesForIndividualRequestDto getValidDto() {
        return UpdateAddressesForIndividualRequestDto.builder()
            .addressPost(AddressRequestDtoUtil.getValidAddress())
            .addressRegistration(AddressRequestDtoUtil.getValidAnotherAddress()).build();
    }
}
