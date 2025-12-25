package ru.astondevs.mycare.dto.user.response;

import lombok.Getter;
import lombok.experimental.SuperBuilder;

/**
 * DTO для пользователя типа "сотрудник"
 *
 * @author Mikhail Snikhovskii
 */
@SuperBuilder
@Getter
public class EmployeeDto extends BaseUserDto {

    private final String department;
    private final String position;
}
