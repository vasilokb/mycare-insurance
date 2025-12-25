package ru.astondevs.mycare.service.impl

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import ru.astondevs.mycare.dto.AgreementDto
import ru.astondevs.mycare.dto.request.AgreementRequestBody
import ru.astondevs.mycare.dto.response.listOfPoliciesOfAnIndividualDto.PropertyAgreementResponseDto
import ru.astondevs.mycare.mapper.AgreementMapper
import ru.astondevs.mycare.model.entity.Agreement
import ru.astondevs.mycare.model.entity.PropertyInsurance
import ru.astondevs.mycare.model.enums.InsuranceStatus
import ru.astondevs.mycare.model.enums.PaymentStatus
import ru.astondevs.mycare.repository.AgreementRepository
import ru.astondevs.mycare.repository.PropertyInsuranceRepository
import ru.astondevs.mycare.service.AgreementService
import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException
import ru.astondevs.mycare.util.constants.TextConstants
import java.time.LocalDate
import java.util.*

/**
 * Реализация сервиса для работы с [Agreement]
 *
 * @author Pavel Zhykhar
 */
@Service
class AgreementServiceImpl(
    private val propertyInsuranceRepository: PropertyInsuranceRepository,
    private val agreementRepository: AgreementRepository,
    private val agreementMapper: AgreementMapper
) : AgreementService {

    /**
     * Поиск данных о [полис страхования][Agreement] по id
     *
     * @param agreementId id в формате UUID
     * @return Объект Agreement, полис страхования
     * @throws NotFoundException Если полис страхования с указанным id не найдено
     */
    override fun getAgreementById(agreementId: UUID): AgreementDto {
        return agreementRepository.findById(agreementId)
            .map { agreement: Agreement ->
                agreementMapper.mapToDto(agreement)
            }
            .orElseThrow { NotFoundException("Agreement not found") }
    }

    @Transactional
    override fun createAgreement(requestBody: AgreementRequestBody): AgreementDto {
        val propertyInsurance: PropertyInsurance? = propertyInsuranceRepository.findById(
            requestBody.propertyInsuranceId!!
        ).orElseThrow { NotFoundException("PropertyInsurance not found") }

        val agreement = Agreement()
        agreement.agreementNumber =
            agreementRepository
                .getAgreementNumberByInsuranceId(
                    propertyInsurance!!.propertyInsuranceId!!
                )


        agreement.propertyInsuranceId = propertyInsurance
        agreement.isActive = false
        agreement.date = LocalDate.now()
        agreement.paymentStatus = PaymentStatus.PENDING

        val savedAgreement = agreementRepository.save(agreement)

        propertyInsurance.insuranceStatus = InsuranceStatus.APPROVED
        propertyInsuranceRepository.save(propertyInsurance)

        return agreementMapper.mapToDto(savedAgreement)
    }

    @Transactional(readOnly = true)
    override fun getPropertyAgreement(individualId: UUID): List<PropertyAgreementResponseDto> {
        val agreements = agreementRepository
            .findByPropertyInsuranceId_IndividualId(individualId)

        if (agreements.isEmpty()) {
            throw NotFoundException(
                TextConstants.AGREEMENT_NOT_FOUND.description
                    .format(individualId)
            )
        }

        return agreements
            .stream()
            .map { agreement: Agreement ->
                agreementMapper.toIndividualIdResponse(
                    agreement
                )
            }
            .toList()
    }
}
