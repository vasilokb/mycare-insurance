package ru.astondevs.mycare.controller.impl;

import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.controller.AutoAgreementController;
import ru.astondevs.mycare.dto.request.AgreementRenewingRequestDto;
import ru.astondevs.mycare.dto.response.AgreementCreationResponseDto;
import ru.astondevs.mycare.dto.response.AutoAgreementInfoResponseDto;
import ru.astondevs.mycare.dto.response.InsuranceCreationResponseDto;
import ru.astondevs.mycare.model.entity.AutoAgreement;
import ru.astondevs.mycare.service.AutoAgreementService;

/**
 * Контроллер для {@linkplain AutoAgreement} договоров страхования
 *
 * @author Victor Vityushov
 */
@RestController
@RequiredArgsConstructor
public class AutoAgreementControllerImpl implements AutoAgreementController {

    /**
     * Сервис для работы с договорами страхования
     */
    private final AutoAgreementService service;

    @Override
    public AgreementCreationResponseDto createAutoAgreement(UUID autoInsuranceId) {
        return service.create(autoInsuranceId);
    }

    @Override
    public InsuranceCreationResponseDto renewAgreement(UUID agreementId,
        AgreementRenewingRequestDto requestDto) {
        return service.renew(agreementId, requestDto);
    }

    @Override
    public List<AutoAgreementInfoResponseDto> getAgreementsByIndividualId(UUID individual_id) {
        return service.getAgreementByIndividualId(individual_id);
    }
}
