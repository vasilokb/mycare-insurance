package ru.astondevs.mycare.dto.individual;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.Size;
import lombok.Setter;
import ru.astondevs.mycare.dto.Dto;
import ru.astondevs.mycare.enums.GenderType;

/**
 * Представление данных физического лица
 *
 * @author Artem Kondratovich
 */
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class IndividualDto implements Dto {

    private UUID individualId;

    @Size(min = 1, max = 40, message = "Длина поля firstname должна быть от 1 до 40 символов")
    private String firstName;

    @Size(min = 1, max = 40, message = "Длина поля lastName должна быть от 1 до 40 символов")
    private String lastName;

    @Size(min = 1, max = 40, message = "Длина поля middleName должна быть от 1 до 40 символов")
    private String middleName;

    private LocalDate birthday;

    private GenderType gender;

    @Size(max = 130, message = "Длина поля email должна быть не более 130 символов")
    private String email;

    @Size(min = 10, max = 10, message = "Длина поля series должна быть 10 символов")
    private String series;

    @Size(min = 10, max = 10, message = "Длина поля number должна быть 10 символов")
    private String number;

    @Size(max = 100, message = "Длина поля number не должна превышать 100 символов")
    private String issuedBy;

    private LocalDate issueDate;

    private LocalDate validUntil;

    private LocalDateTime registrationDate;

    private boolean isFeedbackAllowed;

    @Override
    public void setId(UUID id) {
        this.individualId = id;
    }
}
