package ru.astondevs.mycare.dto.insurance

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.DecimalMin
import jakarta.validation.constraints.Digits
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import java.math.BigDecimal
import ru.astondevs.mycare.dto.validate.enums.ValidEnum
import ru.astondevs.mycare.model.enums.CargoPeriod
import ru.astondevs.mycare.model.enums.CargoType
import ru.astondevs.mycare.model.enums.DeliveryRegion
import ru.astondevs.mycare.model.enums.TransportType

/**
 * Дто для создания заявки на страхование груза
 *
 * @author Aleksandr Bratchin
 */
@Schema(description = "Дто для создания заявки на страхование груза")
data class CargoInsuranceDto(

    @Schema(description = "Тип груза", example = "STANDART")
    @field:NotBlank(message = "CargoType не может быть пустым")
    @field:ValidEnum(
        enumClass = CargoType::class,
        message = "Недопустимое значение для CargoType"
    )
    val cargoType: String?,

    @Schema(description = "Регион доставки", example = "RF")
    @field:NotBlank(message = "DeliveryRegion не может быть пустым")
    @field:ValidEnum(
        enumClass = DeliveryRegion::class,
        message = "Недопустимое значение для DeliveryRegion"
    )
    val deliveryRegion: String?,

    @Schema(description = "Стоимость груза", example = "1232.32")
    @field:Digits(
        integer = 14,
        fraction = 2,
        message = "Максимальное кол-во цифр для стоимости груза: 14 перед точкой, 2 после"
    )
    @field:DecimalMin(value = "1", message = "Стоимость груза должна быть больше 0")
    @field:NotNull(message = "CargoCost не может быть пустым")
    val cargoCost: BigDecimal?,

    @Schema(description = "Тип транспорта", example = "RAILWAY")
    @field:NotBlank(message = "TransportType не может быть пустым")
    @field:ValidEnum(
        enumClass = TransportType::class,
        message = "Недопустимое значение для TransportType"
    )
    val transportType: String?,

    @Schema(description = "Периодичность грузоперевозок", example = "ONE_TIME")
    @field:NotBlank(message = "CargoPeriod не может быть пустым")
    @field:ValidEnum(
        enumClass = CargoPeriod::class,
        message = "Недопустимое значение для CargoPeriod"
    )
    val cargoPeriod: String?,
)
