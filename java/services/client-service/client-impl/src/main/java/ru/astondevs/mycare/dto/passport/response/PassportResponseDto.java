package ru.astondevs.mycare.dto.passport.response;

import java.time.LocalDate;
import java.util.UUID;
import lombok.Builder;

@Builder
public record PassportResponseDto(
    UUID id,
    String series,
    String number,
    String department,
    LocalDate issueDate,
    String departmentCode
) {

}
