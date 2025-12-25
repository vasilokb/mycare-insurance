package ru.astondevs.mycare.utils.dto.request;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.address.request.PostAddressRequestDto;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class PostAddressRequestDtoUtil {
    public PostAddressRequestDto getValidAddress() {
        return PostAddressRequestDto.builder()
            .city(ConstUtil.ADDRESS_CITY)
            .country(ConstUtil.ADDRESS_COUNT)
            .district(ConstUtil.ADDRESS_DISTRICT)
            .region(ConstUtil.ADDRESS_REGION)
            .street(ConstUtil.ADDRESS_STREET)
            .house(ConstUtil.ADDRESS_HOUSE)
            .porch(ConstUtil.ADDRESS_PORCH)
            .apartment(ConstUtil.ADDRESS_APARTMENT)
            .build();
    }
}
