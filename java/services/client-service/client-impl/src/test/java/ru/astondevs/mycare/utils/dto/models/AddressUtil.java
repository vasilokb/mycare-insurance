package ru.astondevs.mycare.utils.dto.models;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class AddressUtil {
    public static Address getValidAddress() {
        return Address.builder()
            .city(ConstUtil.ADDRESS_CITY)
            .region(ConstUtil.ADDRESS_REGION)
            .country(ConstUtil.ADDRESS_COUNT)
            .district(ConstUtil.ADDRESS_DISTRICT)
            .street(ConstUtil.ADDRESS_STREET)
            .houseNumber(ConstUtil.ADDRESS_HOUSE)
            .buildingNumber(ConstUtil.ADDRESS_BUILDING_NUMBER)
            .porchNumber(ConstUtil.ADDRESS_PORCH)
            .flatNumber(ConstUtil.ADDRESS_FLAT_NUMBER)
            .roomNumber(ConstUtil.ADDRESS_ROOM_NUMBER)
            .postalCode(ConstUtil.ADDRESS_POSTAL_CODE)
            .createdAt(ConstUtil.ADDRESS_CREATED_AT)
            .updatedAt(ConstUtil.ADDRESS_UPDATED_AT)
            .build();
    }
}
