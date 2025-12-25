package ru.astondevs.mycare.utils.dto.response;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.address.response.AddressResponseDto;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class AddressResponseDtoUtil {
    public AddressResponseDto getValidAddress() {
        return AddressResponseDto.builder()
            .id(ConstUtil.ADDRESS_ID)
            .city(ConstUtil.ADDRESS_CITY)
            .country(ConstUtil.ADDRESS_COUNT)
            .district(ConstUtil.ADDRESS_DISTRICT)
            .street(ConstUtil.ADDRESS_STREET)
            .house(ConstUtil.ADDRESS_HOUSE)
            .porch(ConstUtil.ADDRESS_PORCH)
            .apartment(ConstUtil.ADDRESS_APARTMENT)
            .build();
    }

    public AddressResponseDto getNotValidAddress() {
        return AddressResponseDto.builder()
            .id(ConstUtil.ADDRESS_ID)
            .city(ConstUtil.ADDRESS_CITY)
            .country(ConstUtil.ADDRESS_COUNT)
            .district(ConstUtil.ADDRESS_DISTRICT)
            .build();
    }
}
