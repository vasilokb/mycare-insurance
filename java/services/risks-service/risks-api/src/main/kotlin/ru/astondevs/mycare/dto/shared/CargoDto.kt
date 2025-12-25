package ru.astondevs.mycare.dto.shared

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Positive
import ru.astondevs.mycare.dto.validate.enums.ValidEnum
import ru.astondevs.mycare.model.enums.CargoPeriod
import ru.astondevs.mycare.model.enums.CargoType
import ru.astondevs.mycare.model.enums.DeliveryRegion
import ru.astondevs.mycare.model.enums.TransportType
import java.math.BigDecimal

data class CargoDto(
    @Schema(description = "Тип груза")
    @field:ValidEnum(
        enumClass =  CargoType::class,
        message = "Недопустимое значение для CargoType"
    )
    val cargoType: CargoType,

    @Schema(description = "Регион доставки")
    @field:ValidEnum(
        enumClass =  DeliveryRegion::class,
        message = "Недопустимое значение для DeliveryRegion"
    )
    val deliveryRegion: DeliveryRegion,

    @Schema(description = "Стоимость груза")
    @field:NotBlank(message = "Стоимость груза не может быть пустой")
    @field:Positive(message = "Стоимость груза должна быть положительным числом")
    val cargoCost: BigDecimal,

    @Schema(description = "Тип транспорта, осуществляющего доставку")
    @field:ValidEnum(
        enumClass =  TransportType::class,
        message = "Недопустимое значение для TransportType"
    )
    val transportType: TransportType,

    @Schema(description = "Периодичность грузоперевозок")
    @field:ValidEnum(
        enumClass =  CargoPeriod::class,
        message = "Недопустимое значение для CargoPeriod"
    )
    val cargoPeriod: CargoPeriod,
)
