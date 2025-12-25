package ru.astondevs.mycare.dto.employee.response;

public record ContactsDto(
    String email,
    String workEmail,
    String departmentEmail,
    String personalPhone,
    String workPhone,
    String emergencyPhone,
    String departmentPhone,
    String preferredContact
) {

}
