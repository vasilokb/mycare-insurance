package ru.astondevs.mycare.dto.employee.response;

public record AddressDto(
    String country,
    String region,
    String district,
    String city,
    String street,
    String houseNumber,
    String buildingNumber,
    String porchNumber,
    String flatNumber,
    String roomNumber,
    String postalCode
) {

}
