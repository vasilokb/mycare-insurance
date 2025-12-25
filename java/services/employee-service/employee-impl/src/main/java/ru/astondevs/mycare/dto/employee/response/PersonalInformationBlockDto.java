package ru.astondevs.mycare.dto.employee.response;

import io.swagger.v3.oas.annotations.media.Schema;
import ru.astondevs.mycare.model.enums.Status;

@Schema(description = "Блок с краткими личными данными")
public record PersonalInformationBlockDto(

    @Schema(description = "Имя сотрудника", example = "Илья", required = true)
    String firstName,

    @Schema(description = "Фамилия сотрудника", example = "Иванов", required = true)
    String lastName,

    @Schema(description = "Должность сотрудника", example = "insurance_specialist_cc", required = true)
    String position,

    @Schema(description = "Текущий статус сотрудника", example = "active", required = true,
        allowableValues = {"active", "inactive"})
    Status status
) {

}
