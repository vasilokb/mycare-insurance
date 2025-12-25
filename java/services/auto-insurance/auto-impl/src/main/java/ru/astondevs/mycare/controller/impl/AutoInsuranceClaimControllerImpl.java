package ru.astondevs.mycare.controller.impl;

import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import ru.astondevs.mycare.controller.AutoInsuranceClaimController;
import ru.astondevs.mycare.dto.request.AutoClaimCreationRequestDto;
import ru.astondevs.mycare.dto.request.ClaimRejectStatusDto;
import ru.astondevs.mycare.dto.response.AutoClaimCreationResponseDto;
import ru.astondevs.mycare.dto.response.AutoClaimInfoResponseDto;
import ru.astondevs.mycare.kafka.dto.ClaimStatusUpdateDto;
import ru.astondevs.mycare.model.entity.AutoInsuranceClaim;
import ru.astondevs.mycare.service.AutoInsuranceClaimService;

/**
 * Контроллер для {@linkplain AutoInsuranceClaim заявлений на получение страховой выплаты}
 *
 * @author Mikhail Snikhovskii
 */
@RestController
@RequiredArgsConstructor
public class AutoInsuranceClaimControllerImpl implements AutoInsuranceClaimController {

    private final AutoInsuranceClaimService claimService;

    @Override
    public AutoClaimCreationResponseDto createAutoInsuranceClaim(
        List<MultipartFile> multipartFileList, AutoClaimCreationRequestDto requestDto
    ) {
        return claimService.create(requestDto, multipartFileList);
    }

    @Override
    public AutoClaimInfoResponseDto getClaimInfoById(UUID claimId) {
        return claimService.getClaimInfoById(claimId);
    }

    @Override
    public void rejectClaim(UUID claimId, ClaimRejectStatusDto rejectStatusDto) {
        claimService.rejectClaim(claimId, rejectStatusDto);
    }

    @Override
    public void approveClaim(UUID claimId) {
        claimService.approveClaim(claimId);
    }

    @Override
    public List<AutoClaimInfoResponseDto> getClaimByIndividualId(UUID individual_id) {
        return claimService.getClaimByIndividualId(individual_id);
    }

    @Override
    public void updateClaimStatusOutbox(UUID claimId, ClaimStatusUpdateDto statusUpdateDto) {
        claimService.updateClaimStatusWithOutbox(claimId, statusUpdateDto);
    }
}
