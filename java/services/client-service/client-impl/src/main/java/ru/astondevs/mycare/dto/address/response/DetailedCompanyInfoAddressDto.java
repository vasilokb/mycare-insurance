package ru.astondevs.mycare.dto.address.response;


import java.util.UUID;
import lombok.Builder;

/**
 * DTO для адресов офисов, для детальной информации по ЮЛ
 *
 * @author Ivan Sakharov
 * @since 10/22/2025
 */
@Builder
public record DetailedCompanyInfoAddressDto(
    UUID addressId,
    String country,
    String district,
    String city,
    String street,
    String houseNumber,
    String buildingNumber
) {

}
