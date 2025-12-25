package ru.astondevs.mycare.service.impl.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.dto.ClaimDocumentDto;
import ru.astondevs.mycare.dto.InsuranceClaimDto;

/**
 * Объект передачи данных для процесса создания страхового заявления Содержит информацию о страховом
 * заявлении и документе претензии, используемую в различных этапах процесса создания
 */
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class InsuranceClaimCreateProcessDto {

    /**
     * Информация о страховом заявлении
     */
    InsuranceClaimDto insuranceClaim;

    /**
     * Информация о документе претензии
     */
    ClaimDocumentDto claimDocument;
}
