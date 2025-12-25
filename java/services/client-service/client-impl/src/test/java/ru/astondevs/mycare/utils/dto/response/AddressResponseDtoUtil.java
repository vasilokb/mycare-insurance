package ru.astondevs.mycare.utils.dto.response;

import java.util.UUID;
import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.address.response.AddressResponseDto;
import ru.astondevs.mycare.dto.address.response.DetailedCompanyInfoAddressDto;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class AddressResponseDtoUtil {
    public static AddressResponseDto getValidAddress() {
        return AddressResponseDto.builder()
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

    public static AddressResponseDto getNotValidAddress() {
        return AddressResponseDto.builder()
            .id(ConstUtil.ADDRESS_ID)
            .city(ConstUtil.ADDRESS_CITY)
            .country(ConstUtil.ADDRESS_COUNT)
            .district(ConstUtil.ADDRESS_DISTRICT)
            .build();
    }

    public static DetailedCompanyInfoAddressDto getDetailedCompanyInfoAddressDto() {
        return DetailedCompanyInfoAddressDto.builder()
            .addressId(UUID.randomUUID())
            .city(ConstUtil.ADDRESS_CITY)
            .country(ConstUtil.ADDRESS_COUNT)
            .district(ConstUtil.ADDRESS_DISTRICT)
            .street(ConstUtil.ADDRESS_STREET)
            .houseNumber(ConstUtil.ADDRESS_HOUSE)
            .buildingNumber(ConstUtil.ADDRESS_BUILDING_NUMBER)
            .build();
    }
}
