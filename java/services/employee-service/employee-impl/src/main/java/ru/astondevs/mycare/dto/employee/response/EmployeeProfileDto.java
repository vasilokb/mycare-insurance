package ru.astondevs.mycare.dto.employee.response;

public record EmployeeProfileDto(
    PersonalDataDto personalData,
    PassportDataDto passportData,
    AddressesDto addresses,
    ContactsDto contacts,
    OfficeDto office,
    SettingsDto settings
) {

}
