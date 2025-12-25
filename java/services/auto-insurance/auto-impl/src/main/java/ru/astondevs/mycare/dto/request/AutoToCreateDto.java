package ru.astondevs.mycare.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.Year;
import ru.astondevs.mycare.model.enums.Category;

/**
 * AuSr 1 - Отправка заявки на оформление страхования авто
 * Этот класс представляет собой запрос, содержащий данные, необходимые для создания заявки на
 * оформление страхования авто. Он включает информацию о характеристиках автомобиля
 *
 * @author Victor Vityushov
 */
public record AutoToCreateDto(

    @NotBlank(message = "Поле autoRegNumber не может быть пустым")
    @Size(max = 20, message = "Гос. номер автомобиля не может превышать 20 символов")
    @Schema(description = "Гос. номер автомобиля", example = "К777РА")
    @Pattern(
        regexp = "^[АВЕКМНОРСТУХ]\\d{3}[АВЕКМНОРСТУХ]{2}$",
        message = "Регистрационный номер должен соответствовать формату: 1 буква, 3 цифры, 2 буквы. Допустимые буквы: А, В, Е, К, М, Н, О, Р, С, Т, У, Х."
    )
    String autoRegNumber,

    @NotNull(message = "Поле registered не может быть null")
    @Schema(description = "Поставлен на учёт")
    Boolean registered,

    @NotBlank(message = "Поле registeredCity не может быть пустым")
    @Size(max = 50, message = "Город регистрации не может превышать 50 символов")
    @Schema(description = "Город регистрации", example = "Грозный")
    String registeredCity,

    @NotBlank(message = "Поле pts не может быть пустым")
    @Size(max = 10, message = "№ ПТС не может превышать 10 символов")
    @Schema(description = "№ ПТС (паспорта транспортного средства)", example = "62SR011899")
    String pts,

    @NotBlank(message = "Поле vin не может быть пустым")
    @Size(max = 17, message = "VIN номер автомобиля не может превышать 17 символов")
    @Schema(description = "VIN номер автомобиля", example = "1032ER1G65WE4HG6E")
    String vin,

    @NotNull(message = "Поле category не может быть null")
    @Schema(description = "Тип автомобиля")
    Category category,

    @NotBlank(message = "Поле brand не может быть пустым")
    @Size(max = 20, message = "Марка автомобиля не может превышать 20 символов")
    @Schema(description = "Марка автомобиля", example = "Rolls-Royce")
    String brand,

    @NotBlank(message = "Поле model не может быть пустым")
    @Size(max = 50, message = "Модель автомобиля не может превышать 50 символов")
    @Schema(description = "Модель автомобиля", example = "Phantom")
    String model,

    @NotNull(message = "Поле year не может быть null")
    @Schema(description = "Год производства автомобиля", type = "integer", example = "2024")
    Year year,

    @NotBlank(message = "Поле modification не может быть пустым")
    @Size(max = 50, message = "Тип кузова автомобиля не может превышать 50 символов")
    @Schema(description = "Тип кузова автомобиля", example = "Седан")
    String modification,

    @NotNull(message = "Поле power не может быть null")
    @Schema(description = "Мощность в л/с", example = "571")
    Integer power
) {

}
