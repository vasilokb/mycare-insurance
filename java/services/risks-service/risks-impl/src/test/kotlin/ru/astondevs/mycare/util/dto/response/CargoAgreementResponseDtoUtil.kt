package ru.astondevs.mycare.util.dto.response

import ru.astondevs.mycare.dto.insurance.CargoAgreementResponseDto
import ru.astondevs.mycare.dto.shared.CargoDto
import ru.astondevs.mycare.dto.shared.RiskAgreementDto
import ru.astondevs.mycare.dto.shared.RiskInsuranceDto
import ru.astondevs.mycare.model.enums.CargoPeriod
import ru.astondevs.mycare.model.enums.CargoType
import ru.astondevs.mycare.model.enums.DeliveryRegion
import ru.astondevs.mycare.model.enums.PaymentFrequency
import ru.astondevs.mycare.model.enums.PaymentStatus
import ru.astondevs.mycare.model.enums.ProgramType
import ru.astondevs.mycare.model.enums.TransportType
import java.math.BigDecimal
import java.time.LocalDate

class CargoAgreementResponseDtoUtil private constructor() {
    companion object {
        fun getCargoAgreementResponseDto(): CargoAgreementResponseDto {
            return CargoAgreementResponseDto("Риски",
                RiskAgreementDto("RSK-223090003", LocalDate.now(), true,
                    PaymentStatus.PAID),
                RiskInsuranceDto(LocalDate.now(), LocalDate.now(), BigDecimal("100000"),
                    BigDecimal("10000000"), PaymentFrequency.ONCE_IN_MONTH,
                    BigDecimal("100000"), ProgramType.CARGO),
                CargoDto(CargoType.STANDART, DeliveryRegion.RF, BigDecimal("1"),
                    TransportType.RAILWAY, CargoPeriod.ONE_TIME)
            )
        }
    }
}