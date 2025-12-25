package ru.astondevs.mycare.dto.response

import ru.astondevs.mycare.dto.AddressDto
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime
import ru.astondevs.mycare.model.entity.InsuranceClaim
import java.util.UUID

/**
 * DTO для
 * [PrSr 5 - Посмотреть отправленные заявления на получение страховой][InsuranceClaim]
 *
 * @author Nazar Darvesh
 */
data class InsuranceClaimResponse (
    var claimId: UUID? = null,
    var propertyTypeDescription: String? = null,
    var address: AddressDto? = null,
    var claimAmount: BigDecimal? = null,
    var propertyInsuranceId: UUID? = null,
    var propertyAgreementId: UUID? = null,
    var dateOfIncident: LocalDate? = null,
    var dateOfClaim: LocalDateTime? = null,
    var claimStatus: String? = null,
    var reasonForRejection: String? = null,
)
