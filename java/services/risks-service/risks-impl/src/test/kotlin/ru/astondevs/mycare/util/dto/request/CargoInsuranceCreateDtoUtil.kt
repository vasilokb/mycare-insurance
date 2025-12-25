package ru.astondevs.mycare.util.dto.request

import ru.astondevs.mycare.dto.insurance.CargoInsuranceCreateDto
import ru.astondevs.mycare.dto.insurance.CargoInsuranceDto
import ru.astondevs.mycare.dto.insurance.RiskInsuranceRequestDto
import ru.astondevs.mycare.model.enums.CargoPeriod
import ru.astondevs.mycare.model.enums.CargoType
import ru.astondevs.mycare.model.enums.DeliveryRegion
import ru.astondevs.mycare.model.enums.PaymentFrequency
import ru.astondevs.mycare.model.enums.TransportType
import ru.astondevs.mycare.util.ConstantUtil
import java.math.BigDecimal
import java.time.LocalDate

class CargoInsuranceCreateDtoUtil private constructor() {
    companion object {
        fun getCargoInsuranceCreateDto(): CargoInsuranceCreateDto =
            CargoInsuranceCreateDto(
                RiskInsuranceRequestDto(
                    ConstantUtil.COMPANY_ID.toString(),
                    BigDecimal(12345),
                    LocalDate.now().minusDays(5),
                    LocalDate.now(),
                    BigDecimal(12345),
                    PaymentFrequency.ONCE_IN_MONTH.toString(),
                    BigDecimal(12345)
                ),
                CargoInsuranceDto(
                    CargoType.STANDART.toString(),
                    DeliveryRegion.RF.toString(),
                    BigDecimal(12345),
                    TransportType.AUTOMOBILE.toString(),
                    CargoPeriod.ONE_TIME.toString()
                )
            )
    }
}