package ru.astondevs.mycare.mapper.insurance

import org.mapstruct.Mapper
import org.mapstruct.Mapping
import org.mapstruct.MappingTarget
import ru.astondevs.mycare.dto.insurance.RiskInsuranceRequestDto
import ru.astondevs.mycare.dto.shared.RiskInsuranceDto
import ru.astondevs.mycare.dto.riskagreement.RiskAgreementConstructionInstallationRenewDto
import ru.astondevs.mycare.dto.insurance.RiskInsuranceUpdateStatusDto
import ru.astondevs.mycare.dto.riskagreement.RiskAgreementCargoRenewDto
import ru.astondevs.mycare.model.entity.RiskInsurance

/**
 * Маппер для преобразования [RiskInsurance] в объекты [RiskInsuranceDto].
 *
 * @author Aleksandr Bratchin
 */
@Mapper(componentModel = "spring")
interface InsuranceDtoMapper {

    /**
     * Преобразует дто [RiskInsuranceRequestDto] в объект [RiskInsurance].
     *
     * @param riskInsuranceDto Дто, с данными для заявления на страхование.
     * @return Сущность [RiskInsurance].
     */
    @Mapping(target = "insuranceStatus", expression = "java(ru.astondevs.mycare.model.enums.InsuranceStatus.PENDING)")
    fun toEntity(
        riskInsuranceDto: RiskInsuranceRequestDto
    ): RiskInsurance

    /**
     * Преобразует дто [RiskAgreementCargoRenewDto] в объект [RiskInsurance].
     *
     * @param riskAgreementCargoRenewDto Дто, с данными для продления заявления на страхование.
     * @return Сущность [RiskInsurance].
     */
    @Mapping(target = "insuranceStatus", expression = "java(ru.astondevs.mycare.model.enums.InsuranceStatus.PENDING)")
    fun toEntity(
        riskAgreementCargoRenewDto: RiskAgreementCargoRenewDto
    ): RiskInsurance

    /**
     *  Преобразует dto [RiskInsuranceUpdateStatusDto] в entity [RiskInsurance].
     *
     *  @param riskInsuranceUpdateStatusDto - dto для изменения заявки на оформление полиса страхования
     *  страхования грузов (отклонение/одобрение).
     *  @return entity [RiskInsurance].
     */
    fun updateEntityFromDto(
        riskInsuranceUpdateStatusDto: RiskInsuranceUpdateStatusDto,
        @MappingTarget riskInsurance: RiskInsurance
    ): RiskInsurance

    /**
     * Преобразует дто [RiskAgreementConstructionInstallationRenewDto] в объект [RiskInsurance].
     *
     * @param riskAgreementConstructionInstallationRenewDto Дто, с данными для продления заявления на страхование.
     * @return Сущность [RiskInsurance].
     */
    @Mapping(target = "insuranceStatus", expression = "java(ru.astondevs.mycare.model.enums.InsuranceStatus.PENDING)")
    fun toEntity(
        riskAgreementConstructionInstallationRenewDto: RiskAgreementConstructionInstallationRenewDto?
    ): RiskInsurance

    /**
     * Преобразует объект [RiskInsurance] в дто [RiskInsuranceDto].
     *
     * @param [riskInsurance] сущность
     * @return Дто [RiskInsuranceDto].
     */
    fun toDto(riskInsurance: RiskInsurance) : RiskInsuranceDto
}
