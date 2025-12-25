package ru.astondevs.mycare.dto.address.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.UUID;
import lombok.Builder;

/**
 * DTO для вывода информации об адресе
 *
 * @author Averin Vladislave
 */
@Builder
@Schema(description = "Информация об адресе")
public record AddressResponseDto(

    @Schema(description = "Идентификатор адреса",
        example = "550e8400-e29b-41d4-a716-446655440000")
    UUID id,

    @Schema(description = "Страна",
        example = "Россия")
    String country,

    @Schema(description = "Регион / область / район",
        example = "Московская область")
    String district,

    @Schema(description = "Город",
        example = "Москва")
    String city,

    @Schema(description = "Улица",
        example = "Ленина")
    String street,

    @Schema(description = "Дом",
        example = "15А")
    String house,

    @Schema(description = "Подъезд",
        example = "2")
    String porch,

    @Schema(description = "Квартира",
        example = "45")
    int apartment
) {

}
