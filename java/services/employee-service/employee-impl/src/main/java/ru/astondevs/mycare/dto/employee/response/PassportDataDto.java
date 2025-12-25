package ru.astondevs.mycare.dto.employee.response;

import java.time.LocalDate;

public record PassportDataDto(
    String series,
    String number,
    String departmentCode,
    String department,
    LocalDate issueDate
) {

}
