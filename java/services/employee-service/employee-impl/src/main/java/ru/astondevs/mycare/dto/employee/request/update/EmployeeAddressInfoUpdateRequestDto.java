package ru.astondevs.mycare.dto.employee.request.update;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

/**
 * DTO-запрос для обновления адресной информации сотрудника. Содержит адрес регистрации и адрес
 * проживания.
 *
 * @param registration Адрес регистрации сотрудника
 * @param residence    Адрес проживания сотрудника
 */
public record EmployeeAddressInfoUpdateRequestDto(
    @NotNull @Valid AddressUpdateRequestDto registration,
    @NotNull @Valid AddressUpdateRequestDto residence
) {

}
