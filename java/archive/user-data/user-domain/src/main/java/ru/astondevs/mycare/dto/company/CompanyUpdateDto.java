package ru.astondevs.mycare.dto.company;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * DTO для обновления Company
 */
public record CompanyUpdateDto(

    @NotBlank(message = "Поле fullName не может быть пустым")
    @Size(min = 1, max = 255, message = "Длина поля fullName должна быть от 1 до 255 символов")
    String fullName,

    @NotBlank(message = "Поле shortName не может быть пустым")
    @Size(min = 1, max = 255, message = "Длина поля shortName должна быть от 1 до 255 символов")
    String shortName,

    @NotBlank(message = "Поле inn не может быть пустым")
    @Size(min = 12, max = 12, message = "Длина поля inn должна быть 12 символов")
    String inn,

    @Size(max = 15, message = "Длина поля ogrn должна быть не более 15 символов")
    String ogrn,

    @Size(max = 9, message = "Длина поля kpp должна быть не более 9 символов")
    String kpp,

    @NotBlank(message = "Поле bank не может быть пустым")
    @Size(max = 100, message = "Длина поля bank должна быть не более 100 символов")
    String bank,

    @NotBlank(message = "Поле paymentAccount не может быть пустым")
    @Size(max = 20, message = "Длина поля paymentAccount должна быть не более 20 символов")
    String paymentAccount,

    @NotNull(message = "Поле registrationDate не может быть пустым")
    LocalDateTime registrationDate,

    @NotNull(message = "Поле isFeedbackAllowed не может быть пустым")
    @JsonProperty("isFeedbackAllowed")
    boolean isFeedbackAllowed
) {

}
