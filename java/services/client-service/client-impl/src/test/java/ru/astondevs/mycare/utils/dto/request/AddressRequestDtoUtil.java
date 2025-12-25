package ru.astondevs.mycare.utils.dto.request;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.address.request.AddressRequestDto;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class AddressRequestDtoUtil {
    public static AddressRequestDto getValidAddress() {
        return AddressRequestDto.builder()
            .city(ConstUtil.ADDRESS_CITY)
            .region(ConstUtil.ADDRESS_REGION)
            .country(ConstUtil.ADDRESS_COUNT)
            .district(ConstUtil.ADDRESS_DISTRICT)
            .street(ConstUtil.ADDRESS_STREET)
            .house(ConstUtil.ADDRESS_HOUSE)
            .buildingNumber(ConstUtil.ADDRESS_BUILDING_NUMBER)
            .porch(ConstUtil.ADDRESS_PORCH)
            .flatNumber(ConstUtil.ADDRESS_FLAT_NUMBER)
            .roomNumber(ConstUtil.ADDRESS_ROOM_NUMBER)
            .postalCode(ConstUtil.ADDRESS_POSTAL_CODE)
            .createdAt(ConstUtil.ADDRESS_CREATED_AT)
            .updatedAt(ConstUtil.ADDRESS_UPDATED_AT)
            .build();
    }

    public static AddressRequestDto getValidAnotherAddress() {
        return AddressRequestDto.builder()
            .city(ConstUtil.ADDRESS_ANOTHER_CITY)
            .country(ConstUtil.ADDRESS_COUNT)
            .district(ConstUtil.ADDRESS_DISTRICT)
            .street(ConstUtil.ADDRESS_STREET)
            .house(ConstUtil.ADDRESS_HOUSE)
            .porch(ConstUtil.ADDRESS_PORCH)
            .build();
    }
}
