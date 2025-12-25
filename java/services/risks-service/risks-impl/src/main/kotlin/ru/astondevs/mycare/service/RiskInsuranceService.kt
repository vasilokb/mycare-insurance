package ru.astondevs.mycare.service

import ru.astondevs.mycare.dto.insurance.CargoInsuranceCreateDto
import ru.astondevs.mycare.dto.insurance.ConstructionInstallationInsuranceDto
import ru.astondevs.mycare.dto.insurance.PolicyInsuranceDto
import ru.astondevs.mycare.dto.insurance.RiskInsuranceUpdateStatusDto
import ru.astondevs.mycare.dto.insurance.RisksInsuranceIdDto
import java.util.UUID

/**
 * Сервис для управления заявками на страхование
 *
 * @author Artsiom Karpuk
 */
interface RiskInsuranceService {

    /**
     * Метод для оформления заявки на страхование груза
     */
    fun createCargoInsurance(
        cargoInsuranceCreateDto: CargoInsuranceCreateDto
    ): RisksInsuranceIdDto

    /**
     * Метод для оформления заявки на страхование строительно-монтажных работ
     */
    fun createConstructionInstallationInsurance(
        constructionInsuranceDto: ConstructionInstallationInsuranceDto
    ): RisksInsuranceIdDto

    /**
     * Метод для получения списка заявок на страхование
     */
    fun getPolicyInsurance(companyId: UUID): List<PolicyInsuranceDto>

    /**
     *  Метод для изменения заявки на оформление полиса страхования грузов (отклонение/одобрение)
     */
    fun updateInsuranceStatus(
        riskInsuranceId: UUID,
        riskInsuranceUpdateStatusDto: RiskInsuranceUpdateStatusDto
    ): RisksInsuranceIdDto
}