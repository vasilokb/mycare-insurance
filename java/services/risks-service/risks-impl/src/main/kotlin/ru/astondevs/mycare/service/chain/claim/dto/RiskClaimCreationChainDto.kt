package ru.astondevs.mycare.service.chain.claim.dto

import ru.astondevs.mycare.dto.insuranceclaim.InsuranceClaimCargoCreationRequest
import ru.astondevs.mycare.model.entity.ClaimDocument
import ru.astondevs.mycare.model.entity.RiskAgreement
import ru.astondevs.mycare.model.entity.RiskInsuranceClaim

/**
 * DTO для передачи данных по цепочке процессов создания заявления
 * на страховую выплату
 *
 * @author Artyom Karpuk
 */
class RiskClaimCreationChainDto (
    var requestDto: InsuranceClaimCargoCreationRequest? = null,
    var agreement: RiskAgreement? = null,
    var claim: RiskInsuranceClaim? = null,
    var claimDocuments: List<ClaimDocument>? = null
)