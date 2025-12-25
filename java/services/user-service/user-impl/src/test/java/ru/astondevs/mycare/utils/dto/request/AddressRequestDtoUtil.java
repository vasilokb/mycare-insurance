package ru.astondevs.mycare.utils.dto.request;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.address.request.AddressRequestDto;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class AddressRequestDtoUtil {
    public AddressRequestDto getValidAddress() {
        return AddressRequestDto.builder()
            .city(ConstUtil.ADDRESS_CITY)
            .country(ConstUtil.ADDRESS_COUNT)
            .district(ConstUtil.ADDRESS_DISTRICT)
            .street(ConstUtil.ADDRESS_STREET)
            .house(ConstUtil.ADDRESS_HOUSE)
            .porch(ConstUtil.ADDRESS_PORCH)
            .apartment(ConstUtil.ADDRESS_APARTMENT)
            .build();
    }

    public AddressRequestDto getValidAnotherAddress() {
        return AddressRequestDto.builder()
            .city(ConstUtil.ADDRESS_ANOTHER_CITY)
            .country(ConstUtil.ADDRESS_COUNT)
            .district(ConstUtil.ADDRESS_DISTRICT)
            .street(ConstUtil.ADDRESS_STREET)
            .house(ConstUtil.ADDRESS_HOUSE)
            .porch(ConstUtil.ADDRESS_PORCH)
            .apartment(ConstUtil.ADDRESS_APARTMENT)
            .build();
    }
}
