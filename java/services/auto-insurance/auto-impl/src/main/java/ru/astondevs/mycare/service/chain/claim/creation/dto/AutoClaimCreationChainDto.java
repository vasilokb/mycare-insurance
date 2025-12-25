package ru.astondevs.mycare.service.chain.claim.creation.dto;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;
import ru.astondevs.mycare.dto.request.AutoClaimCreationRequestDto;
import ru.astondevs.mycare.model.entity.AutoAgreement;
import ru.astondevs.mycare.model.entity.AutoClaimDocument;
import ru.astondevs.mycare.model.entity.AutoInsuranceClaim;
import ru.astondevs.mycare.service.chain.claim.creation.ClaimCreationChainPart;

/**
 * DTO для передачи данных по цепочке процессов {@linkplain ClaimCreationChainPart} создания заявления
 * на страховую выплату
 *
 * @author Mikhail Snikhovskii
 */
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class AutoClaimCreationChainDto {

    private AutoClaimCreationRequestDto requestDto;
    private AutoAgreement agreement;
    private AutoInsuranceClaim claim;
    private List<AutoClaimDocument> claimDocumentList;
    private List<MultipartFile> documentFileList;
}
