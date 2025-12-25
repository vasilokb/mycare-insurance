package ru.astondevs.mycare.service

import ru.astondevs.mycare.dto.AgreementDto
import ru.astondevs.mycare.dto.request.AgreementRequestBody
import ru.astondevs.mycare.dto.response.listOfPoliciesOfAnIndividualDto.PropertyAgreementResponseDto
import ru.astondevs.mycare.model.entity.Agreement
import java.util.UUID

/**
 * Сервис для работы с [полисами][Agreement]
 *
 * @author Filipp Stavcev
 */
interface AgreementService {
    /**
     * Получает полис по его id
     *
     * @param agreementId id полиса
     * @return [DTO объект полиса][AgreementDto]
     */
    fun getAgreementById(agreementId: UUID): AgreementDto

    /**
     * Создаёт договора страхования
     *
     * @param requestBody [AgreementRequestBody] объект запроса, содержащий id заявления и id
     * типа страхуемого имущества
     * @return [DTO объект полиса][AgreementDto]
     */
    fun createAgreement(requestBody: AgreementRequestBody): AgreementDto


    /***
     * Получение списка полисов по id пользователя
     *
     * @param individualId id пользователя
     * @return список полисов
     */
    fun getPropertyAgreement(individualId: UUID): List<PropertyAgreementResponseDto>
}