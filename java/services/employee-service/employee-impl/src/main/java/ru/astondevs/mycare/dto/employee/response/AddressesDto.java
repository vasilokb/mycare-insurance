package ru.astondevs.mycare.dto.employee.response;

public record AddressesDto(
    AddressDto registration,
    AddressDto residence
) {

}
