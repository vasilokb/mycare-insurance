package ru.astondevs.mycare.dto.template;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.model.entity.Company;
import ru.astondevs.mycare.model.entity.Phone;

/**
 * DTO для InsuranceSpecialist
 *
 * @author Filipp Stavcev
 */
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Сущность для страхового специалиста")
public class InsuranceSpecialistDto implements Serializable {

    @NotNull(message = "UUID страхового специалиста не может быть пустым")
    @Schema(description = "id страхового специалиста")
    private UUID insuranceSpecialistId;

    @NotBlank(message = "Имя страхового специалиста не может быть пустым")
    @Size(max = 40, message = "Имя страхового специалиста должно быть не длиннее 40 символов")
    @Schema(description = "Имя страхового специалиста")
    private String firstName;

    @NotBlank(message = "Фамилия страхового специалиста не может быть пустым")
    @Size(max = 40, message = "Фамилия страхового специалиста должна быть не длиннее 40 символов")
    @Schema(description = "Фамилия страхового специалиста")
    private String lastName;

    @Size(max = 40, message = "Отчество страхового специалиста должно быть не длиннее 40 символов")
    @Schema(description = "Отчество страхового специалиста")
    private String middleName;

    @NotBlank(message = "Должность страхового специалиста не может быть пустой")
    @Size(max = 50, message = "Должность страхового специалиста должна быть не длиннее 50 символов")
    @Schema(description = "Должность страхового специалиста")
    private String position;

    @NotBlank(message = "Электронная почта страхового специалиста не может быть пустой")
    @Email(message = "Электронная почта должна быть действительной")
    @Size(max = 130, message = "Электронная почта страхового специалиста должна быть не длиннее 130 символов")
    @Schema(description = "Электронная почта страхового специалиста")
    private String email;

    @NotNull(message = "Дата регистрации страхового специалиста не может быть пустой")
    @Schema(description = "Дата регистрации страхового специалиста")
    private LocalDateTime registrationDate;

    @Schema(description = "Является ли страховой специалист модератором")
    private boolean isModerator;

    @Valid
    @NotEmpty(message = "Список компаний не может быть пустым")
    @Schema(description = "Список компаний, связанных со страховым специалистом")
    private List<Company> companies;

    @Valid
    @NotEmpty(message = "Список телефонов не может быть пустым")
    @Schema(description = "Список телефонов, связанных со страховым специалистом")
    private List<Phone> phones;
}
