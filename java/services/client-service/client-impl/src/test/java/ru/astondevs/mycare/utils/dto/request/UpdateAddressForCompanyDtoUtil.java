package ru.astondevs.mycare.utils.dto.request;

import java.util.UUID;
import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.address.request.UpdateAddressForCompanyRequestDto;
import ru.astondevs.mycare.dto.address.response.UpdateAddressForCompanyResponseDto;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class UpdateAddressForCompanyDtoUtil {

    public static UpdateAddressForCompanyRequestDto getUpdateAddressDto() {
        return UpdateAddressForCompanyRequestDto.builder()
            .id(ConstUtil.TEST_ADDRESS_ID)
            .country("Belarus")
            .district("Minskaya")
            .city("Minsk")
            .street("Kirova")
            .house("22")
            .porch("2")
            .apartment(22)
            .build();
    }

    public static UpdateAddressForCompanyResponseDto getUpdateAddressResponseDto() {
        return UpdateAddressForCompanyResponseDto.builder()
            .id(ConstUtil.TEST_COMPANY_ID1)
            .message("Данные успешно изменены")
            .build();
    }

    public static UpdateAddressForCompanyRequestDto getInvalidUpdateAddressResponseDto() {
        return new UpdateAddressForCompanyRequestDto(UUID.randomUUID(), "adsdal",
            "", "", "",
            "adsassd", "", 12);
    }
}
