package ru.astondevs.mycare.utils.dto.request;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.address.request.UpdatePostAddressForIndividualRequestDto;
import ru.astondevs.mycare.dto.address.request.UpdateRegistrationAddressForIndividualRequestDto;

@UtilityClass
public class UpdateAddressForIndividualRequestDtoUtil {
    public UpdateRegistrationAddressForIndividualRequestDto getValidRegistrationDto() {
        return UpdateRegistrationAddressForIndividualRequestDto.builder()
            .addressPost(PostAddressRequestDtoUtil.getValidAddress())
            .updateLivingAddress(false).build();
    }

    public UpdatePostAddressForIndividualRequestDto getValidPostDto() {
        return UpdatePostAddressForIndividualRequestDto.builder()
            .addressPost(PostAddressRequestDtoUtil.getValidAddress())
            .build();
    }
}
