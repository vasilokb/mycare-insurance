package ru.astondevs.mycare.dto.passport.response;


import java.time.LocalDate;
import lombok.Builder;

/**
 * DTO для паспортных данных, не включает ID документа
 *
 * @author Ivan Sakharov
 * @since 10/22/2025
 */
@Builder
public record NoIdPassportResponseDto(
    String series,
    String number,
    LocalDate issueDate,
    String departmentCode,
    String department
) {

}
