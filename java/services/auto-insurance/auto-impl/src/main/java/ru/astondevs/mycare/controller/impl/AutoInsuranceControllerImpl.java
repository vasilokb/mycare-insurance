package ru.astondevs.mycare.controller.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.controller.AutoInsuranceController;
import ru.astondevs.mycare.dto.request.AutoInsuranceCreateRequest;
import ru.astondevs.mycare.dto.response.InsuranceByIndividualIdResponseDto;
import ru.astondevs.mycare.dto.response.InsuranceCreationResponseDto;
import ru.astondevs.mycare.model.entity.AutoInsurance;
import ru.astondevs.mycare.service.AutoInsuranceService;

import java.util.List;
import java.util.UUID;


/**
 * Контроллер для {@linkplain AutoInsurance заявлений на страхование}
 *
 * @author Victor Vityushov
 */
@RestController
@RequiredArgsConstructor
public class AutoInsuranceControllerImpl implements AutoInsuranceController {

    /**
     * Сервис для работы с заявлениями на страховку
     */
    private final AutoInsuranceService autoInsuranceServiceImpl;

    @Override
    public InsuranceCreationResponseDto createAutoInsurance(
        AutoInsuranceCreateRequest autoInsuranceCreateRequest) {
        return autoInsuranceServiceImpl.create(autoInsuranceCreateRequest);
    }

    @Override
    public List<InsuranceByIndividualIdResponseDto> getInsuranceByIndividualId(UUID individualId) {
        return autoInsuranceServiceImpl.getInsuranceByIndividualId(individualId);
    }
}
