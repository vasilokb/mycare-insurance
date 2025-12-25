package ru.astondevs.mycare.dto.employee.request.update;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * DTO для запроса на обновление информации об офисе сотрудника. Содержит номер офиса и адрес
 * офиса.
 *
 * @param officeNumber Номер офиса. Не может быть пустым или состоять только из пробелов.
 * @param address      Адрес офиса. Не может быть null и должен быть валидным согласно правилам
 *                     AddressUpdateRequestDto.
 */
public record EmployeeOfficeInfoUpdateRequestDto(
    @NotBlank String officeNumber,
    @NotNull @Valid AddressUpdateRequestDto address
) {

}