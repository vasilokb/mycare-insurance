package ru.astondevs.mycare.service.impl.dto

import ru.astondevs.mycare.dto.ClaimDocumentDto
import ru.astondevs.mycare.dto.InsuranceClaimDto

/**
 * Объект передачи данных для процесса создания страхового заявления Содержит информацию о страховом
 * заявлении и документе претензии, используемую в различных этапах процесса создания
 */
data class InsuranceClaimCreateProcessDto (
    var insuranceClaim: InsuranceClaimDto? = null,
    var claimDocument: ClaimDocumentDto? = null
)