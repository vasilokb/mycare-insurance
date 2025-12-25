package ru.astondevs.mycare.utils.dto.models;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class AddressUtil {
    public Address getValidAddress() {
        return Address.builder()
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
}
