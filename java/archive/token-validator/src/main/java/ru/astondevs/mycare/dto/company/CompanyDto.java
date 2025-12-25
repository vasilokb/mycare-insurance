package ru.astondevs.mycare.dto.company;

import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.dto.Dto;

/**
 * Представление данных юридического лица
 *
 * @author Egor Chagorov
 */
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompanyDto implements Dto {

    private UUID companyId;

    @Size(min = 1, max = 255, message = "Длина поля fullName должна быть от 1 до 255 символов")
    private String fullName;

    @Size(min = 1, max = 255, message = "Длина поля shortName должна быть от 1 до 255 символов")
    private String shortName;

    @Size(min = 12, max = 12, message = "Длина поля inn должна быть 12 символов")
    private String inn;

    @Size(max = 15, message = "Длина поля ogrn должна быть не более 15 символов")
    private String ogrn;

    @Size(max = 9, message = "Длина поля kpp должна быть не более 9 символов")
    private String kpp;

    @Size(max = 100, message = "Длина поля bank должна быть не более 100 символов")
    private String bank;

    @Size(max = 20, message = "Длина поля paymentAccount должна быть не более 20 символов")
    private String paymentAccount;

    private String email;

    private LocalDateTime registrationDate;

    private boolean isFeedbackAllowed;

    @Override
    public void setId(UUID id) {
        this.companyId = id;
    }
}
