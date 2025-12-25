package ru.astondevs.mycare.dto.employee.request.update;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

/**
 * DTO-запрос для полного обновления профиля сотрудника. Содержит персональные, паспортные, адресные
 * и контактные данные.
 *
 * @param personalInfo Персональная информация сотрудника
 * @param passportInfo Паспортные данные сотрудника
 * @param addressInfo  Адресная информация сотрудника
 * @param contactInfo  Контактная информация сотрудника
 */
public record EmployeeProfileFullUpdateRequestDto(
    @NotNull @Valid EmployeePersonalInfoUpdateRequestDto personalInfo,
    @NotNull @Valid EmployeePassportInfoUpdateRequestDto passportInfo,
    @NotNull @Valid EmployeeAddressInfoUpdateRequestDto addressInfo,
    @NotNull @Valid EmployeeContactInfoUpdateRequestDto contactInfo,
    @NotNull @Valid EmployeeOfficeInfoUpdateRequestDto officeInfo
) {

}