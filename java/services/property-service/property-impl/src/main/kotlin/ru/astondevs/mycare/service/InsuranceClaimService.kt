package ru.astondevs.mycare.service

import ru.astondevs.mycare.dto.InsuranceClaimDto
import ru.astondevs.mycare.dto.request.ConsiderationOfTheInsuranceEventRequestDto
import ru.astondevs.mycare.dto.request.InsuranceClaimRequest
import ru.astondevs.mycare.dto.request.InsuranceClaimReviewRequestDto
import ru.astondevs.mycare.dto.response.ClaimDetailsResponseDTO
import ru.astondevs.mycare.dto.response.ConsiderationOfTheInsuranceEventResponseDto
import ru.astondevs.mycare.dto.response.InsuranceClaimResponse
import ru.astondevs.mycare.dto.response.InsuranceClaimReviewResponseDto
import ru.astondevs.mycare.model.entity.InsuranceClaim
import ru.astondevs.mycare.service.impl.dto.InsuranceClaimCreateProcessDto
import ru.astondevs.mycare.service.impl.chain.claims.InsuranceClaimCreateChainPart
import java.util.UUID

interface InsuranceClaimService {
    /**
     * Создает страховое заявление, используя предоставленный запрос. Метод преобразует данные из
     * [InsuranceClaimRequest] в [InsuranceClaimCreateProcessDto] и последовательно
     * обрабатывает его через цепочку частей [InsuranceClaimCreateChainPart].
     *
     * @param request Объект [InsuranceClaimRequest], содержащий данные для создания
     * страхового заявления
     */
    fun create(request: InsuranceClaimRequest): InsuranceClaimDto

    /**
     * Поиск данных о
     * [заявлениях на получение страховой выплаты (недвижимость физического][InsuranceClaim] по id
     *
     * @param individualId id в формате UUID
     * @return List<InsuranceClaimsDto.java>, заявления на получение страховой выплаты по
     * недвижимости физического лица
    </InsuranceClaimsDto.java> */
    fun getClaimsByIndividualId(individualId: UUID): List<InsuranceClaimResponse>

    /**
     * Поиск подробных данных о
     * [заявлениях на получение страховой выплаты (недвижимость физического][InsuranceClaim] по claimId
     *
     * @param claimId id в формате UUID
     * @return подробная информация по заявлению со списком прилагающихся документов
     */
    fun getClaimDetails(claimId: UUID): ClaimDetailsResponseDTO


    /**
     * Поиск подробных данных о
     * [PrSr 4 - (Ф/л) Рассмотрение страхового случая сотрудником компании][claimId]
     */
    fun reviewClaim(
        propertyAgreementId: UUID,
        claimId: UUID,
        requestDto: ConsiderationOfTheInsuranceEventRequestDto
    ): ConsiderationOfTheInsuranceEventResponseDto

    fun reviewInsuranceClaim(
        propertyAgreementId: UUID,
        claimId: UUID,
        insuranceClaimReviewRequestDto: InsuranceClaimReviewRequestDto
    ): InsuranceClaimReviewResponseDto
}
