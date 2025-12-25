package ru.astondevs.mycare.service

import ru.astondevs.mycare.dto.insuranceclaim.InsuranceClaimCargoCreationRequest
import ru.astondevs.mycare.dto.insuranceclaim.InsuranceClaimCargoCreationResponse
import ru.astondevs.mycare.dto.insuranceclaim.InsuranceClaimResponse
import ru.astondevs.mycare.dto.insuranceclaim.ConstructionInstallationRequest
import ru.astondevs.mycare.dto.insuranceclaim.ConstructionInstallationResponse
import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException
import java.util.UUID

/**
 * Сервис для работы с заявлениями на страховую выплату
 *
 * @author Artsiom Karpuk
 */
interface RiskInsuranceClaimService {

    /**
     * Возвращает информацию по заявке на страховую выплату для указанного идентификатора.
     *
     * @param claimId уникальный идентификатор заявления на выплату
     * @return объект [InsuranceClaimResponse], содержащий детализированную информацию по заявке
     * @throws NoSuchElementException если заявление с указанным идентификатором не найдено
     */
    fun getInsuranceClaimResponse(claimId: UUID) : InsuranceClaimResponse?

    /**
     * Создает заявление на получение страховой выплаты
     *
     * @param requestBody DTO, содержащее информацию из запроса на создание заявки на получение
     *                   страховой выплаты
     * @return InsuranceClaimCargoCreationResponse DTO, содержащее идентификатор созданной заявки на
     * получение страховой выплаты
     */
    fun createCargoInsuranceClaim(requestBody: InsuranceClaimCargoCreationRequest)
            : InsuranceClaimCargoCreationResponse

    fun submitConstructionInstallation(constructionInstallationRequest: ConstructionInstallationRequest)
        : ConstructionInstallationResponse

    /**
     * Возвращает информацию по заявке на страховую выплату для указанного идентификатора.
     *
     * @param companyId уникальный идентификатор компании
     * @return список объектов [InsuranceClaimResponse],
     * содержащих информацию по заявкам от компании и связанным документам
     * @throws NotFoundException если заявления компании не найдены
     */
    fun getByCompanyId(companyId: UUID): List<InsuranceClaimResponse>
}