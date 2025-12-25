package ru.astondevs.mycare.util.model

import ru.astondevs.mycare.dto.insurance.CargoAgreementResponseDto
import ru.astondevs.mycare.dto.riskagreement.RiskAgreementCompanyResponseDto
import ru.astondevs.mycare.dto.shared.CargoDto
import ru.astondevs.mycare.dto.shared.RiskInsuranceDto
import ru.astondevs.mycare.model.entity.RiskAgreement
import ru.astondevs.mycare.model.enums.CargoPeriod
import ru.astondevs.mycare.model.enums.CargoType
import ru.astondevs.mycare.model.enums.DeliveryRegion
import ru.astondevs.mycare.model.enums.PaymentFrequency
import ru.astondevs.mycare.model.enums.PaymentStatus
import ru.astondevs.mycare.model.enums.ProgramType
import ru.astondevs.mycare.model.enums.TransportType
import ru.astondevs.mycare.util.ConstantUtil
import java.math.BigDecimal
import java.time.LocalDate
import kotlin.collections.ArrayList

class RiskAgreementUtil {
    companion object {
        val DUMMY_AGREEMENT_NUMBER = "RSK-000"

        fun getAgreement(): RiskAgreement = RiskAgreement(
            ConstantUtil.AGREEMENT_ID,
            RiskInsuranceUtil.getInsurance(),
            LocalDate.now(),
            false,
            PaymentStatus.PENDING,
            DUMMY_AGREEMENT_NUMBER
        )

        fun getAgreements() : List<RiskAgreement>{
            val riskAgreementList = ArrayList<RiskAgreement>()
            riskAgreementList.add(getAgreement())
            riskAgreementList.add(getAgreement())

            return riskAgreementList
        }

        fun getRiskAgreementCompanyResponseDto(): RiskAgreementCompanyResponseDto =
            RiskAgreementCompanyResponseDto(
                ConstantUtil.AGREEMENT_ID,
                ConstantUtil.AGREEMENT_NUMBER,
                LocalDate.now(),
                LocalDate.now(),
                42.0,
                42.0,
                ProgramType.CONSTR
            )

        fun getRiskAgreementCompanyResponseDtoList(): ArrayList<RiskAgreementCompanyResponseDto>{
            val riskAgreementCompanyResponseDtoList = ArrayList<RiskAgreementCompanyResponseDto>()
            riskAgreementCompanyResponseDtoList.add(getRiskAgreementCompanyResponseDto())
            riskAgreementCompanyResponseDtoList.add(getRiskAgreementCompanyResponseDto())

            return riskAgreementCompanyResponseDtoList
        }

        fun getCargoAgreementResponseDto(): CargoAgreementResponseDto{
            return CargoAgreementResponseDto(
                "Риски",
                ru.astondevs.mycare.dto.shared.RiskAgreementDto(
                    DUMMY_AGREEMENT_NUMBER,
                    LocalDate.now(),
                    true,
                    PaymentStatus.PAID,
                ),
                RiskInsuranceDto(
                    LocalDate.now(),
                    LocalDate.now(),
                    BigDecimal("42.0"),
                    BigDecimal("42.0"),
                    PaymentFrequency.ONCE_IN_MONTH,
                    BigDecimal("42.0"),
                    ProgramType.CARGO,
                ),
                CargoDto(
                   CargoType.STANDART,
                    DeliveryRegion.RF,
                    BigDecimal("42.0"),
                    TransportType.RAILWAY,
                    CargoPeriod.ONE_TIME
                )
            )
        }
    }
}