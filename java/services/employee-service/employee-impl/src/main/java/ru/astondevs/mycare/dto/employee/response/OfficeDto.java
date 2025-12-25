package ru.astondevs.mycare.dto.employee.response;

public record OfficeDto(
    String officeNumber,
    String country,
    String region,
    String city,
    String street,
    String houseNumber,
    String buildingNumber,
    String postalCode
) {

}
