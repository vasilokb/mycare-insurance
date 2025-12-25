package ru.astondevs.mycare.mapper.agreement

import org.mapstruct.Mapper
import org.mapstruct.Mapping
import ru.astondevs.mycare.dto.insurance.CargoAgreementResponseDto
import ru.astondevs.mycare.dto.riskagreement.RiskAgreementCompanyResponseDto
import ru.astondevs.mycare.dto.shared.RiskAgreementDto
import ru.astondevs.mycare.model.entity.Cargo
import ru.astondevs.mycare.model.entity.RiskAgreement

/**
 * Маппер для преобразования [RiskAgreement] в [RiskAgreementCompanyResponseDto]
 */
@Mapper(componentModel = "spring")
interface AgreementMapper {
    @Mapping(source = "riskInsurance.startDate", target = "startDate")
    @Mapping(source = "riskInsurance.endDate", target = "endDate")
    @Mapping(source = "riskInsurance.cost", target = "cost")
    @Mapping(source = "riskInsurance.sumInsured", target = "sumInsured")
    @Mapping(source = "riskInsurance.programType", target = "programType")
    fun toDto(riskAgreement: RiskAgreement): RiskAgreementCompanyResponseDto

    fun toDto(riskAgreementList: List<RiskAgreement> ): List<RiskAgreementCompanyResponseDto>

    @Mapping(expression = "java(\"Риски\")", target = "policyType")
    @Mapping(source = "riskAgreement.riskInsurance", target = "riskInsurance")
    @Mapping(source = "riskAgreement", target = "riskAgreement")
    fun toDto(riskAgreement: RiskAgreement, cargo: Cargo) : CargoAgreementResponseDto

    fun toResponseDto(riskAgreement: RiskAgreement) : RiskAgreementDto
}