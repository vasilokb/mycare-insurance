package ru.astondevs.mycare.service.impl;

import java.text.MessageFormat;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import ru.astondevs.mycare.dto.request.AutoInsuranceCreateRequest;
import ru.astondevs.mycare.dto.response.InsuranceByIndividualIdResponseDto;
import ru.astondevs.mycare.dto.response.InsuranceCreationResponseDto;
import ru.astondevs.mycare.exception.InsuranceNotFoundException;
import ru.astondevs.mycare.mapper.AutoInsuranceMapper;
import ru.astondevs.mycare.model.entity.AutoInsurance;
import ru.astondevs.mycare.repository.AutoInsuranceRepository;
import ru.astondevs.mycare.service.AutoInsuranceService;
import ru.astondevs.mycare.service.chain.insurance.creation.InsuranceCreateChainPart;
import ru.astondevs.mycare.service.chain.insurance.creation.dto.AutoInsuranceCreatedProcessDto;
import ru.astondevs.mycare.util.ExceptionMessage;

/**
 * Реализация интерфейса {@linkplain AutoInsuranceService}. Предоставляет методы для работы с
 * {@linkplain AutoInsurance} заявлениями на страхование
 *
 * @author Mikhail Snikhovskii
 */
@Service
@RequiredArgsConstructor
public class AutoInsuranceServiceImpl implements AutoInsuranceService {

    private final List<InsuranceCreateChainPart> createChainParts;
    private final AutoInsuranceRepository insuranceRepository;
    private final AutoInsuranceMapper insuranceMapper;


    /**
     * Создает заявку на страхование, обрабатывая запрос и применяя цепочку обработки данных
     * <p>
     * Метод принимает запрос на оформление заявки на страхование. Он преобразует запрос в DTO для
     * процесса оформления страхования, затем последовательно обрабатывает DTO с помощью цепочки
     * компонентов
     *
     * @param request запрос на оформление заявки на страхование, содержащий информацию о
     *                характеристиках автомобиля, программе страхования и заявления на страхование
     * @return InsuranceCreationResponseDto DTO, содержащий идентификатор созданного заявления
     */
    @Transactional
    public InsuranceCreationResponseDto create(AutoInsuranceCreateRequest request) {
        AutoInsuranceCreatedProcessDto insuranceCreatedProcessDto = AutoInsuranceCreatedProcessDto.builder()
            .autoInsuranceCreateRequest(request)
            .build();

        for (var chainPart : createChainParts) {
            chainPart.process(insuranceCreatedProcessDto);
        }
        return new InsuranceCreationResponseDto(
            insuranceCreatedProcessDto.getAutoInsurance().getAutoInsuranceId());
    }

    /***
     * Получение списка заявок на страхование авто по id пользователя
     *
     * @param individualId id пользователя
     * @return список заявок
     */
    @Transactional(readOnly = true)
    public List<InsuranceByIndividualIdResponseDto> getInsuranceByIndividualId(UUID individualId) {
        List<AutoInsurance> insuranceList = insuranceRepository.findInsuranceByIndividualId(
            individualId);
        if (CollectionUtils.isEmpty(insuranceList)) {
            throw new InsuranceNotFoundException(
                MessageFormat.format(
                    ExceptionMessage.INSURANCE_NOT_FOUND_BY_INDIVIDUAL_ID, individualId
                )
            );
        }
        return insuranceMapper.toIndividualIdResponse(insuranceList);
    }
}
