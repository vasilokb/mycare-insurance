package ru.astondevs.mycare.service.chain.agreement.renewing.dto;

import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.dto.request.AgreementRenewingRequestDto;
import ru.astondevs.mycare.model.entity.AutoInsurance;
import ru.astondevs.mycare.service.chain.agreement.renewing.AgreementRenewingChainPart;

/**
 * DTO для передачи данных по цепочке процессов {@linkplain AgreementRenewingChainPart} создания
 * заявления на продление договора страхования
 *
 * @author Mikhail Snikhovskii
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@EqualsAndHashCode
public class AgreementRenewingProcessDto {

    private UUID agreementId;
    private AgreementRenewingRequestDto requestDto;
    private AutoInsurance originalInsurance;
    private AutoInsurance renewalInsurance;

}
